package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class BlockPreview extends JPanel {
	
	Block blk;
	int[][] grid = new int[4][4];
	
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
	
	void initialize() {
		for (int i = 0; i < 4; i++) {
			for(int j = 0; j<4; j++) {
				grid[i][j] = 0;
			}
		}
	}
	
	void update(Block b) {
		this.blk = b;
		this.initialize();
		for(int i = 0; i<blk.cells[0].length; i++) {
			GridCell pos = blk.cells[0][i];
			int row = pos.row;
			int col = pos.col;
			switch(blk.id) {
				case 6: 
				case 2: 
				case 3: 
				case 5: 
					row += 1;
				break;
				case 7: 
					col += 1;
				break;
				case 4: 
					col += 1; 
					row += 1;
				break;
			}
			grid[row][col]= blk.id; 
		}
		
		this.repaint();
		
	}
	
	BlockPreview(Block blk) {
		this.blk = blk;
		
		this.setPreferredSize(new Dimension(120, 120));
		this.setBounds(400, 10, 120, 120);
		
		this.initialize();
		if(blk != null) {
			
			for(int i = 0; i<blk.cells[0].length; i++) {
				GridCell pos = blk.cells[0][i];
				int row = pos.row;
				int col = pos.col;
				switch(blk.id) {
					case 6: 
					case 2: 
					case 3: 
					case 5: 
						row += 1;
					break;
					case 7: 
						col += 1;
					break;
					case 4: 
						col += 1; 
						row += 1;
					break;
				}
				grid[row][col]= blk.id; 
			}
			
		}
		
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2D = (Graphics2D)g;
		Color[] colors = getColors();
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j<4; j++) {
				g2D.setColor(colors[grid[i][j]]);
				g2D.fillRect(j*30, i*30, 30, 30);
				if(grid[i][j] != 0) {
					g2D.setColor(new Color(0x80ffffff));
					g2D.drawRect(j*30, i*30, 30, 30);
				}
			}
		}
	}

}
