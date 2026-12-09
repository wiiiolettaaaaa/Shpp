package com.shpp.p2p.cs.vyukhnenko.assignment7;

/*
 * File: NameSurferGraph.java
 * ---------------------------
 * This class represents the canvas on which the graph of
 * names is drawn. This class is responsible for updating
 * (redrawing) the graphs whenever the list of entries changes
 * or the window is resized.
 */

import acm.graphics.*;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class NameSurferGraph extends GCanvas
        implements NameSurferConstants, ComponentListener {

    private ArrayList<NameSurferEntry> names = new ArrayList<>();

    /**
     * Creates a new NameSurferGraph object that displays the data.
     */
    public NameSurferGraph() {
        this.setPreferredSize(new Dimension(590, 400));
        addComponentListener(this);

    }


    /**
     * Clears the list of name surfer entries stored inside this class.
     */
    public void clear() {
        names.clear();
    }


    /* Method: addEntry(entry) */

    /**
     * Adds a new NameSurferEntry to the list of entries on the display.
     * Note that this method does not actually draw the graph, but
     * simply stores the entry; the graph is drawn by calling update.
     */
    public void addEntry(NameSurferEntry entry) {
        if (entry != null && !names.contains(entry)) {
            names.add(entry);
        }
    }


    /**
     * Updates the display image by deleting all the graphical objects
     * from the canvas and then reassembling the display according to
     * the list of entries. Your application must call update after
     * calling either clear or addEntry; update is also called whenever
     * the size of the canvas changes.
     */
    public void update() {
        removeAll();

        paintVerticalLine();
        paintHorizontalLine();
        displayGraphic();

    }

    private void displayGraphic() {
        Color[] colors = {Color.BLUE, Color.RED, Color.MAGENTA, Color.BLACK};

        for (int i = 0; i < names.size(); i++) {
            NameSurferEntry currentName = names.get(i);
            String name = currentName.getName();

            Color colorForCurrentName = colors[i % 4];
            for (int v = 0; v < NDECADES - 1; v++) {

                int y1 = getYForRank(currentName.getRank(v));
                int y2 = getYForRank(currentName.getRank(v + 1));
                double x1 = ((double) getWidth() / NDECADES) * v;
                double x2 = ((double) getWidth() / NDECADES) * (v + 1);


                if (currentName.getRank(v) != 0) {
                    createCurrentDecadeLine((int) x1, y1, (int) x2, y2, colorForCurrentName);
                    createNameAndRankLabel(name + " " + currentName.getRank(v),
                            (int) x1,
                            y1,
                            colorForCurrentName);

                } else {
                    createCurrentDecadeLine((int) x1, y1, (int) x2, y2, colorForCurrentName);
                    createNameAndRankLabel(name + " *", (int) x1, y1, colorForCurrentName);
                }
            }
            if (currentName.getRank(NDECADES - 1) != 0) {
                createNameAndRankLabel(name + " " + currentName.getRank(NDECADES - 1),
                        (int) (((double) getWidth() / NDECADES) * (NDECADES - 1)),
                        getYForRank(currentName.getRank(NDECADES - 1)),
                        colorForCurrentName);

            } else {
                createNameAndRankLabel(name + " *",
                        (int) (((double) getWidth() / NDECADES) * (NDECADES - 1)),
                        getYForRank(currentName.getRank(NDECADES - 1)),
                        colorForCurrentName);
            }

        }
    }


    /**
     * Additional method for printing horizontal line
     */
    private void paintHorizontalLine() {
        for (int i = 0, y = GRAPH_MARGIN_SIZE; i < 2; i++, y += getHeight() - (2 * GRAPH_MARGIN_SIZE)) {
            GLine horizontalLine = new GLine(0, y, getWidth(), y);
            horizontalLine.setColor(Color.BLACK);
            add(horizontalLine);
        }
    }

    /**
     * Additional method for printing vertical line
     */
    private void paintVerticalLine() {
        for (int i = 0, num = 0; i < NDECADES; i++, num += 10) {
            int x = (int) (((double) getWidth() / NDECADES) * i);
            GLine verticalLine = new GLine(x, 0, x, getHeight());
            verticalLine.setColor(Color.BLACK);
            add(verticalLine);

            int nextDec = START_DECADE + num;

            GLabel decadeNum = new GLabel(String.valueOf(nextDec));
            decadeNum.setLocation(x, getHeight() - GRAPH_MARGIN_SIZE / 4.0);
            add(decadeNum);

        }
    }

    /**
     * Finds coordinate y for labels
     *
     * @param rank: rank of current decade
     * @return y coordinate
     */
    private int getYForRank(int rank) {
        int graphHeight = getHeight() - 2 * GRAPH_MARGIN_SIZE;
        double divider = (double) MAX_RANK / graphHeight;
        int y = 0;

        if (rank != 0) {
            y = (int) ((rank / divider) + GRAPH_MARGIN_SIZE);
        } else {
            y = getHeight() - GRAPH_MARGIN_SIZE;
        }
        return y;
    }

    private void createCurrentDecadeLine(int x1, int y1, int x2, int y2, Color color) {
        GLine currentDecadeLine = new GLine(x1, y1, x2, y2);
        currentDecadeLine.setColor(color);
        add(currentDecadeLine);
    }

    private void createNameAndRankLabel(String label, int x, int y, Color color) {
        GLabel nameAndRank = new GLabel(label);
        nameAndRank.setLocation(x, y);
        nameAndRank.setColor(color);
        add(nameAndRank);
    }


    /* Implementation of the ComponentListener interface */
    public void componentHidden(ComponentEvent e) {
    }

    public void componentMoved(ComponentEvent e) {
    }

    public void componentResized(ComponentEvent e) {
        update();
    }

    public void componentShown(ComponentEvent e) {
    }
}
