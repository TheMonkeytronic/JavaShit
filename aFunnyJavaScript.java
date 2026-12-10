import java.util.Scanner;
import java.util.Random;
public class Main {
public static void main(String [] args){
    int math1 = 0;
    float math2 = 0;
    boolean KillVerifier = false;
    // Set to true when the mathematician shall be shot
    Scanner sc = new Scanner(System.in);
    Random random = new Random();
    System.out.println("Hey! I'm the crazy russian mathematician from the soviet union. I can calculate fees for you!");
    System.out.println("Please enter the amount of money you want to add a fee on");
    math1 = sc.nextInt();
    System.out.println("Please enter the fee you would like to add: ");
    math2 = sc.nextInt();
    math2 = math2 / 100;
    int russianRoulette = random.nextInt(6);
    if (russianRoulette <=1){
        KillVerifier=true;
    }
    else if(math2 >=0.2){
        KillVerifier=true;
    }
    else{
        System.out.println("I've been mathing a bit, your total with fees is " + (math1 * (1+math2)) + " bucks. Have a nice day!");
    }

    if(KillVerifier == true){
        System.out.println("Hey Comrade! Bad news for you: You're fees are too high or the officer in the back gambled a 6 on his dice. Anyway, I'll have to kill you.");
        System.out.println("Game over. You have been shot!");
    }
    sc.close();
}
}
