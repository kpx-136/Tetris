package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class SidePanel extends JPanel{
	
	int score;
	Block nextBlock;
	boolean gameOver;
	JLabel scoreLabel;
	BlockPreview blk;
	JLabel gameOverText;
	
	String formatScore() {
		return "Score: \n%d".formatted(score);
	}
	
	String got() {
	    return gameOver
	        ? "<html><div style='width:150px; text-align:center;'>"
	          + "<h1>GAME OVER.</h1>"
	          + "Press Enter to restart."
	          + "</div></html>"
	        : "";
	}
	
	public SidePanel(int score, Block next, boolean gameOver) {
		this.score = score; 
		this.nextBlock = next;
		this.gameOver = gameOver;
		this.blk = new BlockPreview(next);
		this.setBounds(320, 10, 200, 600);
		this.setBackground(new Color(0x4a494e));
		
		JLabel title = new JLabel("TETRIS"); 
		Font titleFont = new Font(Font.MONOSPACED, Font.BOLD, 45);
		title.setFont(titleFont);
		title.setForeground(new Color(0x2ffa09));
		
		scoreLabel = new JLabel(formatScore());
		Font textFont = new Font(Font.MONOSPACED, Font.BOLD, 20);
		scoreLabel.setFont(textFont);
		scoreLabel.setForeground(new Color(0xffffff));
		
		JLabel nextBlockPanel = new JLabel("NEXT BLOCK: ");
		Font textFont2 = new Font(Font.MONOSPACED, Font.PLAIN, 20);
		nextBlockPanel.setFont(textFont2);
		nextBlockPanel.setForeground(new Color(0x2ffa09));
		
		gameOverText = new JLabel(got());
		gameOverText.setHorizontalAlignment(JLabel.CENTER);
		gameOverText.setFont(textFont);
		gameOverText.setForeground(new Color(0xffffff));
		
		this.add(title);
		this.add(scoreLabel);
		this.add(nextBlockPanel);
		this.add(blk);
		this.add(gameOverText);
		this.setVisible(true);;
	}

}