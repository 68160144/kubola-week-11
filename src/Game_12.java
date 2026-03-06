public class Game_12 {
    public static void main(String[] args) {
        int dice1,dice2,dice3;

        dice1 = (int)(Math.random() * 6) + 1;
        dice2 = (int)(Math.random() * 6) + 1;
        dice3 = (int)(Math.random() * 6) + 1;

        System.out.println(dice1 + " " + dice2 + " " + dice3);

        if ((dice1 == dice2 && dice2 == dice3) || (dice1 % 2 == 1 && dice2 % 2 == 1 && dice3 % 2 == 1) || (dice1 % 2 == 0 && dice2 % 2 == 0 && dice3 % 2 == 0)){
            System.out.println("You win.");
        }else
            System.out.println("You lose.");
    }
}

