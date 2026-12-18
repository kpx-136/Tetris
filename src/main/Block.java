package main;

import javax.swing.JPanel;

public class Block{
	
	Grid grid;
	int id; 
	int rotationState;
	GridCell[][] cells;
	int row_offset; 
	int col_offset; 
	
	Block(Grid g) {
		this.grid = g;
		this.rotationState = 0;
		this.row_offset = 0; 
		this.col_offset = 0; 
	}
	
	void move(int rows, int cols) {
		this.row_offset += rows; 
		this.col_offset += cols;
	}
	
	void moveLeft() {
		this.move(0, -1);
		for (int i = 0; i < cells[rotationState].length; i++) {
			GridCell pos = new GridCell(0,0);
			pos.row = cells[rotationState][i].row+row_offset;
			pos.col = cells[rotationState][i].col+col_offset;
			if(pos.col<0 || !grid.isEmpty(pos)) {
				this.move(0, 1);
				break;
			}
		}
	}
	
	void moveRight() {
		this.move(0, 1);
		for (int i = 0; i < cells[rotationState].length; i++) {
			GridCell pos = new GridCell(0,0);
			pos.row = cells[rotationState][i].row+row_offset;
			pos.col = cells[rotationState][i].col+col_offset;
			if(pos.col>=grid.cols || !grid.isEmpty(pos)) {
				this.move(0, -1);
				break;
			}
		}
	}
	
	void moveDown() {
		this.move(1, 0);
		for (int i = 0; i<cells[rotationState].length; i++) {
			GridCell pos = new GridCell(0,0);
			pos.row = cells[rotationState][i].row+row_offset;
			pos.col = cells[rotationState][i].col+col_offset;
			if(pos.row >= grid.rows || !grid.isEmpty(pos)) {
				this.move(-1, 0);
				this.grid.lockBlock(this);
				break;
			}
		}
	}
	
	void rotate() {
		if(rotationState == 3)
			rotationState = 0; 
		else
			rotationState++;
		GridCell[] tiles = this.cells[rotationState]; 
		for (int i = 0; i<tiles.length; i++) {
			int row = tiles[i].row + row_offset;
			int col = tiles[i].col + col_offset; 
			GridCell pos = new GridCell(row, col);
			if(row < 0 || row >= grid.rows || col < 0 || col >= grid.cols || !grid.isEmpty(pos)) {
				if(rotationState == 0)
					rotationState = 3; 
				else
					rotationState--;
				break;
			}
		} 
	}
	
}
