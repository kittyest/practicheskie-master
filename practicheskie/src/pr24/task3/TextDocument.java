package pr24.task3;

import javax.swing.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextDocument implements IDocument {

    private final JTextArea textArea;
    private Path file;

    public TextDocument(JTextArea textArea) {
        this.textArea = textArea;
    }

    @Override
    public void open() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {

            file = chooser.getSelectedFile().toPath();

            try {
                textArea.setText(
                        Files.readString(file, StandardCharsets.UTF_8)
                );

            } catch (IOException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Ошибка открытия файла: " + e.getMessage()
                );
            }
        }
    }

    @Override
    public void save() {

        if (file == null) {

            JFileChooser chooser = new JFileChooser();

            if (chooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
                return;
            }

            file = chooser.getSelectedFile().toPath();
        }

        try {

            Files.writeString(
                    file,
                    textArea.getText(),
                    StandardCharsets.UTF_8
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Ошибка сохранения: " + e.getMessage()
            );
        }
    }

    @Override
    public void close() {
        textArea.setText("");
        file = null;
    }
}
