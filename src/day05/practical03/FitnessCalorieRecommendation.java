package day05.practical03;

import java.util.Scanner;

public class FitnessCalorieRecommendation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter Height in metres: ");
        double height = sc.nextDouble();

        
        if (weight <= 0 || height <= 0) {
            System.out.println("Invalid input: weight and height must be positive values.");
            sc.close();
            return;
        }

        
        double bmi = calculateBMI(weight, height);
        String category = getBMICategory(bmi);
        String recommendation = getRecommendation(category);

       
        System.out.println();
        System.out.println("FITNESS REPORT");
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Category: " + category);
        System.out.println("Recommendation: " + recommendation);

        sc.close();
    }

   
    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    
    public static String getRecommendation(String category) {
        switch (category) {
            case "Underweight":
                return "Increase calorie intake with a balanced, nutrient-rich diet.";
            case "Normal":
                return "Maintain regular exercise and balanced diet.";
            case "Overweight":
                return "Increase physical activity and monitor calorie intake.";
            default:
                return "Consult a fitness expert for a structured weight management plan.";
        }
    }
}