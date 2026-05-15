package editor.ui;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import commands.Commands;

@SuppressWarnings("serial")
public class EditorFrame extends JFrame {
	private Commands engine;
	private DrawingPanel drawingArea;
	private JTextArea console;
	private JTextField inputField;

	public EditorFrame(Commands engine2) {
		this.engine = engine2;
		this.setTitle("Editeur");
		this.setSize(800, 600);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		this.setLayout(new BorderLayout());

		drawingArea = new DrawingPanel(engine2);
		this.add(drawingArea, BorderLayout.CENTER);

		setupBottomPanel();
	}

	private void setupBottomPanel() {
		JPanel bottomPanel = new JPanel(new BorderLayout());

		console = new JTextArea(8, 20);
		console.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(console);

		inputField = new JTextField();


		inputField.addActionListener(e -> {
			String input = inputField.getText().trim();
			if (!input.isEmpty()) {
				console.append("> " + input + "\n");

				interpretCommand(input);

				inputField.setText("");
				drawingArea.repaint();
			}
		});

		bottomPanel.add(scrollPane, BorderLayout.CENTER);
		bottomPanel.add(inputField, BorderLayout.SOUTH);
		this.add(bottomPanel, BorderLayout.SOUTH);
	}

	private void interpretCommand(String input) {
		String[] tokens = input.split("\\s+");
		String cmd = tokens[0].toLowerCase();

		try {
			switch (cmd) {
			case "line":
				engine.line(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]), Integer.parseInt(tokens[3]),
						Integer.parseInt(tokens[4]), tokens[5]);
				break;

			case "grp":
				int[] ranks = new int[tokens.length - 2];
				for (int i = 0; i < ranks.length; i++) {
					ranks[i] = Integer.parseInt(tokens[i + 1]);
				}
				String groupName = tokens[tokens.length - 1];
				engine.group(groupName, ranks);
				break;

			case "save":
				engine.save(tokens[1]);
				console.append("Dessin sauvegardé dans " + tokens[1] + "\n");
				break;
			case "circ":
				engine.circle(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]), Integer.parseInt(tokens[3]),
						tokens[4]);
				break;
			case "elli":
				engine.ellipse(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]), Integer.parseInt(tokens[3]),
						Integer.parseInt(tokens[4]), tokens[5]);
				break;
			case "rect":
				engine.rectangle(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]), Integer.parseInt(tokens[3]),
						Integer.parseInt(tokens[4]), tokens[5]);
				break;
			case "list":
				console.append(engine.list());
				break;
			case "quit":
				engine.quit();
				break;
			case "load":
				engine.load(tokens[1]);
				break;
			case "ugrp":
				engine.unGroup(Integer.parseInt(tokens[1]));
				break;
			case "new":
				engine.newDrawing();
				break;
			default:
				console.append("Erreur : Commande inconnue '" + cmd + "'\n");
			}
		} catch (Exception ex) {
			console.append("Erreur de syntaxe : " + ex.getMessage() + "\n");
		}
	}
}
