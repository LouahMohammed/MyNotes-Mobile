package com.ensa.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Collections;

public class NoteListActivity extends AppCompatActivity {
    private ListView listViewNotes;
    private FloatingActionButton btnAddNote;
    private ArrayList<Note> notesList;
    private NoteAdapter adapter;
    private boolean sortAscending = false; // Tri par défaut: plus récent d'abord

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        // Initialisation
        listViewNotes = findViewById(R.id.listViewNotes);
        btnAddNote = findViewById(R.id.btnAddNote);
        notesList = new ArrayList<>();

        /*// Données de test
        notesList.add(new Note("Réunion importante", "Discussion sur le projet X", "24/12/2024", "Haute"));
        notesList.add(new Note("Courses", "Acheter du pain et du lait", "25/12/2024", "Basse"));
        notesList.add(new Note("Appel client", "Contacter M. Dupont", "26/12/2024", "Moyenne"));
*/
        // Tri initial
        sortNotes();

        // Adapter
        adapter = new NoteAdapter(this, notesList);
        listViewNotes.setAdapter(adapter);

        // Clic sur une note
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note note = notesList.get(position);
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);
                intent.putExtra("note", note);
                startActivity(intent);
            }
        });

        // Bouton ajouter
        btnAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_sort) {
            sortAscending = !sortAscending;
            sortNotes();
            adapter.notifyDataSetChanged();
            String message = sortAscending ? "Tri: plus ancien d'abord" : "Tri: plus récent d'abord";
            android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void sortNotes() {
        Collections.sort(notesList);
        if (sortAscending) {
            Collections.reverse(notesList);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Note newNote = (Note) data.getSerializableExtra("newNote");
            if (newNote != null) {
                notesList.add(newNote);
                sortNotes();
                adapter.notifyDataSetChanged();
            }
        }
    }
}