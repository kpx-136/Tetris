package main;

import java.awt.Color;

import javax.swing.JFrame;

public class Window extends JFrame {
	int score; 
	Block nextBlock; 
	boolean gameOver;
	SidePanel sp;
	
	void updateSpVariables() {
		sp.score = score; 
		sp.nextBlock = nextBlock;
		sp.gameOver = gameOver;
		sp.scoreLabel.setText(sp.formatScore());
		sp.gameOverText.setText(sp.got());
		sp.blk.update(nextBlock);
	}
	public Window() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setTitle("Tetris");
		this.setSize(540, 650);
		this.setLayout(null);
		this.setResizable(false);
		this.getContentPane().setBackground(new Color(0x123456));
		sp = new SidePanel(score, nextBlock, gameOver);
		Grid grid = new Grid(20,10, this);
		this.add(grid);
		this.add(sp);
		this.setLocationRelativeTo(null);
		this.setVisible(true);
		grid.requestFocusInWindow();
	}
	
	public static void main(String[] args) {
		new Window();
	}

}
