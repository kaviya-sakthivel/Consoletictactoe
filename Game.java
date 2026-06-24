import java.util.Scanner;

public class Game {

    Board board;
    Scanner sc;

    public Game() {
        board = new Board();
        sc = new Scanner(System.in);
    }

    public void start() {

        char currentPlayer = 'X';

        while (true) {

            board.display();

            System.out.println("Player " + currentPlayer);
            System.out.print("Enter row and column: ");

            int row = sc.nextInt();
            int col = sc.nextInt();

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid Position");
                continue;
            }

            if (!board.isEmpty(row, col)) {
                System.out.println("Cell Already Occupied");
                continue;
            }

            board.placeMove(new Move(row, col), currentPlayer);

            if (board.checkWin(currentPlayer)) {
                board.display();
                System.out.println("Player " + currentPlayer + " Wins!");
                break;
            }

            if (board.isFull()) {
                board.display();
                System.out.println("Match Draw!");
                break;
            }

            if (currentPlayer == 'X')
                currentPlayer = 'O';
            else
                currentPlayer = 'X';
        }
    }
}
