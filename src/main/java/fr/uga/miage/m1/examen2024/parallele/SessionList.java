package fr.uga.miage.m1.examen2024.parallele;

import fr.uga.miage.m1.examen2024.Session;

import java.util.ArrayList;

// Examen du 13/12/2024, question II.4 : retraits prof et student en parallele.
// Figure 1 recopiee avec deux changements pour qu'elle compile :
// SessionList n'est plus generique (le <Session> de la figure cachait la classe Session)
// et buf est cree en ArrayList<Session> au lieu de ArrayList<SessionList>.
// Garder les signatures de la figure : pas de throws sur les trois methodes.
public class SessionList {

    private ArrayList<Session> buf;

    SessionList(int nbSlots) {
        int i;
        this.buf = new ArrayList<Session>(nbSlots);
        for (i = 0; i < nbSlots; i++) {
            buf.add(i, null);
        }
    }

    public Session getProfSession() {
        return null;
    }

    public Session getStudentSession() {
        return null;
    }

    public void addSession(Session s) {
    }
}
