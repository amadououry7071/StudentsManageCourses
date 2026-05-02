package com.example.lab1;

public class cours {
    private String num;
    private String titre;
    private String session;
    private String prof;
    private double note;
private static int cnt;

    public cours(String num, String titre, String session, String prof, double note) {

        this.num = num;
        this.titre = titre;
        this.session = session;
        this.prof = prof;
        this.note = note;
        cnt++;

    }

    public static int getCnt() {
        return cnt;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public String getProf() {
        return prof;
    }

    public void setProf(String prof) {
        this.prof = prof;
    }

    public double getNote() {
        return note;
    }

    public void setNote(double note) {
        this.note = note;
    }


}
