import java.util.Scanner;

public class CricketScoreCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Team Name: ");
        String team = sc.nextLine();

        System.out.print("Total Runs: ");
        int runs = sc.nextInt();

        System.out.print("Wickets: ");
        int wickets = sc.nextInt();

        System.out.print("Overs: ");
        float overs = sc.nextFloat();
        sc.nextLine();

        System.out.print("Batsman 1 Name: ");
        String bat1 = sc.nextLine();
        System.out.print("Runs: ");
        int bat1Runs = sc.nextInt();
        sc.nextLine();

        System.out.print("Batsman 2 Name: ");
        String bat2 = sc.nextLine();
        System.out.print("Runs: ");
        int bat2Runs = sc.nextInt();
        sc.nextLine();

        System.out.print("Last Wicket Fell At: ");
        String lastWicket = sc.nextLine();

        System.out.print("Bowler Name: ");
        String bowler = sc.nextLine();

        System.out.print("Overs Bowled: ");
        int bowlerOvers = sc.nextInt();

        System.out.print("Wickets Taken: ");
        int bowlerWickets = sc.nextInt();

        System.out.println("\n----- CRICKET SCORE CARD -----");
        System.out.println("Team: " + team);
        System.out.println("Score: " + runs + "/" + wickets);
        System.out.println("Overs: " + overs);

        System.out.println("\nBatsmen:");
        System.out.println(bat1 + " - " + bat1Runs);
        System.out.println(bat2 + " - " + bat2Runs);

        System.out.println("\nLast Wicket Fell: " + lastWicket);

        System.out.println("\nBowler:");
        System.out.println(bowler + " - " + bowlerOvers +
                           " Overs, " + bowlerWickets + " Wickets");
    }
}