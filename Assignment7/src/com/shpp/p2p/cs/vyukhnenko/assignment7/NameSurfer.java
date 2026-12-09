package com.shpp.p2p.cs.vyukhnenko.assignment7;

/*
 * File: NameSurfer.java
 * ---------------------
 * When it is finished, this program will implements the viewer for
 * the baby-name database described in the assignment handout.
 */

import com.shpp.cs.a.simple.SimpleProgram;

import javax.swing.*;
import java.awt.event.*;

public class NameSurfer extends SimpleProgram implements NameSurferConstants {
    private JTextField nameOfPerson;
    private JButton graphButton;
    private JButton clearButton;
    private NameSurferGraph graphImage;
    public static final String NAMES_DATA_FILE = "Assignment7/names-data.txt";
    private NameSurferDataBase dataBase;



    /* Method: init() */

    /**
     * This method has the responsibility for reading in the data base
     * and initializing the interactors at the top of the window.
     */
    public void init() {
        try {
            dataBase = new NameSurferDataBase(NAMES_DATA_FILE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Database file not found!\nPlease check the file path:\n" + NAMES_DATA_FILE,
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JLabel beforeName = new JLabel("Name: ");
        add(beforeName, NORTH);

        nameOfPerson = new JTextField(30);
        this.add(nameOfPerson, NORTH);
        nameOfPerson.addActionListener(this);

        graphButton = new JButton("Graph");
        this.add(graphButton, NORTH);

        clearButton = new JButton("Clear");
        this.add(clearButton, NORTH);

        graphImage = new NameSurferGraph();
        add(graphImage);

        this.addActionListeners();

        revalidate();
        repaint();

        dataBase = new NameSurferDataBase(NAMES_DATA_FILE);


    }

    /* Method: actionPerformed(e) */


    /**
     * This class is responsible for detecting when the buttons are
     * clicked, so you will have to define a method to respond to
     * button actions.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("Graph") || e.getSource() == nameOfPerson) {
            String name = nameOfPerson.getText();

            if (!name.isBlank()) {
                NameSurferEntry entry = dataBase.findEntry(name);

                if (entry != null) {
                    this.graphImage.addEntry(entry);
                    graphImage.update();
                    nameOfPerson.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Nothing found.");
                }
            }
        } else if (cmd.equals("Clear")) {
            this.graphImage.clear();
            graphImage.update();
            nameOfPerson.setText("");
        }
    }
}
