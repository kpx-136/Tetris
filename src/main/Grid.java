package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.Timer;

public class Grid extends JPanel implements KeyListener {
	int rows; 
	int cols;
	Window win;
	int cellSize = 30; 
	static int[][] grid;
	boolean gameOver;
	int score;
	int increase;
	
	public Color[] getColors() {
		final Color grey = new Color(0x4a494e);
		final Color cyan = new Color(0x01f1f2);
		final Color orange = new Color(0xef8201);
		final Color green = new Color(0x02f102);
		final Color yellow = new Color(0xf8e608);
		final Color red = new Color(0xf00001);
		final Color blue = new Color(0x0100f1);
		final Color purple = new Color(0xa001f1);
		Color[] colors = {grey, cyan, orange, green, yellow, red, blue, purple};
		return colors;
	}
	
	public List<Block> getAllBlocks() {
		List<Block> blocks = new ArrayList<Block>();
		blocks.add(new Iblock(this));
		blocks.add(new Jblock(this));
		blocks.add(new Lblock(this));
		blocks.add(new Oblock(this));
		blocks.add(new Sblock(this));
		blocks.add(new Tblock(this));
		blocks.add(new Zblock(this));
		return blocks;
	}
	
	List<Block> blocks = getAllBlocks();
	
	Block getRandomBlock() {
		if(blocks.size() == 0) {
			blocks = getAllBlocks();	
		}
		Random rand = new Random();
		int randIndex = rand.nextInt(blocks.size());
		Block randomBlock = blocks.get(randIndex); 
		blocks.remove(randomBlock); 
		return randomBlock;
	}
	

	Block currentBlock;
	Block nextBlock;
	
	public Grid(int rows, int cols, Window w) {
		this.win = w;
		this.rows = rows; 
		this.cols = cols;
		this.setBounds(10, 10, this.cellSize * this.cols, this.cellSize * this.rows);
		this.setBackground(new Color(0x123456));
		this.initialize();
		this.setFocusable(true);
		this.addKeyListener(this);
	}
	
	void updateWinVariables() {
		win.gameOver = gameOver;
		win.score = score;
		win.nextBlock = nextBlock;
		win.updateSpVariables();
	}
	
	void initialize(){
		grid = new int[rows][cols];
		for (int i = 0; i<rows; i++) {
			for (int j = 0; j<cols; j++) {
				grid[i][j] = 0; 
			}
		}
		gameOver = false;
		score = 0;
		increase = 0;
		
		blocks = getAllBlocks();
		currentBlock = getRandomBlock();
		nextBlock = getRandomBlock();
		timer.setDelay(1000);
		updateWinVariables();
		timer.restart();
		
		repaint();
	}
	
	int max(int n1, int n2) {
		if(n1 >= n2)
			return n1; 
		else
			return n2;
	}
	
	Timer timer = new Timer(max(200, 1000-increase), e -> {
		currentBlock.moveDown();
		repaint();
	});
	
	void lockBlock(Block b) {
		drawBlock(b);
		checkRows();
		currentBlock = nextBlock;
		
		for(int i = 0; i < currentBlock.cells[currentBlock.rotationState].length; i++) {
			int row = currentBlock.cells[currentBlock.rotationState][i].row + currentBlock.row_offset;
			int col = currentBlock.cells[currentBlock.rotationState][i].col + currentBlock.col_offset;
			if(row < 0 || row >=rows || col < 0 || col >= cols || grid[row][col] != 0) {
				gameOver = true;
				timer.stop();
				break;
			}
		}
		
		if(!gameOver) {
			nextBlock = getRandomBlock();
			timer.restart();
		}
		updateWinVariables();
		
	}
	
	void checkRows() {
		int completed = 0;
		for (int i = rows-1; i>=0; i--) {
			boolean isComplete = true;
			for (int j = 0; j<grid[i].length; j++) {
				if(grid[i][j] == 0) {
					moveRowDown(i, completed);
					isComplete = false;
					break;
				}
			}
			if(isComplete) {
				completed++;
				score += 1; 
				increase = (score/5)*100;
				timer.setDelay(max(200, 1000-increase));
				clearRow(i);
			}
		}
		updateWinVariables();
	}
	
	void moveRowDown(int row, int completed) {
		for (int i = 0; i<grid[row].length; i++) {
			grid[row+completed][i] = grid[row][i];
			if(completed != 0)
				grid[row][i] = 0;
		}
	}
	
	void clearRow(int row) {
		for (int i = 0; i<grid[row].length; i++) {
			grid[row][i] = 0;
		}
	}
	
	static void drawBlock(Block b) {
		GridCell[] tiles = b.cells[b.rotationState]; 
		for (int i = 0; i< tiles.length; i++) {
			int row = tiles[i].row + b.row_offset;
			int col = tiles[i].col + b.col_offset; 
			grid[row][col] = b.id;
		}
	}
	
	boolean isEmpty(GridCell g) {
		if(grid[g.row][g.col] != 0) {
			return false;
		} 
		return true;
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Color[] colors = getColors();
		Graphics2D g2D = (Graphics2D) g;
		for (int i = 0; i<rows; i++) {
			for (int j = 0; j < cols; j++) {
				g2D.setColor(colors[grid[i][j]]);
				g2D.fillRect(j*this.cellSize, i*this.cellSize, cellSize, cellSize);
				g2D.setColor(new Color(0x80ffffff));
				g2D.drawRect(j*this.cellSize, i*this.cellSize, cellSize, cellSize);
			}
		}
		
		if(!gameOver) {
			GridCell[] tiles = currentBlock.cells[currentBlock.rotationState];
			for (int i = 0; i<tiles.length; i++) {
				int row = tiles[i].row + currentBlock.row_offset;
				int col = tiles[i].col + currentBlock.col_offset; 
				g2D.setColor(colors[currentBlock.id]);
				g2D.fillRect(col*cellSize,row*cellSize,cellSize,cellSize);
				g2D.setColor(new Color(0x80ffffff));
				g2D.drawRect(col*cellSize, row*cellSize, cellSize, cellSize);
			}
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		if(!gameOver) {
			switch(e.getKeyCode()) {
				case 37: 
					currentBlock.moveLeft();
				break;
				case 38: 
					currentBlock.rotate(); 
				break; 
				case 39: 
					currentBlock.moveRight(); 
				break; 
				case 40: 
					currentBlock.moveDown();
				break;
			}
		}
		else {
			if(e.getKeyCode() == 10) {
				this.initialize();
			}
		}
		
		repaint();
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
	}
}
