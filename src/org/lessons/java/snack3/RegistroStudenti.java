package org.lessons.java.snack3;

import org.lessons.java.snack1.Studente;

public class RegistroStudenti {
    private Studente[] studenti;
    private int numeroStudenti;

    public RegistroStudenti() {
        studenti = new Studente[0];
        numeroStudenti = 0;
    }

    public void aggiungiStudente(Studente nuovo) {
        if (numeroStudenti < studenti.length) {
            studenti[numeroStudenti] = nuovo;
            numeroStudenti++;
        } else {
            Studente[] newStudenti = new Studente[studenti.length + 1];
            for (int i = 0; i < studenti.length; i++) {
                newStudenti[i] = studenti[i];
            }

            newStudenti[numeroStudenti] = nuovo;
            numeroStudenti++;
            studenti = newStudenti;
        }
    }

    public void stampaStudenti(){
        for (int i = 0; i < numeroStudenti; i++){
            studenti[i].datiStudente();
        }
    }
}
