package NotebookApplication.controller;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import NotebookApplication.model.Note;
import NotebookApplication.model.Notebook;

public class NotebookController {
    @FXML
    private TextField titleField;
    @FXML
    private TextArea noteArea;
    @FXML
    private TextArea displayArea;
    private Notebook notebook = new Notebook();
    @FXML
    private void addNote() {
        String title = titleField.getText();
        String content = noteArea.getText();
        Note note = new Note(title, content);
        notebook.addNote(note);
        displayNotes();
        titleField.clear();
        noteArea.clear();
    }
    private void displayNotes() {
        displayArea.clear();
        for (Note note : notebook.getNotes()) {
            displayArea.appendText("Title: " + note.getTitle() + "\n");
            displayArea.appendText(note.getContent() + "\n");
            displayArea.appendText("------------------------------------------------\n");
        }
    }
}