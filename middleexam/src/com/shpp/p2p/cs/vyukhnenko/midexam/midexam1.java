package com.shpp.p2p.cs.vyukhnenko.midexam;

import acm.graphics.*;

import acm.util.RandomGenerator;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;
import java.awt.event.MouseEvent;


public class midexam1 extends WindowProgram{

    private GOval[] snows;
    private double [] amplitude ;
    private double [] angle ;
    private double [] axis ;
    private double [] speed ;
    private double [] startY;
    private double wind;
    private static final int SNOWS_COUNT = 30;
    //Constant that contains FPS
    private static final int TARGET_FPS = 30;
    //Constant that contains delay
    private static final int DELAY = 1000 / TARGET_FPS;


    public void run() {
        drawSnow();
        paramsForSnow();
        addMouseListeners();
        createAnimation();
    }


    public void mouseClicked(MouseEvent e){
        if(wind == 0){
            if(e.getX() < getWidth()/2){ //left
                wind = -10;
            }else{
                wind = 10;
            }
        }else{
            wind = 0;
        }

    }

    private void paramsForSnow() {
        int lengthSnows = snows.length;
        RandomGenerator rgen = RandomGenerator.getInstance();
        amplitude = new double[lengthSnows];
        angle = new double[lengthSnows];
        axis = new double[lengthSnows];
        speed = new double[lengthSnows];
        startY = new double[lengthSnows];
        for(int i = 0; i < snows.length; i++){
            amplitude[i] = rgen.nextDouble(5,50);
            angle[i] = rgen.nextDouble(0.1,0.9);
            axis[i] = snows[i].getX();
            speed[i] = (double) getHeight() / rgen.nextDouble(40,180);
            startY[i] = snows[i].getY();
        }
    }

    private void drawSnow() {
        snows = new GOval[SNOWS_COUNT];
        RandomGenerator rgen = RandomGenerator.getInstance();
        for(int i = 0 ; i < SNOWS_COUNT; i++){

            double x = rgen.nextDouble(0,getWidth());
            double y = rgen.nextDouble(-getHeight(), 0);
            double size = rgen.nextDouble(10,40);
            Color color = rgen.nextColor();
            snows[i] = drawCircle(x,y,size,color);
        }
    }

    private void createAnimation() {
        while(true){
            for (int i = 0; i < snows.length; i++) {

                double y = snows[i].getY() + speed[i];
                double x = axis[i]  + amplitude[i] * Math.sin(angle[i]);
                angle[i] += 0.1;
                axis[i] += wind;

                snows[i].setLocation(x, y);

                if(snows[i].getY() > getHeight()){
                    snows[i].setLocation(x, startY[i]);
                }
                if(axis[i] > getWidth()){
                    axis[i] -= getWidth();
                }else if(axis[i] < 0){
                    axis[i] += getWidth();
                }
            }
            pause(DELAY);
        }

    }

    private GOval drawCircle(double x, double y, double size, Color color) {
        GOval circle = new GOval(x, y, size, size);
        circle.setFilled(true);
        circle.setColor(color);

        add(circle);
        return circle;
    }
}
