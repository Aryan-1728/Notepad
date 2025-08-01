package com.notepad.ui;

import com.notepad.settings.PreferencesManager;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PreferencesDialog extends JDialog {
	private JTextField fontSizeField;
	private JComboBox<String> themeComboBox;
	private PreferencesManager preferencesManager;
	private EditorPanel editorPanel;

	public PreferencesDialog(EditorPanel editorPanel) {
		this.preferencesManager = PreferencesManager.getInstance();
		this.editorPanel = editorPanel;

		this.setTitle("Preferences");
		this.setSize(300, 200);
		this.setLayout(new BorderLayout());
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);


		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(3, 2));
		panel.add(new JLabel("Font Size"));
		fontSizeField = new JTextField();
		fontSizeField.setText(String.valueOf(preferencesManager.getFontSize()));
		panel.add(fontSizeField);

		panel.add(new JLabel("Theme"));
		themeComboBox = new JComboBox<>(new String[]{"Light", "Dark"});
		themeComboBox.setSelectedItem(preferencesManager.getTheme());
		panel.add(themeComboBox);

		panel.add(new JLabel(""));

		JPanel buttonPanel = new JPanel();
		JButton applyButton = new JButton("Apply");
		buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.add(applyButton);
		panel.add(buttonPanel);


		applyButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				applyPreferences();
			}
		});

		add(panel);
	}

	private void applyPreferences() {
		int fontSize = Integer.parseInt(this.fontSizeField.getText());
		String theme = this.themeComboBox.getSelectedItem().toString();

		preferencesManager.setFontSize(fontSize);
		preferencesManager.setTheme(theme);

		this.editorPanel.updatePreferences();

		dispose();

	}
}




