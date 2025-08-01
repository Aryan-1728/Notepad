package com.notepad.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.undo.UndoManager;
import javax.swing.JOptionPane;
import javax.swing.undo.UndoManager;

import com.notepad.util.*;




public class MenuBar extends JMenuBar {
    private EditorPanel editorPanel;
    private UndoManager undoManager;
    private FileHandler fileHandler;
    private File currentFile;
    public MenuBar(EditorPanel editorPanel) {
        this.editorPanel = editorPanel;
        this.undoManager = new UndoManager();
        this.editorPanel.getTextArea().getDocument().addUndoableEditListener(undoManager);
        EncryptionStrategy encryptionStrategy = new CeaserCipher(4);
        this.fileHandler = new FileHandler(encryptionStrategy);

        this.createFileMenu();
        this.createEditMenu();
        this.createSettingsMenu();
    }

    private void createFileMenu(){
        JMenu fileMenu = new JMenu("File");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        add(fileMenu);

        openItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                openFile();
            }
        });

        saveItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                saveFile(false);
            }
        });

        saveAsItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                saveFile(true);
            }
        });
    }

    private void openFile(){
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(null);
        if(result == JFileChooser.APPROVE_OPTION){
            File file = fileChooser.getSelectedFile();
            try{
                String content;
                if(file.getName().endsWith(".ag")){
                    content = fileHandler.openFile(file, true);
                }else{
                    content = fileHandler.openFile(file, false);
                }
                this.currentFile = file;
                this.editorPanel.getTextArea().setText(content);
            }catch(Exception e){
                e.printStackTrace();
                JOptionPane.showMessageDialog(this,"Error opening in file");
            }
        }
    }

    private void saveFile(boolean saveAs){
        if(saveAs || currentFile == null){
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(null);
            if(result == JFileChooser.APPROVE_OPTION){
                File file = fileChooser.getSelectedFile();
                if(! file.getName().endsWith(".ag")){
                    JOptionPane.showMessageDialog(this, "Cannot save file with other extension");
                    return;
                }
                this.fileHandler.saveFile(file, this.editorPanel.getTextArea().getText(), true);
                this.currentFile = file;
            }
        }else{
            if(! currentFile.getName().endsWith(".ag")){
                this.fileHandler.saveFile(currentFile, this.editorPanel.getTextArea().getText(), false);
            }else{
                this.fileHandler.saveFile(currentFile, this.editorPanel.getTextArea().getText(), true);
            }
        }
    }

    private void createEditMenu(){
        JMenu editMenu = new JMenu("Edit");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");
        JMenuItem undoItem = new JMenuItem("Undo");
        JMenuItem redoItem = new JMenuItem("redo");
        JMenuItem findItem = new JMenuItem("Find");
        JMenuItem replaceItem = new JMenuItem("Replace");

        cutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editorPanel.getTextArea().cut();
            }
        });

        copyItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editorPanel.getTextArea().copy();
            }
        });

        pasteItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editorPanel.getTextArea().paste();
            }
        });

        undoItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(undoManager.canUndo()){
                    undoManager.undo();
                }
            }
        });

        redoItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(undoManager.canRedo()){
                    undoManager.redo();
                }
            }
        });

        findItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                FindReplaceDialog findReplaceDialog = new FindReplaceDialog(editorPanel, false);
                findReplaceDialog.setVisible(true);
            }
        });
        replaceItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                FindReplaceDialog findReplaceDialog = new FindReplaceDialog(editorPanel, true);
                findReplaceDialog.setVisible(true);
            }
        });

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.add(undoItem);
        editMenu.add(redoItem);
        editMenu.add(findItem);
        editMenu.add(replaceItem);
        add(editMenu);

    }

    private void createSettingsMenu(){
        JMenu settingsMenu = new JMenu("Setiings");
        JMenuItem preferencesItem = new JMenuItem("Preferences");
        settingsMenu.add(preferencesItem);
        add(settingsMenu);

        preferencesItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                PreferencesDialog preferencesDialog = new PreferencesDialog(editorPanel);
                preferencesDialog.setVisible(true);
            }
        });
    }
}

