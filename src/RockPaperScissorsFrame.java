import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class RockPaperScissorsFrame extends javax.swing.JFrame {
    JButton rockBtn;
    JButton paperBtn;
    JButton scissorsBtn;
    JButton quitBtn;

    JPanel mainPnl;
    JPanel buttonPnl; //top panel
    JPanel statsPnl; // middle panel
    JPanel resultPnl; // bottom panel

    JLabel playerWinLbl, computerWinLbl, tiesLbl;

    JTextField playerWinsText;
    JTextField computerWinsText;
    JTextField tiesText;

    JTextArea displayResults;
    JScrollPane scroller;

    //Stats
    int playerWins = 0;
    int computerWins = 0;
    int ties = 0;

    //Totals for Computer and Player
    int computerRock = 0;
    int computerPaper = 0;
    int computerScissors = 0;

    int playerRock = 0;
    int playerPaper = 0;
    int playerScissors = 0;

    String lastComputerMove = "";
    String lastPlayerMove = "";
    String compStrategy = "";

    Cheat cheat = new Cheat();
    RandomStrategy random = new RandomStrategy();

    // inner classes for stratgies
    class LeastUsedStrategy implements Strategy {
        @Override
        public String getMove(String playerMove) {
            int min = Math.min(playerRock, Math.min(playerPaper, playerScissors));
            // Win against least used move
            if (playerRock == min) {
                return "P";
            } else if (playerPaper == min) {
                return "S";
            } else
                return "R";
        }

    }

    LeastUsedStrategy leastUsed = new LeastUsedStrategy();

    class MostUsedStrategy implements Strategy {
        @Override
        public String getMove(String playerMove) {
            int max = Math.max(playerRock, Math.max(playerPaper, playerScissors));
            // Win against most used move
            if (playerRock == max) {
                return "P";
            } else if (playerPaper == max) {
                return "S";
            } else
                return "R";
        }

    }

    MostUsedStrategy mostUsed = new MostUsedStrategy();

    class LastUsedStrategy implements Strategy {
        private String lastMove = "";

        @Override
        public String getMove(String playerMove) {
            //Use players last move (random if first game)
            if (lastPlayerMove.equals("")) {
                return random.getMove(playerMove);
            } else
                return lastPlayerMove;
        }


    }

    LastUsedStrategy lastUsed = new LastUsedStrategy();


    public RockPaperScissorsFrame() {
        super("Rock Paper Scissors Game");

        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);

        createButtonPanel();
        mainPnl.add(buttonPnl, BorderLayout.NORTH);

        createStatsPanel();
        mainPnl.add(statsPnl, BorderLayout.CENTER);

        createResultsPanel();
        mainPnl.add(resultPnl, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setVisible(true);
    }

    private void createButtonPanel() {
        buttonPnl = new JPanel();
        buttonPnl.setLayout(new GridLayout(1, 4));
        rockBtn = new JButton(new ImageIcon("src/Rock.JPG"));
        paperBtn = new JButton(new ImageIcon("src/Paper.JPG"));
        scissorsBtn = new JButton(new ImageIcon("src/Scissors.JPG"));
        quitBtn = new JButton("Quit");
        quitBtn.setFont(new Font("SansSerif", Font.BOLD, 12));

        buttonPnl.add(rockBtn);
        buttonPnl.add(paperBtn);
        buttonPnl.add(scissorsBtn);
        buttonPnl.add(quitBtn);

        rockBtn.addActionListener(e -> {
            playerRock++;
            resolveMove("R");
            lastPlayerMove = "R";
        });
        paperBtn.addActionListener(e -> {
            playerPaper++;
            resolveMove("P");
            lastPlayerMove = "P";
        });
        scissorsBtn.addActionListener(e -> {
            playerScissors++;
            resolveMove("S");
            lastPlayerMove = "S";
        });
        quitBtn.addActionListener(e -> System.exit(0));
    }

    private void createStatsPanel() {
        statsPnl = new JPanel();
        statsPnl.setLayout(new GridLayout(3, 2));
        playerWinLbl = new JLabel("Player Wins: ");
        computerWinLbl = new JLabel("Computer Wins: ");
        tiesLbl = new JLabel("Ties: ");
        playerWinsText = new JTextField(3);
        playerWinsText.setText(0 + "");
        computerWinsText = new JTextField(3);
        computerWinsText.setText(0 + "");
        tiesText = new JTextField(3);
        tiesText.setText(0 + "");
        statsPnl.add(computerWinLbl);
        statsPnl.add(computerWinsText);
        statsPnl.add(playerWinLbl);
        statsPnl.add(playerWinsText);
        statsPnl.add(tiesLbl);
        statsPnl.add(tiesText);


    }

    private void createResultsPanel() {
        resultPnl = new JPanel();
        displayResults = new JTextArea(10, 30);
        displayResults.setEditable(false);
        scroller = new JScrollPane(displayResults);
        resultPnl.add(scroller);
    }

    private String playRound(String playerMove) {
        // Pick strategy
        java.util.Random rnd = new Random();
        int prob = rnd.nextInt(100) + 1;
        String computerMove = "";
        if (prob <= 10) { //Cheat
            compStrategy = "Cheat";
            computerMove = cheat.getMove(playerMove);
        } else if (prob <= 30) { //Least Used
            compStrategy = "Least Used";
            computerMove = leastUsed.getMove(playerMove);
        } else if (prob <= 50) { //Most Used
            compStrategy = "Most Used";
            computerMove = mostUsed.getMove(playerMove);
        } else if (prob <= 70) { //Last Used
            compStrategy = "Last Used";
            computerMove = lastUsed.getMove(playerMove);
        } else { //Random
            compStrategy = "Random";
            computerMove = random.getMove(playerMove);
        }
        switch (computerMove) {
            case "R":
                computerRock++;
                lastComputerMove = "R";
                break;
            case "P":
                computerPaper++;
                lastComputerMove = "P";
                break;
            case "S":
                computerScissors++;
                lastComputerMove = "S";
                break;
            default:
                lastComputerMove = "X";
                break;
        }
        return computerMove;
    }

    public void resolveMove(String playerMove) {

        String computerMove = playRound(playerMove);
        String resultsStr = "";

        displayResults.append("Player: " + playerMove + " Computer: " + computerMove + "\n");

        if (computerMove.equals("R"))
        {
            if (playerMove.equals("R"))
            {
                resultsStr = "Rock vs Rock. Its a Tie!";
                ties++;
                tiesText.setText(ties + "");
            }
            else if (playerMove.equals("P"))
            {
                resultsStr = "Paper covers Rock. Player Wins!";
                playerWins++;
                playerWinsText.setText(playerWins + "");
            }
            else
            {
                resultsStr = "Rock breaks Scissors. Computer Wins!";
                computerWins++;
                computerWinsText.setText(computerWins + "");

            }

        }
        else if (computerMove.equals("S"))
        {
            if (playerMove.equals("R"))
            {
                resultsStr = "Rock breaks Scissors. Player Wins!";
                playerWins++;
                playerWinsText.setText(playerWins + "");
            }
            else if (playerMove.equals("P"))
            {
                resultsStr = "Scissors cut Paper. Computer Wins!";
                computerWins++;
                computerWinsText.setText(computerWins + "");
            }
            else
            {
                resultsStr = "Scissors vs Scissors. Its a tie!";
                ties++;
                tiesText.setText(ties + "");

            }

        }
        else
        {
            if (playerMove.equals("R"))
            {
                resultsStr = "Paper covers Rock. Computer Wins!";
                computerWins++;
                computerWinsText.setText(computerWins + "");
            }
            else if (playerMove.equals("P"))
            {
                resultsStr = "Paper vs Paper. Its a tie!";
                ties++;
                tiesText.setText(ties + "");
            }
            else
            {
                resultsStr = "Rock breaks Scissors. Player Wins!";
                playerWins++;
                playerWinsText.setText(playerWins + "");

            }

        }
        displayResults.append(resultsStr + " Computer: " + compStrategy +  "\n");

    }
}

