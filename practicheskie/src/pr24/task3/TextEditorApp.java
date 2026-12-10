package pr24.task3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TextEditorApp {

    private IDocument document;

    private final JTextArea textArea = new JTextArea();

    private void createAndShow() {

        JFrame frame = new JFrame("Текстовый редактор");

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.setSize(800, 600);

        frame.setLocationRelativeTo(null);

        textArea.setFont(
                new Font(Font.MONOSPACED, Font.PLAIN, 14)
        );

        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        ICreateDocument factory =
                new CreateTextDocument(textArea);

        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");

        newItem.addActionListener(e ->
                document = factory.CreateNew()
        );

        JMenuItem openItem = new JMenuItem("Open");

        openItem.addActionListener(e ->
                document = factory.CreateOpen()
        );

        JMenuItem saveItem = new JMenuItem("Save");

        saveItem.addActionListener(e -> {

            if (document == null) {
                document = factory.CreateNew();
            }

            document.save();
        });

        JMenuItem exitItem = new JMenuItem("Exit");

        exitItem.addActionListener(e -> exit(frame));

        fileMenu.add(newItem);

        fileMenu.add(openItem);

        fileMenu.add(saveItem);

        fileMenu.addSeparator();

        fileMenu.add(exitItem);

        JMenuBar menuBar = new JMenuBar();

        menuBar.add(fileMenu);

        frame.setJMenuBar(menuBar);

        document = factory.CreateNew();

        frame.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                exit(frame);
            }
        });

        frame.setVisible(true);
    }

    private void exit(JFrame frame) {

        int answer = JOptionPane.showConfirmDialog(
                frame,
                "Выйти из редактора?",
                "Подтверждение",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            if (document != null) {
                document.close();
            }

            frame.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new TextEditorApp().createAndShow()
        );
    }
}
