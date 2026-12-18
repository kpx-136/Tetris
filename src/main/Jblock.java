package main;

public class Jblock extends Block {
	Jblock(Grid g) {
		super(g);
		this.id = 6;
		this.cells = new GridCell[4][4];
		
		this.cells[0][0] = new GridCell(0,0);
		this.cells[0][1] = new GridCell(1,0);
		this.cells[0][2] = new GridCell(1,1);
		this.cells[0][3] = new GridCell(1,2);
		
		this.cells[1][0] = new GridCell(0,1);
		this.cells[1][1] = new GridCell(0,2);
		this.cells[1][2] = new GridCell(1,1);
		this.cells[1][3] = new GridCell(2,1);
		
		this.cells[2][0] = new GridCell(1,0);
		this.cells[2][1] = new GridCell(1,1);
		this.cells[2][2] = new GridCell(1,2);
		this.cells[2][3] = new GridCell(2,2);
		
		this.cells[3][0] = new GridCell(0,1);
		this.cells[3][1] = new GridCell(1,1);
		this.cells[3][2] = new GridCell(2,0);
		this.cells[3][3] = new GridCell(2,1);
		
		this.move(0, 3);
	}
}
