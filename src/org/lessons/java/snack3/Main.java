package org.lessons.java.snack3;

import org.lessons.java.snack1.Studente;

public class Main {
    public static void main(String[] args){
        RegistroStudenti registro = new RegistroStudenti();
        Studente studente = new Studente("Teodoro", "Seminara", 32);
        Studente studente2 = new Studente("Filippo", "Bulo", 30);
        Studente studente3 = new Studente("Giovanni", "Scalo", 24);
        Studente studente4 = new Studente("Laura", "Venere", 26);
        Studente studente5 = new Studente("Temistocle", "Saturno", 23);
        Studente studente6 = new Studente("Palladio", "Giove", 44);



        registro.aggiungiStudente(studente);
        registro.aggiungiStudente(studente2);
        registro.aggiungiStudente(studente3);
        registro.aggiungiStudente(studente4);
        registro.aggiungiStudente(studente5);
        registro.aggiungiStudente(studente6);
        registro.stampaStudenti();

    }
}
