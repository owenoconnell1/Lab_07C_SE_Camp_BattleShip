import java.util.Random;

public class GameBoard {
    private int rows = 10;
    private int cols = 10;
    private Ship[] ships;
    private int[][] grid;
    private int totalHits;
    private int totalMisses;

    public GameBoard(int rows,int cols) {
        grid = new int[rows][cols];
        totalHits = 0;
        totalMisses = 0;
        ships = new Ship[5];
        ships[0] = new Ship(5,0,0);
        ships[1] = new Ship(4,0,0);
        ships[2] = new Ship(3,0,0);
        ships[3] = new Ship(3,0,0);
        ships[4] = new Ship(2,0,0);
    }

    public void placeShips() {
        Random rand = new Random();
        for(Ship ship:ships) {
            boolean placed = false;
            while(!placed) {
                int row = rand.nextInt(rows);
                int col = rand.nextInt(cols);
                int endRow = row;
                int endCol = col;
                boolean horizontal = new Random().nextBoolean();
                ship.setHorizontal(horizontal);
                if(ship.isHorizontal()) {
                    endCol = col + ship.getLength() - 1;
                    if(endCol>=cols) {
                        continue;
                    }
                }
                else{
                    endRow = row + ship.getLength() -1;
                    if(endRow>=rows) {
                        continue;
                    }
                }
                boolean overlap = false;
                for (Ship s : ships) {
                    if (s != ship) {
                        for (int r = row; r <= endRow; r++) {
                            for (int c = col;c <= endCol; c++) {
                                if (s.isOccupied(r, c)) {
                                    overlap = true;
                                    break;
                                }
                            }
                            if (overlap) break;
                        }
                    }
                    if (overlap) break;
                }
                if (!overlap) {
                    ship.setPosition(row, col, endRow, endCol);
                    placed = true;
                }

            }
        }
    }

    public void addHit() {
        totalHits++;
    }

    public int getHits() {
        return totalHits;
    }

    public void addMiss(){
        totalMisses++;
    }

    public int getMisses() {
        return totalMisses;
    }

    public Ship[] getShips() {
        return ships;
    }
}
