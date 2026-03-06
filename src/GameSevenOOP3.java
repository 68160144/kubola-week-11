public class GameSevenOOP3 {
    private GameSevenOOP2.Dice d1;
    private GameSevenOOP2.Dice d2;
    private int total;

    public GameSevenOOP3() {
        d1 = new GameSevenOOP2.Dice();
        d2 = new GameSevenOOP2.Dice();
    }

    public void play() {
        d1.roll();
        d2.roll();

        System.out.println(d1.getScore() + " " + d2.getScore());

        total = d1.getScore() + d2.getScore();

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
            GameSevenOOP3 g;
            g = new GameSevenOOP3();
            g.play();


        }
    }
}


