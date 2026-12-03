import java.util.Scanner;
import java.util.Random;

public class cimonyoungjit
{
    public static void main(String[] args)
    {
        Random rng = new Random();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Cimon's young days");
        System.out.println("What would you like to do?");
        System.out.println("[1] see Cimon's status");
        System.out.println("[2] feed Cimon");
        System.out.println("[3] play with Cimon");
        System.out.println("[4] put Cimon to sleep");
        System.out.println("[5] neglect Cimon");
        System.out.println("[6] exit");
        int option = scanner.nextInt();
        tomodachi pet = new tomodachi("Cimon");

        if (option == 1) {
            System.out.println(pet);
        }
        else if (option == 2){
            System.out.println("You feed Cimon");

        }

        else if (option ==3){
            int playpick = (int)(Math.random()*(3-1+1)+1);
            if (playpick == 1){
                System.out.println("You went on the slides with Cimon");
            }
            else if (playpick == 2){
                System.out.println("You went on the swings with Cimon");
            }
            else{
                System.out.println("You went on the playground with Cimon:");
                System.out.println("People were giving you weird looks because you're a grown adult playing in a playground with a child");
            }
        }
        else if (option == 4){
            System.out.println("You put Cimon to sleep");
        }




        System.out.println(pet);


    }
}