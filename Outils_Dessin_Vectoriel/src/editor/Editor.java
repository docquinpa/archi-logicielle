package editor;

import javax.swing.SwingUtilities;

import commands.Commands;
import commands.StdCommands;
import editor.ui.EditorFrame;

public class Editor {
	public static void main(String[] args) {
        Commands engine = new StdCommands();


        SwingUtilities.invokeLater(() -> {
            EditorFrame frame = new EditorFrame(engine);
            frame.setVisible(true);
        });
    }
}