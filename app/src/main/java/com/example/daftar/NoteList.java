package com.example.daftar;
import java.util.ArrayList;
public class NoteList {

    private ArrayList<Note> notes = new ArrayList<>();
    public void addNote(Note note) {
        notes.add(note);
    }
    public int getNoteCount() {
        return notes.size();
    }
    public ArrayList<Note> getNotes() {
        return notes;
    }

    public void removeNote(Note note) {
        notes.remove(note);
    }

    public void clearNotes() {
        notes.clear();
    }
}
