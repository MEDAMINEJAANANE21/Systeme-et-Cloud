package fr.uga.miage.m1.tp2.EntrainementMoniteur;

// Entrainement examen II.2 : tampon producteurs-consommateurs avec un moniteur Java
public class Stockage {
    private final Buffer buffer;

    Stockage(int taille) {
        this.buffer = new Buffer(taille);
    }

    synchronized public void produire(Object obj, Runnable producer) {
        while (buffer.isFull()) {
            try {
                wait();
            } catch (InterruptedException e) {
               System.err.println("My wait() got interrupted by something other than a notify() :(( ");
               return;
            }
        }
        buffer.put(obj);
        notifyAll();
    }

    synchronized public Object consommer(Runnable consumer) {
        while (buffer.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.err.println("My wait() got interrupted by something other than a notify() :(( ");
                return null;
            }
        }
        Object ret = buffer.pick();
        notifyAll();
        return ret;
    }

    public synchronized int getOccupiedSpace() {
        return this.buffer.size();
    }

    @Override
    public synchronized String toString() {
        return "Stockage{" + this.buffer + '}';
    }
}
