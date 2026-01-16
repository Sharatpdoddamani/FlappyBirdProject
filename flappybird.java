package myprojects;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class flappybird extends JPanel implements ActionListener,KeyListener{
	
	int boardwidth = 360;
	int boardheight= 640;
	
	//Images
	Image backgroundImg;
	Image birdImg;
	Image toppipeimg;
	Image bottompipeimg;
	
	//Bird
	int birdX=boardwidth/8;
	int birdY=boardheight/2;
	int birdwidth = 34;
	int birdheight = 24;
	
	class bird{
		int x= birdX;
		int y=birdY;
		int width = birdwidth;
		int heigth = birdheight;
		Image img;
		
		bird(Image img){
			this.img=img;
		}
		
	}
	int pipeX=boardwidth;
	int pipeY=0;
	int pipewidth=64;
	int pipeheigth=512;
	
	class Pipe{
		int x=pipeX;
		int y=pipeY;
		int width=pipewidth;
		int heigth=pipeheigth;
		Image img;
		boolean passed = false;
		
		Pipe(Image img){
			this.img=img;
		}
	}
	
	bird Bird;
	int velocityx= -4;
	int velocityy=0;
	int gravity=1;
	ArrayList<Pipe> pipes;
	Random random = new Random();
	
	Timer gameloop;
	Timer placePipesTimer;
	boolean gameover = false;
	double score=0;
	double highscore=0;
	
	flappybird(){
		setPreferredSize(new Dimension(boardwidth,boardheight));
		//setBackground(Color.blue);
		setFocusable(true);
		addKeyListener(this);
		
		//load image
		backgroundImg=new ImageIcon("C:\\Users\\shara\\OneDrive\\Desktop\\flappybirdbg.png").getImage();		
		birdImg=new ImageIcon("C:\\Users\\shara\\OneDrive\\Desktop\\flappybird.png").getImage();	
		toppipeimg=new ImageIcon("C:\\Users\\shara\\OneDrive\\Desktop\\toppipe.png").getImage();	
		bottompipeimg=new ImageIcon("C:\\Users\\shara\\OneDrive\\Desktop\\bottompipe.png").getImage();	     
		
		Bird = new bird(birdImg);
		pipes=new ArrayList<Pipe>();
		
		//place pipes timer
		placePipesTimer=new Timer(1500,new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
				placePipes();
			}
		});
		placePipesTimer.start();
		
		//gametimer
		gameloop = new Timer(1000/60,this);
		gameloop.start();
	}
	
	public void placePipes() {
			int randompipey=(int)(pipeY-pipeheigth/4-Math.random()*(pipeheigth/2));
			int openingspace=boardheight/4;
			Pipe toppipe=new Pipe(toppipeimg);
			toppipe.y=randompipey;
			pipes.add(toppipe);
			
			Pipe bottompipe = new Pipe(bottompipeimg);
			bottompipe.y=toppipe.y + pipeheigth + openingspace;
			pipes.add(bottompipe);
	}
	

	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	private void draw(Graphics g) {
		System.out.println("draw");
		//background
		g.drawImage(backgroundImg,0,0,boardwidth,boardheight,null);
		 //bird
		g.drawImage(Bird.img,Bird.x,Bird.y,Bird.width,Bird.heigth,null);
	
	//pipe
	for(int i=0;i<pipes.size();i++) {
		Pipe pipe = pipes.get(i);
		g.drawImage(pipe.img,pipe.x,pipe.y,pipe.width,pipe.heigth,null);
	}
	g.setColor(Color.white);
	g.setFont(new Font("Arial",Font.PLAIN,16));
	if(gameover) {
		g.drawString("Game Over : "+String.valueOf((int)score),10,35);}
		else {
			g.drawString(String.valueOf((int)score),10,15);
		}
	if(score==100) {
		g.drawString("You Beat The Game!!!",100,100);
	}
	g.drawString("High Score: " + (int)highscore, 150, 15);
		
	}
	public void move() {
		//bird
		velocityy+=gravity;
		Bird.y+=velocityy;
		Bird.y=Math.max(Bird.y,0);
		
		for(int i=0;i<pipes.size();i++) {
			Pipe pipe=pipes.get(i);
			pipe.x+=velocityx;
			if(!pipe.passed && Bird.x > pipe.x+pipe.width) {
				pipe.passed=true;
				score+=0.5;
			}
			
			
			if(collision(Bird,pipe)) {
				gameover=true;
			}
		}
		if(Bird.y>boardheight) {
			gameover=true;
		}
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		move();
		repaint();
		if(gameover) {
			placePipesTimer.stop();
			gameloop.stop();
		}
		if (gameover) {
		    if (score > highscore) {
		        highscore = score;
		    }
		}
		if (!gameover) {
		    if (score == 100) {
		        gameloop.stop();
		    }
		}
		
	}
	
	public boolean collision(bird a,Pipe b) {
		return a.x<b.x+b.width &&
				a.x+a.width>b.x &&
				a.y<b.y+b.heigth &&
				a.y +a.heigth > b.y;
	}
	
	
	@Override
	public void keyTyped(KeyEvent e) {
		
	}
	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode()==KeyEvent.VK_SPACE) {
			velocityy=-9;
			if(gameover) {
				Bird.y=birdY;
				velocityy=0;
				pipes.clear();
				score=0;
				gameover=false;
				gameloop.start();
				placePipesTimer.start();
			}
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		
	}
}
	