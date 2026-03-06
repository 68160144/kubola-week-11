public class GameSevenOOP4 {
    private Dice d1;
    private Dice d2;
    private int total;

    public GameSevenOOP4() {
        d1 = new Dice();
        d2 = new Dice();
    }

    public void play() {
        rollDices();

        showDiceScore();

        addDiceScore();


        showGameResult();
    }
    private void rollDices() {
        d1.roll();
        d2.roll();
    }
    private void showDiceScore() {
        System.out.println(d1.getScore() + " " + d2.getScore());
    }
    private void addDiceScore() {
        total = d1.getScore() + d2.getScore();
    }
    private void showGameResult() {
        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }

    public static class Dice {
        private int score;

        public void roll() {
            score = (int)(Math.random() * 6) + 1;
        }

        public int getScore() {
            return score;
        }
    }

    public static class TestGameSeven {
        public static void main(String[] args) {
            GameSevenOOP4 g;
            g = new GameSevenOOP4();
            g.play();


        }
    }
}
