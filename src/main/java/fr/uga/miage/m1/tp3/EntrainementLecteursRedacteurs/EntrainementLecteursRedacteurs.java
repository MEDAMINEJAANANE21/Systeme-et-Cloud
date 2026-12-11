package fr.uga.miage.m1.tp3.EntrainementLecteursRedacteurs;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public final class EntrainementLecteursRedacteurs {
    static final int NB_LECTEURS = 8;
    static final int NB_REDACTEURS = 3;
    static final int ITERATIONS = 20;

    // Compteurs tenus par les threads eux-memes, pour detecter une violation de l'exclusion
    static final AtomicInteger lecteursDedans = new AtomicInteger();
    static final AtomicInteger redacteursDedans = new AtomicInteger();
    static volatile boolean violation = false;

    public static void main(String[] args) throws InterruptedException {
        // Un thread mort sur exception fausse le test : on le signale a la fin
        AtomicInteger threadsMorts = new AtomicInteger();
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> {
            threadsMorts.incrementAndGet();
            System.out.println("THREAD MORT " + t.getName() + " : " + e);
        });
        SharedRsc acces = new SharedRsc();
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < NB_LECTEURS; i++) {
            int id = i;
            threads.add(new Thread(() -> lecteur(acces, id)));
        }
        for (int i = 0; i < NB_REDACTEURS; i++) {
            int id = i;
            threads.add(new Thread(() -> redacteur(acces, id)));
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        System.out.println("Fini. " + (violation ? "EXCLUSION VIOLEE" : "aucune violation detectee")
                + (threadsMorts.get() > 0 ? ", MAIS " + threadsMorts.get() + " thread(s) morts : test non valable" : ""));
    }

    static void lecteur(SharedRsc acces, int id) {
        try {
            for (int k = 0; k < ITERATIONS; k++) {
                acces.beginRead();
                lecteursDedans.incrementAndGet();
                verifier("L" + id);
                Thread.sleep(ThreadLocalRandom.current().nextInt(5));
                lecteursDedans.decrementAndGet();
                acces.endRead();
                Thread.sleep(ThreadLocalRandom.current().nextInt(10));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void redacteur(SharedRsc acces, int id) {
        try {
            for (int k = 0; k < ITERATIONS; k++) {
                acces.beginWrite();
                redacteursDedans.incrementAndGet();
                verifier("R" + id);
                Thread.sleep(ThreadLocalRandom.current().nextInt(5));
                redacteursDedans.decrementAndGet();
                acces.endWrite();
                Thread.sleep(ThreadLocalRandom.current().nextInt(10));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void verifier(String qui) {
        int l = lecteursDedans.get();
        int r = redacteursDedans.get();
        if (r > 1 || (r == 1 && l > 0)) {
            violation = true;
            System.out.println("ERREUR " + qui + " : " + l + " lecteur(s) et " + r + " redacteur(s) dedans");
        }
    }
}
