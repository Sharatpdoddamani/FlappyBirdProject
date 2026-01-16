package myprojects;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
public class flappy {
	static JFrame frame;
	static JPanel mainMenu;
	static flappybird gamePanel;
	
	public static void main(String[] args) {
		int boardwidth = 360;
		int boardheight= 640;
		
		frame = new JFrame("Flappy Bird");
		//frame.setVisible(true);
		frame.setSize(boardwidth,boardheight);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		mainMenu=new BackgroundPanel("C:\\Users\\shara\\OneDrive\\Desktop\\flappybirdbg.png");
		mainMenu.setLayout(new GridBagLayout());
		
		GridBagConstraints gbc=new GridBagConstraints();
		gbc.insets=new Insets(10,10,10,10);
		
		JButton startbutton=new JButton("Start game");
		JButton exitbutton = new JButton("Exit");
		
		startbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				startGame();
			}
		});
		
		exitbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		gbc.gridx=0;
		gbc.gridy=0;
		mainMenu.add(startbutton,gbc);
		gbc.gridy=1;
		mainMenu.add(exitbutton,gbc);
		frame.add(mainMenu);
		frame.setVisible(true);
	}
		
		public static void startGame() {
		frame.remove(mainMenu);
		gamePanel=new flappybird();
		frame.add(gamePanel);
		frame.pack();
		gamePanel.requestFocus();
		frame.setVisible(true);
	}

}
class BackgroundPanel extends JPanel {
    private Image backgroundImage;

    public BackgroundPanel(String filePath) {
        backgroundImage = new ImageIcon(filePath).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}