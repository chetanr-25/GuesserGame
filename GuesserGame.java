import java.util.*;

public class GuesserGame
{
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args){

        Umpire u = new Umpire();
        u.CollectingNumFromGuesser();
        u.CollectingNumFromPlayer();
        u.Comparing();
    }
}

class Guesser
{
    int guessingNumber(){
        System.out.println("Guesser, Please guess a number :");
        return GuesserGame.scan.nextInt();
    }
}

class Player
{
    int predictingNumber(){
        System.out.println("Please guess a number :");
        return GuesserGame.scan.nextInt();
    }
}

class Umpire
{
    int num_from_guesser;
    int num_from_player1;
    int num_from_player2;
    int num_from_player3;

    void CollectingNumFromGuesser(){
        Guesser g = new Guesser();
        num_from_guesser = g.guessingNumber();
    }

    void CollectingNumFromPlayer(){
        Player p1 = new Player();
        Player p2 = new Player();
        Player p3 = new Player();

        num_from_player1 = p1.predictingNumber();
        num_from_player2 = p2.predictingNumber();
        num_from_player3 = p3.predictingNumber();
    }

    void Comparing(){

        if(num_from_guesser == num_from_player1)
            System.out.println("Yay!! Player 1 has won the game!");

        else if(num_from_guesser == num_from_player2)
            System.out.println("Yay!! Player 2 has won the game!");

        else if(num_from_guesser == num_from_player3)
            System.out.println("Yay!! Player 3 has won the game!");

        else
            System.out.println("Better Luck Next Time!");
    }
}