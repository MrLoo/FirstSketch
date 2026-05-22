/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package processingExample;

/**
 *
 * @author 090464
 */
import processing.core.PApplet;

public class MySketch extends PApplet {

  
    public void settings(){
	//sets the size of the window
        size (400,400);
    }
    
    public void setup(){
	//sets the background colour using R,G,B (https://rgbcolorpicker.com/)
        background(100,100,100);
    }
    
    public void draw(){
        fill(255); //set the colour
        ellipse(200,200, 150,100); //fills the ellipse with the colour
    }

}


