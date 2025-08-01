package com.notepad.ui;

import java.awt.BorderLayout;

import javax.swing.JFrame;

public class NotepadFrame extends JFrame {
    private EditorPanel editorPanel;
    public NotepadFrame(){
        this.editorPanel = new EditorPanel();
        setLayout(new BorderLayout());
        add(editorPanel, BorderLayout.CENTER);
        setJMenuBar(new MenuBar(editorPanel));
    }
}
