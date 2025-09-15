import java.util.Scanner;

public class WeeklyTemps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        double[] temps = new double[7];

        // Prompt user for daily temperatures
        for (int i = 0; i < days.length; i++) {
            System.out.print(days[i] + " temperature: ");
            temps[i] = input.nextDouble();
        }

        // Clear the newline left by nextDouble()
        input.nextLine();

        // Ask user for command
        System.out.print("Enter command: ");
        String command = input.nextLine();

        if (command.equalsIgnoreCase("week")) {
            double total = 0;
            System.out.println("\nTemperatures for the week:");
            for (int i = 0; i < temps.length; i++) {
                System.out.println(days[i] + ": " + temps[i] + "°F");
                total += temps[i];
            }
            double average = total / temps.length;
            System.out.printf("Weekly average temperature: %.1f°F\n", average);
        } else {
            System.out.println("Unknown command.");
        }
    }
}

