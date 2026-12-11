package fr.uga.miage.m1.examen2024.semaphores;

import fr.uga.miage.m1.examen2024.Session;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

// Un LoadBalancer, plusieurs ProfSessionHandler et StudentSessionHandler, comme dans l'enonce.
// Verifie : chaque session est prise une seule fois, par le bon type de handler, et personne ne reste bloque.
// Ne verifie pas la regle "moitie des places par type" ni le parallelisme de II.4 : a relire dans le code.
public final class TestSessionList {
    static final int NB_SLOTS = 4;
    static final int NB_HANDLERS_PAR_TYPE = 3;
    static final int SESSIONS_PAR_HANDLER = 30;

    public static void main(String[] args) throws InterruptedException {
        SessionList list = new SessionList(NB_SLOTS);
        Set<Integer> vues = ConcurrentHashMap.newKeySet();
        AtomicInteger erreurs = new AtomicInteger();
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> {
            erreurs.incrementAndGet();
            System.out.println("THREAD MORT " + t.getName() + " : " + e);
        });

        int parType = NB_HANDLERS_PAR_TYPE * SESSIONS_PAR_HANDLER;
        List<Session> aEnvoyer = new ArrayList<>();
        for (int i = 0; i < parType; i++) {
            aEnvoyer.add(new Session(2 * i, "prof"));
            aEnvoyer.add(new Session(2 * i + 1, "student"));
        }
        Collections.shuffle(aEnvoyer);

        List<Thread> threads = new ArrayList<>();
        threads.add(new Thread(() -> {
            for (Session s : aEnvoyer) {
                list.addSession(s);
                pause();
            }
        }, "LoadBalancer"));
        for (int i = 0; i < NB_HANDLERS_PAR_TYPE; i++) {
            threads.add(new Thread(() -> prendre(list, "prof", vues, erreurs), "ProfSessionHandler-" + i));
            threads.add(new Thread(() -> prendre(list, "student", vues, erreurs), "StudentSessionHandler-" + i));
        }
        for (Thread t : threads) t.start();
        long limite = System.currentTimeMillis() + 10_000;
        for (Thread t : threads) t.join(Math.max(1, limite - System.currentTimeMillis()));

        long bloques = threads.stream().filter(Thread::isAlive).count();
        if (bloques > 0) System.out.println("BLOQUE : " + bloques + " thread(s) encore en attente apres 10 s");
        boolean ok = erreurs.get() == 0 && bloques == 0 && vues.size() == 2 * parType;
        System.out.println((ok ? "OK" : "ECHEC") + " : " + vues.size() + " sessions prises sur " + (2 * parType)
                + ", " + erreurs.get() + " erreur(s)");
        System.exit(0);
    }

    static void prendre(SessionList list, String type, Set<Integer> vues, AtomicInteger erreurs) {
        for (int k = 0; k < SESSIONS_PAR_HANDLER; k++) {
            Session s = type.equals("prof") ? list.getProfSession() : list.getStudentSession();
            if (s == null || !s.type.equals(type) || !vues.add(s.id)) {
                if (erreurs.incrementAndGet() <= 10)
                    System.out.println("ERREUR " + Thread.currentThread().getName() + " a recu " + s);
            }
            pause();
        }
    }

    static void pause() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
