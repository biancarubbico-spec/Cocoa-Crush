public class Board{
    private HotCocoa[][] board;
    private static int rows = 6;
    private static int cols = 6;

    public Board(int rows, int cols){
        this.board = new HotCocoa[rows][cols];
        initializeBoard();
    }

    public void initializeBoard(){
        // Fill the board with HotCocoa objects of different flavours
        for (int r = 0; r < rows; r++){
            for (int c = 0; c < cols; c++){
                board[r][c] = HotCocoa.getRandomCocoa();
            }
        }
    }

    public void displayBoard(){
        // Display the current state of the board - WAIT ON BIANCA
    }

    public HotCocoa selectCocoa(int row, int col){
        // Select a HotCocoa tile at the specified position
        board[row][col].setTileSelected(true);
        return board[row][col];
    }

    public void replaceCocoa(int row, int col){
        // Replace the HotCocoa tile at the specified position with a new one
        board[row][col] = HotCocoa.getRandomCocoa();
    }
}
