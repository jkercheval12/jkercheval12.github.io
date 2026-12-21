import java.util.Scanner;
import java.util.ArrayList;

class FINAL_PROJECT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("\nInput the # of outcomes in your course");
        System.out.println("e.g. skills, communication, etc");

        int scannerNumOutcomes = input.nextInt();
        input.nextLine(); //necessary because of the \n so the input needs to be on the next line

        ArrayList<String> outcomesList = new ArrayList<String>();

        int x;
        for (x = 0; x < scannerNumOutcomes; x++) {
            System.out.println("What is the name of outcome number " + (x + 1) + "?");
            String scannerName = input.nextLine();
            outcomesList.add(scannerName); //adds the name to the arraylist from the scanner
        }
        System.out.println("You have " + x + " outcomes " + outcomesList);

        int i;
        ArrayList<Integer> outcomePercentageList = new ArrayList<Integer>();
        for (i = 0; i < scannerNumOutcomes; i++) {
            System.out.println("What is the percentage for " + outcomesList.get(i) + "?");
            int scannerPercentage = input.nextInt();
            outcomePercentageList.add(scannerPercentage); //adds the percentage to the array list from the scanner
        }
        System.out.println("These are the percentages for each outcome to ensure validity");
        System.out.println(outcomesList);
        System.out.println(outcomePercentageList);

        int a;
        ArrayList<ArrayList<Integer>> allGradesList = new ArrayList<ArrayList<Integer>>();
        ArrayList<Double> outcomeAverageList = new ArrayList<Double>();
        for (a = 0; a < scannerNumOutcomes; a++) {
            ArrayList<Integer> gradesList = new ArrayList<Integer>(); //array list to add grade to each outcome
            System.out.println("Enter the grades for " + outcomesList.get(a) + " (type -1 when done)"); //in order to stop the scanner when you are done adding grades.
            System.out.println("Include the hypothetical values if you'd like to calculate a hypothetical grade. :D");
            int scannerGradeValue = input.nextInt();
            while (scannerGradeValue != -1) {
                gradesList.add(scannerGradeValue); //adds the grade to this outcome's list
                scannerGradeValue = input.nextInt(); //scanner to get the next grade
            }
            allGradesList.add(gradesList);

            int sum = 0;
            for (int g = 0; g < gradesList.size(); g++) {
                sum += gradesList.get(g); //adds up all the grades for this outcome
            }
            double average = 0;
            if (gradesList.size() > 0) {
                average = (double) sum / gradesList.size(); //divides the sum by the number of grades
            }
            outcomeAverageList.add(average);
        }
        for (a = 0; a < scannerNumOutcomes; a++) {
            System.out.printf("%s: %s average = %.2f%%%n", outcomesList.get(a), allGradesList.get(a), outcomeAverageList.get(a));
        }

        //final weighted average
        double weightedSum = 0;
        int totalPercentage = 0;
        for (a = 0; a < scannerNumOutcomes; a++) {
            weightedSum += outcomeAverageList.get(a) * outcomePercentageList.get(a); //average times its weight
            totalPercentage += outcomePercentageList.get(a); //adds up all the weights
        }

        double finalAverage = 0;
        if (totalPercentage > 0) {
            finalAverage = weightedSum / totalPercentage; //divide by total weight in case it doesn't add to 100
        }
        System.out.printf("Final average = %.2f%%%n", finalAverage);
    }
}
