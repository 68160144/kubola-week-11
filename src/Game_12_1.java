public class Game_12_1 {
    public static void main(String[] args) {

        Dice3_1 d1 = new Dice3_1();
        Dice3_1 d2 = new Dice3_1();
        Dice3_1 d3 = new Dice3_1();

        d1.score = (int)(Math.random() * 6) + 1;
        d2.score = (int)(Math.random() * 6) + 1;
        d3.score = (int)(Math.random() * 6) + 1;

        System.out.println(d1.score + " " + d2.score + " " + d3.score);

        if ((d1.score == d2.score && d2.score == d3.score) || (d1.score % 2 == 1 && d2.score % 2 == 1 && d3.score % 2 == 1) || (d1.score % 2 == 0 && d2.score % 2 == 0 && d3.score % 2 == 0)){
            System.out.println("You win.");
        }else
            System.out.println("You lose.");
    }

    public static class Dice3_1 {
        int score;
    }
}

