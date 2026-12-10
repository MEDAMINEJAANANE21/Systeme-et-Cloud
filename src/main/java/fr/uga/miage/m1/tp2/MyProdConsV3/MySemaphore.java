package fr.uga.miage.m1.tp2.MyProdConsV3;

// TP2 3.6 : semaphore ecrit avec un moniteur Java (synchronized, wait, notify/notifyAll)
public class MySemaphore {
    private int counter;

    public MySemaphore(int valeurInitiale) {
        counter = valeurInitiale;
    }

    synchronized void acquire() throws InterruptedException {
        while (0 == counter)
            wait();
        counter--;
    }

    synchronized void release() {
        counter++;
        notify();
    }
}
