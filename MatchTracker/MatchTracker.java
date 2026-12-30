package MatchTracker;

import java.util.Scanner;

public class MatchTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Player player = new Player("Eduardo");
        int choice = 0;

        while (choice != 4) {
            System.out.println("1. Add match");
            System.out.println("2. Show history");
            System.out.println("3. Show stats");
            System.out.println("4. Quit");
            choice = readNumber(input, "Choice: ");


            if(choice == 1){
                addMatchFromInput(input, player);
            }
            else if (choice == 2) {
                player.printHistory();
            }
            else if(choice  == 3){
                player.printStats();
            }
            else if(choice == 4){
                System.out.println("Goodbye!");
            }
            else{
                System.out.println("Wrong choice, try again.");
            }
        }
        input.close();
    }

    public static void addMatchFromInput(Scanner input, Player player){
        System.out.print("Character: ");
        String name = input.nextLine();

        int kills = readNumber(input, "Kills: ");

        int deaths = readNumber(input, "Deaths: ");

        int assists = readNumber(input, "Assists: ");

        boolean isWin =readYesNo(input, "Win or Lost(w/l): ", "w", "l");

        boolean isRanked = readYesNo(input, "Ranked? y/n: ", "y", "n");

        if(isRanked){
            int points =readNumber(input, "Points: ");
            RankedMatch  match = new RankedMatch(name, kills, deaths, assists, isWin, points);
            player.addMatch(match);
        }
        else{
            Match  match = new Match(name, kills, deaths, assists, isWin);
            player.addMatch(match);
        }    
    }

    public static int readNumber(Scanner input, String question){
        while(true){

            System.out.print(question);
            while(!input.hasNextInt()){   
                System.out.println("Type a whole number");
                input.nextLine();

                System.out.print(question);
                
            }
            int number = input.nextInt();
            input.nextLine();
            if(number >= 0){
                return number;
            }
            System.out.println("Negative numbers are not allowed");
        }

    }

    public static boolean readYesNo(Scanner input, String question, String yes, String no){
        System.out.print(question);
        String answer = input.nextLine();
        while(!answer.equalsIgnoreCase(yes) && !answer.equalsIgnoreCase(no)){
            System.out.println("Type "+ yes + " or " + no);
            answer = input.nextLine();
        }
        return answer.equalsIgnoreCase(yes);
    }
}
