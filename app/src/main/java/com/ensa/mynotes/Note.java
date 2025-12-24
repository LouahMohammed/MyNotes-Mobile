package com.ensa.mynotes;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Note implements Serializable, Comparable<Note>{
    private String nom;
    private String description;
    private String date;
    private String priorite;
    private String photoPath;

    public Note(String nom, String description, String date, String priorite) {
        this.nom = nom;
        this.description = description;
        this.date = date;
        this.priorite = priorite;
        this.photoPath = "";
    }

    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public String getPriorite() { return priorite; }
    public String getPhotoPath() { return photoPath; }

    public void setNom(String nom) { this.nom = nom; }
    public void setDescription(String description) { this.description = description; }
    public void setDate(String date) { this.date = date; }
    public void setPriorite(String priorite) { this.priorite = priorite; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    public Date getDateAsDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        try {
            return sdf.parse(this.date);
        } catch (ParseException e) {
            e.printStackTrace();
            return new Date(); // Retourne la date actuelle en cas d'erreur
        }
    }

    // Comparaison pour le tri (du plus récent au plus ancien)
    @Override
    public int compareTo(Note other) {
        // Tri du plus récent au plus ancien
        Date thisDate = this.getDateAsDate();
        Date otherDate = other.getDateAsDate();

        if (thisDate == null || otherDate == null) {
            return 0;
        }

        return otherDate.compareTo(thisDate); // Inverse pour avoir le plus récent en premier
    }
}
