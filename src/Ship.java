public class Ship{
    private int length;
    private int hits;
    private boolean sunk;
    private boolean horizontal;
    private int[][] position;
    public Ship(int length, int row, int col) {
        this.length = length;
        this.hits = 0;
        this.sunk = false;
        this.position = new int[length][2];
    }

    public void setPosition(int startRow, int startCol, int endRow, int endCol) {
        position = new int[length][2];
        int col = Math.min(startCol, endCol);
        if(startRow == endRow) {
            horizontal = true;
            for(int i = 0; i < length; i++) {
                position[i][0] = startRow;
                position[i][1] = col + i;
            }
        }
        else if(startCol==endCol) {
            horizontal = false;
            position = new int[length][2];
            int row = Math.min(startRow, endRow);
            for(int i=0;i<length;i++) {
                position[i][1] = startCol;
                position[i][0] = row + i;
            }
        }
    }

    public int getLength() {
        return length;
    }

    public boolean isSunk() {
        return sunk;
    }

    public void hit() {
        hits++;
        if(hits>=length){
            sunk = true;
        }
    }

    public boolean isHorizontal() {
        return horizontal;
    }

    public void setHorizontal(boolean horizontal) {
        this.horizontal = horizontal;
    }

    public boolean isOccupied(int row,int col) {
        for(int i = 0; i < length; i++){
            if(position[i][0] == row && position[i][1] == col){
                return true;
            }
        }
        return false;
    }
}
