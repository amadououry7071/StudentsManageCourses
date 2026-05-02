package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText num;
    private EditText titre;
    private EditText session;
    private EditText prof;
    private EditText note;
    private EditText nb;
    private EditText moy;

    private EditText recherche;
    private ArrayList<cours>tabC=new ArrayList<cours>();
    String reSession;
    private TextView reSultats;
    private TextView mNote1;
    private TextView mNote2;
    private TextView mNote3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        this.num=(EditText) findViewById(R.id.txtNum);
        this.titre=(EditText) findViewById(R.id.txtTitle);
        this.session=(EditText) findViewById(R.id.txtSession);
        this.prof=(EditText) findViewById(R.id.txtProf);
        this.note=(EditText) findViewById(R.id.txtNote);
        this.nb=(EditText)findViewById(R.id.nbCours);
        this.moy=(EditText) findViewById(R.id.moyenne);
        this.recherche=(EditText) findViewById(R.id.rechercheCours);
        this.reSultats=(TextView) findViewById(R.id.resRecherche);
        this.mNote1=(TextView) findViewById(R.id.maxNo1);
        this.mNote2=(TextView) findViewById(R.id.maxNo2);
        this.mNote3=(TextView) findViewById(R.id.maxNo3);


    }


    public void add(View view) {

        try {
        if (num.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le champ Numéro est vide", Toast.LENGTH_LONG).show();
            return;
        } else if (titre.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le champ Titre est vide", Toast.LENGTH_LONG).show();
            return;
        } else if (session.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le champ Session est vide", Toast.LENGTH_LONG).show();
            return;
        } else if (prof.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le champ Professeur est vide", Toast.LENGTH_LONG).show();
            return;
        } else if (note.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le champ Note est vide", Toast.LENGTH_LONG).show();
            return;
        }

        cours s=new cours(num.getText().toString(),titre.getText().toString(),session.getText().toString(),prof.getText().toString(),Double.parseDouble(note.getText().toString()));
        tabC.add(s);

       nb.setText(String.valueOf(cours.getCnt()));
            double sum=0;
        double somme=0;
        for (cours element:tabC){
           somme+=element.getNote();

        }
        sum=somme/cours.getCnt();

        moy.setText(String.valueOf(String.format("%.2f",sum)));


    }catch(Exception e){
        moy.setText(e.getMessage());
    }
    }



    public void reSession(View view) {

        try {
        reSultats.setText("");
        ArrayList<cours> tabR = new ArrayList<cours>();
        boolean trouve = false;
        for (cours element : tabC) {
            if (element.getSession().equals(recherche.getText().toString())) {
                tabR.add(element);
                trouve = true;
            }
        }


        if (!trouve) {

            reSultats.append("introuvable");
        }

        else {

            for (cours objet : tabR) {
                reSultats.append("VOICI LE RESULTAT:"+"\nNum: " + objet.getNum() +"\nTitre: " + objet.getTitre() + "\nSession: " + objet.getSession()
                        + "\nprof: " + objet.getProf()+"\nNote: "+objet.getNote());
            }
        }

    }catch(Exception e){
        reSultats.setText(e.getMessage());
    }
    }

    public void reNumero(View view) {

        try {
        reSultats.setText("");
        ArrayList<cours> tabR = new ArrayList<cours>();


        boolean trouve = false;
        for (cours element : tabC) {

            if (element.getNum().equals(recherche.getText().toString())) {
                tabR.add(element);
                trouve = true;
            }
        }


        if (!trouve) {

            reSultats.append("introuvable");
        }

        else {

            for (cours objet : tabR) {
                reSultats.append("VOICI LE RESULTAT:"+"\nNum: " + objet.getNum() +"\nTitre: " + objet.getTitre() + "\nSession: " + objet.getSession()
                        + "\nprof: " + objet.getProf()+"\nNote: "+objet.getNote());
            }



        }
    }catch(Exception e){
        reSultats.setText(e.getMessage());
    }
    }

    public void reProf(View view) {
        try {


        reSultats.setText("");
        ArrayList<cours> tabR = new ArrayList<cours>();


        boolean trouve = false;
        for (cours element : tabC) {

            if (element.getProf().equals(recherche.getText().toString())) {
                tabR.add(element);
                trouve = true;
            }
        }


        if (!trouve) {

            reSultats.append("introuvable");
        } else {

            for (cours objet : tabR) {
                reSultats.append("VOICI LE RESULTAT:" + "\nNum: " + objet.getNum() + "\nTitre: " + objet.getTitre() + "\nSession: " + objet.getSession()
                        + "\nprof: " + objet.getProf() + "\nNote: " + objet.getNote());
            }
        }

        }catch(Exception e){
            reSultats.setText(e.getMessage());
        }
    }

    public void btnMax(View view) {

        try {

        ArrayList<cours>listNote=new ArrayList<cours>();

        for (cours element:tabC){
            listNote.add(element);
        }
double max1=0;
for (cours element:listNote){
   if(element.getNote()>max1) {
       max1=element.getNote();}
}
        for (cours element:listNote) {
mNote1.setText("");
mNote2.setText("");
mNote3.setText("");
   if(element.getNote()==max1){
       mNote1.append("Titre: "+element.getTitre()+"\nNote: "+element.getNote());
     listNote.remove( element);
     break;
   }

}

        double max2=0;
        for (cours element:listNote){
            if(element.getNote()>max2) {
                max2=element.getNote();}
        }
        for (cours element:listNote) {

            if(element.getNote()==max2){
                mNote2.append("Titre: "+element.getTitre()+"\nNote: "+element.getNote());
                listNote.remove( element);
                break;
            }

        }

 double max3=0;
        for (cours element:listNote){
            if(element.getNote()>max3) {
                max3=element.getNote();}
        }
        for (cours element:listNote) {

            if(element.getNote()==max3){
                mNote3.append("Titre: "+element.getTitre()+"\nNote: "+element.getNote());
                listNote.remove( element);
                break;
            }

        }

        }catch(Exception e){
            reSultats.setText(e.getMessage());
        }

    }
    // int a=0;
}

