package services;

import HelperMethods.FileNames;
import domain.Course;
import domain.Note;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import presentation.core.UiState;
import state.AppState;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.UUID;

public class NoteService
{
    private final AppState state;
    private final UiState ui;

    public NoteService(AppState state, UiState ui)
    {
        this.state = state;
        this.ui = ui;
    }

    public void createNote(UUID courseId, String title, String topic, String description)
    {
        UUID id = UUID.randomUUID();
        Instant now = Instant.now();

        Course course = state.getCourses().stream()
                .filter(c -> c.id().equals(courseId))
                .findFirst()
                .orElseThrow(IllegalArgumentException::new);
        Path courseFolder = Path.of(course.folderPath());

        Path notesFolder = courseFolder.resolve("notes");
        try {
            Files.createDirectories(notesFolder);
        } catch (IOException e) {
            throw new RuntimeException("Could not create note folder: " + notesFolder, e);
        }

        Path docxPath = FileNames.uniquePath(notesFolder, FileNames.safeFileName(title), ".docx");

        try
        {
            writeDocx(docxPath, title, topic, description);
        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }

        Note note = new Note(
                id,
                courseId,
                title.trim(),
                topic == null ? "" : topic.trim(),
                description == null ? "" : description.trim(),
                docxPath.toString(),
                now
        );

        state.getNotes().add(note);
        ui.notes.add(note);
    }

    private void writeDocx(Path path, String title, String topic, String description)
            throws IOException {

        try (XWPFDocument doc = new XWPFDocument();
             OutputStream out = Files.newOutputStream(
                     path,
                     StandardOpenOption.CREATE_NEW
             )) {

            // ===== Title =====
            XWPFParagraph titlePara = doc.createParagraph();
            XWPFRun titleRun = titlePara.createRun();
            titleRun.setBold(true);
            titleRun.setFontSize(18);
            titleRun.setText(title);

            // ===== Topic =====
            if (topic != null && !topic.isBlank()) {
                XWPFParagraph topicPara = doc.createParagraph();

                XWPFRun label = topicPara.createRun();
                label.setBold(true);
                label.setText("Topic: ");

                XWPFRun value = topicPara.createRun();
                value.setText(topic);
            }

            // ===== Description =====
            if (description != null && !description.isBlank()) {
                XWPFParagraph descPara = doc.createParagraph();
                XWPFRun descRun = descPara.createRun();
                descRun.setText(description);
            }

            doc.write(out);
        }
    }
}
