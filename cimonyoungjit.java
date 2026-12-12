import java.util.Scanner;
import java.util.Random;

public class cimonyoungjit
{
    public static void main(String[] args)
    {
        tomodachi pet = new tomodachi();
        pet.setName("Cimon");

        //User options

        System.out.println("Welcome to Cimon's young days");
        while (pet.isAlive() == true){
            Random rng = new Random();
            Scanner scanner = new Scanner(System.in);
            System.out.println("What would you like to do?");
            System.out.println("[1] see Cimon's status");
            System.out.println("[2] feed Cimon");
            System.out.println("[3] play with Cimon");
            System.out.println("[4] put Cimon to sleep");
            System.out.println("[5] neglect Cimon");
            System.out.println("[6] Get Cimon a job");
            System.out.println("[7] Make Cimon fight");
            System.out.println("[8] Make Cimon go to school");
            System.out.println("[9] Make Cimon shower");
            System.out.println("[10] Make Cimon hit a 360 no scope");
            System.out.println("[11] exit");
            int option = scanner.nextInt();



            //Options running

            if (option == 1) {
                System.out.println(pet);
            }
            else if (option == 2){
                System.out.println("You feed Cimon");
                pet.feed();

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
                
                pet.play();
            }
            else if (option == 4){
                System.out.println("You put Cimon to sleep");
                pet.sleep();
            }

            else if (option == 5){
                System.out.println("You neglected Cimon. How cruel!");
                pet.ignore();
            }

            else if (option == 6){
                if (pet.isHasJob() == true){
                    System.out.println("Sorry Cimon already got a job try again when he doesn't");
                }

                else{
                    System.out.println("You made Cimon got get a job! How cruel!");
                    int jobselection = (int)(Math.random()*(10-1+1)+1);
                    if (jobselection == 1){
                        System.out.println("Cimon is now a janitor at Burger King");
                        pet.getajob();
                    }
                    else if (jobselection == 2){
                        System.out.println("Cimon is now a soccer manager at a local soccer team");
                        pet.getajob();
                    }
                    else if (jobselection == 3){
                        System.out.println("Cimon is now a security guard at a jewlery store");
                        pet.getajob();
                    }
                    else if (jobselection == 4){
                        System.out.println("Cimon is now a professional basketball player");
                        pet.getajob();
                    }
                    else if (jobselection == 5){
                        System.out.println("Cimon is now a babysitter for his neighbor's kids");
                        pet.getajob();
                    }
                    else if (jobselection == 6){
                        System.out.println("Cimon is now a butler for the princess of England");
                        pet.getajob();
                    }
                    else{
                        System.out.println("Cimon couldn't find a job since the job market is really competitive. Try again later.");
                        pet.loseajob();
                    }
                }
            }
                else if (option == 7){
                    System.out.println("You and Cimon went out to look for some trouble.");
                    int fightselection = (int)(Math.random()*(5-1+1)+1);
                    int JobOnTheLine = (int)(Math.random()*(4-1+1)+1);
                    if (fightselection == 1){
                        System.out.println("Cimon decided to jump a granny in the alleyway. He obviously won.");
                        pet.winfight();
                    }
                    else if (fightselection == 2){
                        System.out.println("Cimon decided to jump a group of gang members in the alleyway. He somehow won being very bruised in the end.");
                        pet.winfight();
                    }
                    else if (fightselection == 3){
                        System.out.println("Cimon decided to jump Donny in the alleyway. Cimon obviously won.");
                        pet.winfight();
                    }
                    else if (fightselection == 4){
                        System.out.println("Cimon decided to jump Mike Tyson in the alleyway. He got folded.");
                        pet.losefight();
                        if (JobOnTheLine == 1){
                            System.out.println("Boss heard about this and fired you");
                            pet.loseajob();
                        }
                    }
                    else{
                        System.out.println("Cimon decided to jump Bruce Banner in the alleyway. Bruce turned into the Hulk and left Cimon into critical condition.");
                        pet.losefight();
                        if (JobOnTheLine == 1){
                            System.out.println("Boss heard about this and fired you");
                            pet.loseajob();
                        }
                        
                    }
                }
                
                else if (option == 8){
                    System.out.println("You made Cimon hit the books. He's getting smarter!");
                    pet.schooling();
                }
                else if (option == 9){
                    System.out.println("You made Cimon take a shower. He is sqeaky clean now. However, he hates shower and now potentially hates you.");
                    pet.bubblebath();
                }
                else if (option == 10){
                    System.out.println("You made Cimon hit a 360 no scope.");
                    int threesixty = (int)(Math.random()*(2-1+1)+1);
                    if (threesixty == 1){
                        System.out.println("Cimon landed the 360 no scope perfectly");
                        pet.trickshotlanded();
                    }
                    else{
                        System.out.println("Cimon missed the 360 no scope. How pathetic.");
                        pet.trickshotmissed();
                    }
                }
                else if (option == 11){
                    System.out.println("Are you sure you want to exit?");
                    System.out.println("[1] Si");
                    System.out.println("[2] No");
                    int exitplan = scanner.nextInt();
                    if (exitplan == 1){
                        System.out.println("Exiting");
                        break;
                    }
                    else if (exitplan == 2){
                        System.out.println("You decided to stay with Cimon");
                    }
                    else{
                        System.out.println("Invalid try a valid option");
                    }

                }
                else{
                    System.out.println("Invalid try a valid option");
                }


                // this part uses claude code to make there be a delay before the loop repeats
                 try { Thread.sleep(2000); } catch (Exception e) { }
        


            }
            if (pet.isAlive() == false){
                System.out.println(pet);
                System.out.println("You are a horrendous parent figure to Cimon");
                System.out.println("You should be ashamed for letting Cimon die");
            }
        }
        

        







    }
