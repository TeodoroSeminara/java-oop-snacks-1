package org.lessons.java.snack1;

public class Studente {
    private String nome;
    private String cognome;
    private int eta;

    public Studente(String nome, String cognome, int eta) {
    this.nome = nome;
    this.cognome = cognome;
    this.eta = eta;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getCognome(){
        return cognome;
    }

    public void setCognome(String cognome){
        this.cognome = cognome;
    }

    public int getEta(){
        return eta;
    }

    public void setEta(int eta){
        this.eta = eta;
    }

    public void datiStudente(){
        System.out.println(nome + " " + cognome + ", " + eta +  " anni" );
    }

    //Correzione
    // public String getInfoStudente(){
    //        return String.format( "%s %s, %d", this.nome, this.cognome, this.eta);
    //    }

}
