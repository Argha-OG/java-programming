import java.util.Scanner;

public class CalorieCounter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("********************************");
        System.out.println("   MY CALORIE COUNTER SYSTEM");
        System.out.println("********************************");
 
 
        System.out.print("\nName: ");
        String name = input.nextLine();
        System.out.println("\nHi " + name + ", Welcome to our My Calorie Counter System");

        System.out.println("\nCalorie Needs Per Day");
        System.out.println("***********************");
        
        System.out.print("Are you a sedentary (little or no exercise) person or a lightly active (light exercise/sports 1-3 days/week) person (S/L): ");
        char lifestyle = input.next().toUpperCase().charAt(0);

        System.out.print("\nWeight (kg): ");
        double weight = input.nextDouble();
        System.out.print("Height (cm): ");
        double height = input.nextDouble();
        System.out.print("Age: ");
        int age = input.nextInt();

        double bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
        System.out.println("\nYour BMR is " + bmr);

        double calorieNeeds = 0;
        if (lifestyle == 'S') {
            calorieNeeds = bmr * 1.2;
        } else if (lifestyle == 'L') {
            calorieNeeds = bmr * 1.375;
        }

        System.out.printf("%s, your calorie needs per day is %.0f calories\n", name, calorieNeeds);
        System.out.print("\nHow many meals you took today? ");
        int totalMeals = input.nextInt();

        double totalCaloriesTaken = 0;

        for (int i = 1; i <= totalMeals; i++) {
            System.out.println("\nMeal #" + i);
            System.out.print("Calories Intake: ");
            double currentIntake = input.nextDouble();

            totalCaloriesTaken += currentIntake;
            System.out.println("Total Calories taken " + (int)totalCaloriesTaken);

            if (totalCaloriesTaken <= calorieNeeds) {
                double left = calorieNeeds - totalCaloriesTaken;
                System.out.println("You have " + (int)left + " calories intake left");
            } else {
                double exceeded = totalCaloriesTaken - calorieNeeds;
                System.out.println("You have exceeded " + (int)exceeded + " from the calorie needs");
            }
            System.out.println();
        }

        input.close();
    }
}