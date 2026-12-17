package com.example.daftar;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.Button;
import androidx.activity.EdgeToEdge;
import android.content.Intent;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private RecyclerView noteRecyclerView;
    private NoteList noteList;
    private NoteAdapter noteAdapter;

    private Button addNoteButton;

    private ActivityResultLauncher<Intent> addNoteLauncher;

    private TextView emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        addNoteButton = findViewById(R.id.addNoteButton);

        noteRecyclerView = findViewById(R.id.noteRecyclerView);
        noteRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        noteList = new NoteList();
        noteAdapter = new NoteAdapter(noteList);
        noteRecyclerView.setAdapter(noteAdapter);

        addNoteLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {

                        Intent data = result.getData();

                        String title = data.getStringExtra("note_title");
                        String content = data.getStringExtra("note_content");

                        String date = new java.text.SimpleDateFormat(
                                "yyyy/MM/dd",
                                java.util.Locale.getDefault()
                        ).format(new java.util.Date());

                        Note note = new Note(title, content, date);

                        noteList.addNote(note);
                        noteAdapter.notifyDataSetChanged();
                    }
                }
        );

        addNoteButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            addNoteLauncher.launch(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}