import java.util.Scanner;

public class VotingEligibilityChecker {

    static int readInt(Scanner sc, String prompt,
                       int min, int max) {
        while (true) {
            System.out.print(prompt);

            if (sc.hasNextInt()) {
                int v = sc.nextInt();
                sc.nextLine();

                if (v >= min && v <= max)
                    return v;
            } else {
                sc.nextLine();
            }

            System.out.println("Invalid input. Enter a number from "
                    + min + " to " + max + ".");
        }
    }

    static boolean readYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().toUpperCase();

            if (s.equals("Y") || s.equals("YES"))
                return true;

            if (s.equals("N") || s.equals("NO"))
                return false;

            System.out.println("Invalid input. Enter Y or N.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = readInt(sc, "Enter number of citizens: ", 1, 100);

        Citizen[] list = new Citizen[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nCitizen " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine().trim();

            int age = readInt(sc, "Age: ", 0, 120);

            boolean isCitizen =
                    readYesNo(sc, "Citizen (Y/N): ");

            list[i] = new Citizen(name, age, isCitizen);
        }

        int eligible = 0, ineligible = 0;
        int underAge = 0, nonCitizen = 0;

        System.out.println("\n--------- VOTING ELIGIBILITY REPORT ---------");

        System.out.printf("%-4s%-15s%-6s%-9s%-12s%s%n",
                "No.", "Name", "Age", "Citizen",
                "Status", "Reason");

        for (int i = 0; i < n; i++) {
            Citizen c = list[i];

            String status = c.isEligible()
                    ? "Eligible" : "Ineligible";

            System.out.printf("%-4d%-15s%-6d%-9s%-12s%s%n",
                    i + 1, c.getName(), c.getAge(),
                    c.isCitizen() ? "Yes" : "No",
                    status, c.getReason());

            if (c.isEligible())
                eligible++;
            else
                ineligible++;

            if (c.getAge() < 18)
                underAge++;

            if (!c.isCitizen())
                nonCitizen++;
        }

        System.out.println("\n------------------ SUMMARY ------------------");
        System.out.println("Total citizens                   : " + n);
        System.out.println("Eligible voters                  : " + eligible);
        System.out.println("Ineligible voters                : " + ineligible);
        System.out.println("Ineligible because under 18      : " + underAge);
        System.out.println("Ineligible because not a citizen : " + nonCitizen);

        System.out.println("(A person can be counted under both reasons.)");

        sc.close();
    }
}