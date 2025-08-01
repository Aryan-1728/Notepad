package com.notepad.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FindReplaceDialog extends JDialog{
    private EditorPanel editorPanel;
    private boolean isReplace;
    private JTextField findField;
    private JTextField replaceField;

    public FindReplaceDialog (EditorPanel editorPanel,boolean isReplace){
        this.editorPanel =editorPanel;
        this.isReplace = isReplace;

        this.setTitle(this.isReplace ? "Find and Replace" : "Find");
        this.setSize(400,200);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(this.isReplace ? 3:2,2));
        panel.add(new JLabel("Find"));
        this.findField = new JTextField();
        panel.add(findField);

        if(isReplace){
        panel.add(new JLabel("Replace"));
        this.replaceField = new JTextField();
        panel.add(replaceField);
        }
        
        JPanel buttonPanel = new JPanel();
        JButton findNextButton = new JButton("Find Next");
        buttonPanel.add(findNextButton);
        findNextButton.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent ae){
                findNext();
            }
        });
        
        if(isReplace){
            JButton replaceButton = new JButton("Replace");
            JButton replaceAllButton = new JButton("Replace All");
            buttonPanel.add(replaceButton);
            buttonPanel.add(replaceAllButton);

            replaceButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent ae){
                    replace();
                }
            });

            replaceAllButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent ae){
                    replaceAll();
                }
            });
        }
        this.add(panel,BorderLayout.CENTER);
        this.add(buttonPanel,BorderLayout.SOUTH);

    }

    private void findNext(){
        String findText = this.findField.getText();
        String text = editorPanel.getTextArea().getText();
        int caretPosition = this.editorPanel.getTextArea().getCaretPosition();
        int searchIndex = text.indexOf(findText, caretPosition);

        if(searchIndex != -1){
            this.editorPanel.getTextArea().setSelectionStart(searchIndex);
            this.editorPanel.getTextArea().setSelectionEnd(searchIndex + findText.length());
        }else{
            JOptionPane.showMessageDialog(this, "Text NOt Found");
        }
    }

    private void replace(){
        String findText = this.findField.getText();
        String replaceText = this.replaceField.getText();
        String selectedText = this.editorPanel.getTextArea().getSelectedText();
        if(selectedText != null && findText.equals(selectedText)){
            this.editorPanel.getTextArea().replaceSelection(replaceText);
        }
        this.findNext();
    }

    private void replaceAll(){
        String findText = this.findField.getText();
        String replaceText = this.replaceField.getText();
        String text = this.editorPanel.getTextArea().getText();

        text = text.replace(findText, replaceText);
        this.editorPanel.getTextArea().setText(text);
        JOptionPane.showMessageDialog(this, "All occurences replaced");
    } 
}

