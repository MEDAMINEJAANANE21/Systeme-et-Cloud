package fr.uga.miage.m1.examen2024;

// Session de l'enonce : l'attribut type vaut "prof" ou "student" des l'arrivee au LoadBalancer.
// L'id sert seulement au test, pour verifier que chaque session est prise une seule fois.
public class Session {
    public final int id;
    public final String type;

    public Session(int id, String type) {
        this.id = id;
        this.type = type;
    }

    @Override
    public String toString() {
        return type + "#" + id;
    }
}
