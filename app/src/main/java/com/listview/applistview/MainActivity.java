package com.listview.applistview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private ListView maListViewPerso;
    private ArrayList<HashMap<String, Object>> listItem;
    private SimpleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        maListViewPerso = findViewById(R.id.listviewperso);

        listItem = new ArrayList<>();

        HashMap<String, Object> map;

        map = new HashMap<>();
        map.put("titre", "Word");
        map.put("description", "Traitement de texte");
        map.put("img", Integer.valueOf(R.drawable.word));
        listItem.add(map);

        map = new HashMap<>();
        map.put("titre", "Excel");
        map.put("description", "Tableur");
        map.put("img", Integer.valueOf(R.drawable.excel));
        listItem.add(map);

        map = new HashMap<>();
        map.put("titre", "PowerPoint");
        map.put("description", "Présentation");
        map.put("img", Integer.valueOf(R.drawable.ppt));
        listItem.add(map);

        map = new HashMap<>();
        map.put("titre", "Outlook");
        map.put("description", "Messagerie");
        map.put("img", Integer.valueOf(R.drawable.outlook));
        listItem.add(map);

        adapter = new SimpleAdapter(
                this,
                listItem,
                R.layout.affichageitem,
                new String[] { "img", "titre", "description" },
                new int[] { R.id.img, R.id.titre, R.id.description }
        );

        maListViewPerso.setAdapter(adapter);

        maListViewPerso.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            @SuppressWarnings("unchecked")
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                HashMap<String, Object> map =
                        (HashMap<String, Object>) maListViewPerso.getItemAtPosition(position);

                String titre = (String) map.get("titre");

                String question = "";

                switch (titre) {
                    case "Word":
                        question = "Utilisez-vous Word pour créer des documents ?";
                        break;
                    case "Excel":
                        question = "Utilisez-vous Excel pour créer des tableaux ?";
                        break;
                    case "PowerPoint":
                        question = "Utilisez-vous PowerPoint pour créer des présentations ?";
                        break;
                    case "Outlook":
                        question = "Utilisez-vous Outlook comme client de courrier électronique ?";
                        break;
                    default:
                        question = "Utilisez-vous cette application ?";
                }

                Intent i = new Intent(MainActivity.this, ResultActivity.class);
                i.putExtra("titre", titre);
                i.putExtra("question", question);

                startActivity(i);
            }
   });

}
}
