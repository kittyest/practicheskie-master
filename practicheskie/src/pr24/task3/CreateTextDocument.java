package pr24.task3;

import javax.swing.*;

public class CreateTextDocument implements ICreateDocument {

    private final JTextArea textArea;

    public CreateTextDocument(JTextArea textArea) {
        this.textArea = textArea;
    }

    @Override
    public IDocument CreateNew() {

        textArea.setText("");

        return new TextDocument(textArea);
    }

    @Override
    public IDocument CreateOpen() {

        TextDocument document = new TextDocument(textArea);

        document.open();

        return document;
    }
}