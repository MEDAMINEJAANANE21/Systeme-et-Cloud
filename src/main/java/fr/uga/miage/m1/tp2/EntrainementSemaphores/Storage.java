package fr.uga.miage.m1.tp2.EntrainementSemaphores;

import java.util.concurrent.Semaphore;

// Entrainement examen II.3 : tampon producteurs-consommateurs avec des semaphores (TP2 3.5)
public class Storage {
    private final Buffer buffer;
    private final Semaphore mutex;
    private final Semaphore empty;
    private final Semaphore full;

    Storage(int taille) {
        this.buffer = new Buffer(taille);
        mutex = new Semaphore(1);
        empty = new Semaphore(taille);
        full = new Semaphore(0);
    }

    public void produire(Object obj) throws InterruptedException {
        empty.acquire();
        mutex.acquire();
        buffer.put(obj);
        mutex.release();
        full.release();
    }

    public Object consommer() throws InterruptedException {
        full.acquire();
        mutex.acquire();
        Object ret = buffer.pick();
        mutex.release();
        empty.release();
        return ret;
    }

    public int getOccupiedSpace() {
        return this.buffer.size();
    }

    @Override
    public String toString() {
        return "Stockage{" + this.buffer + '}';
    }
}
