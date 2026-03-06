public class Game_12_2 {
    public static void main(String[] args) {

        Dice3_2 d1 = new Dice3_2();
        Dice3_2 d2 = new Dice3_2();
        Dice3_2 d3 = new Dice3_2();

        d1.roll();
        d2.roll();
        d3.roll();

        System.out.println(d1.getScore() + " " + d2.getScore() + " " + d3.getScore());

        if ((d1.getScore() == d2.getScore() && d2.getScore() == d3.getScore()) || (d1.getScore() % 2 == 1 && d2.getScore() % 2 == 1 && d3.getScore() % 2 == 1) || (d1.getScore() % 2 == 0 && d2.getScore() % 2 == 0 && d3.getScore() % 2 == 0)){
            System.out.println("You win.");
        }else
            System.out.println("You lose.");
    }

    public static class Dice3_2 {
        private int score;

        public void roll(){
            score = (int)(Math.random() * 6) + 1;
        }

        public int getScore() {
            return score;
        }
    }
}
