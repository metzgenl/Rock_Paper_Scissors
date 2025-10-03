public class RandomStrategy implements Strategy {
    java.util.Random rnd = new java.util.Random();

    @Override
    public String getMove(String playerMove) {
        ;
        java.util.Random rnd = new java.util.Random();
        String computerMove = "";
        int choice = rnd.nextInt(3);

        switch (choice) {
            case 0:
                computerMove = "P";
                break;
            case 1:
                computerMove = "S";
                break;
            case 2:
                computerMove = "R";
                break;
            default:
                computerMove = "X";
                break;
        }
        return computerMove;
    }
}