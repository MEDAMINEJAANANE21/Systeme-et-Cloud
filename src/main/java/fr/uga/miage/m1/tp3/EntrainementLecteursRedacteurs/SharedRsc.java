package fr.uga.miage.m1.tp3.EntrainementLecteursRedacteurs;

// Entrainement TP3 question 2.2 puis 4.2 : verrou lecteurs-redacteurs avec un moniteur Java
public class SharedRsc {
    private boolean someoneIsWriting;
    private int numberOfWaitingWriters;
    private int numberOfReaders;

    SharedRsc() {
        someoneIsWriting = false;
        numberOfReaders = 0;
    }

    synchronized void beginRead() throws InterruptedException {
        while (someoneIsWriting || numberOfWaitingWriters > 0) {
            wait();
        }
        numberOfReaders++;
    }

    synchronized void endRead() {
        numberOfReaders--;
        if (numberOfReaders == 0) notifyAll();
    }

    synchronized void beginWrite() throws InterruptedException {
        while(someoneIsWriting || numberOfReaders > 0) {
            numberOfWaitingWriters++;
            wait();
            numberOfWaitingWriters--;
        }
        someoneIsWriting = true;
    }

    synchronized void endWrite() {
        someoneIsWriting = false;
        notifyAll();
    }
}
