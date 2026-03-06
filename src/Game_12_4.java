public class Game_12_4 {
    private Dice3_4 d1;
    private Dice3_4 d2;
    private Dice3_4 d3;

    public Game_12_4(){
        d1 = new Dice3_4();
        d2 = new Dice3_4();
        d3 = new Dice3_4();
    }
    public void play(){
        rollDices();
        
        showDiceScore();
        
        showGameResult();
    }
    private void rollDices(){
        d1.roll();
        d2.roll();
        d3.roll();
    }
    private void showDiceScore() {
        System.out.println(d1.getScore() + " " + d2.getScore() + " " + d3.getScore());
    }
    private void showGameResult(){
        if ((d1.getScore() == d2.getScore() && d2.getScore() == d3.getScore()) || (d1.getScore() % 2 == 1 && d2.getScore() % 2 == 1 && d3.getScore() % 2 == 1) || (d1.getScore() % 2 == 0 && d2.getScore() % 2 == 0 && d3.getScore() % 2 == 0)){
            System.out.println("You win.");
        }else
            System.out.println("You lose.");
    }

    public static class Dice3_4 {
        private int score;

        public void roll(){
            score = (int)(Math.random() * 6) + 1;
        }

        public int getScore() {
            return score;
        }
    }

    public static class TestGame_12_4{
        public static void main(String[] args) {
            Game_12_3 g;
            g = new Game_12_3();
            g.play();
        }
    }
}
