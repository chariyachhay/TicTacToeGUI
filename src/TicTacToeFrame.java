import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame
{
    private final int ROW = 3;
    private final int COL = 3;

    private String[][] board = new String[ROW][COL];
    private TicTacToeButton[][] buttons = new TicTacToeButton[ROW][COL];

    private String currentPlayer = "X";
    private int moveCount = 0;

    private JButton quitButton;

    public TicTacToeFrame()
    {
        setTitle("Tic Tac Toe");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Panel for the board
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3));

        ButtonListener listener = new ButtonListener();

        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                buttons[row][col] = new TicTacToeButton(row, col);
                board[row][col] = " ";
                buttons[row][col].addActionListener(listener);
                boardPanel.add(buttons[row][col]);
            }
        }

        // Quit button
        quitButton = new JButton("Quit");
        quitButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                JOptionPane.showMessageDialog(null, "Thanks for playing!");
                System.exit(0);
            }
        });

        add(boardPanel, BorderLayout.CENTER);
        add(quitButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private class ButtonListener implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent e)
        {
            TicTacToeButton clickedButton = (TicTacToeButton) e.getSource();
            int row = clickedButton.getRow();
            int col = clickedButton.getCol();

            if (!board[row][col].equals(" "))
            {
                JOptionPane.showMessageDialog(null, "Illegal move! Try again.");
                return;
            }

            board[row][col] = currentPlayer;
            clickedButton.setText(currentPlayer);
            moveCount++;

            if (moveCount >= 5 && isWin(currentPlayer))
            {
                JOptionPane.showMessageDialog(null, "Player " + currentPlayer + " wins!");
                playAgain();
                return;
            }

            if (moveCount >= 7 && isTie())
            {
                JOptionPane.showMessageDialog(null, "It's a Tie!");
                playAgain();
                return;
            }

            if (currentPlayer.equals("X"))
            {
                currentPlayer = "O";
            }
            else
            {
                currentPlayer = "X";
            }
        }
    }

    private void clearBoard()
    {
        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                board[row][col] = " ";
                buttons[row][col].setText(" ");
            }
        }

        moveCount = 0;
        currentPlayer = "X";
    }

    private void playAgain()
    {
        int choice = JOptionPane.showConfirmDialog(
                null,
                "Play Again?",
                "Game Over",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION)
        {
            clearBoard();
        }
        else
        {
            System.exit(0);
        }
    }

    private boolean isWin(String player)
    {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private boolean isRowWin(String player)
    {
        for (int row = 0; row < ROW; row++)
        {
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private boolean isColWin(String player)
    {
        for (int col = 0; col < COL; col++)
        {
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private boolean isDiagonalWin(String player)
    {
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
        {
            return true;
        }

        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player))
        {
            return true;
        }

        return false;
    }

    private boolean isTie()
    {
        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                if (board[row][col].equals(" "))
                {
                    return false;
                }
            }
        }
        return true;
    }
}
