import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;


public class TrainConsistManagementApp {

    // Main method - Entry point of Java program
    public static void main(String[] args) {
// UC3 - Track Unique Bogie IDs
        System.out.println("\n====================================");
        System.out.println("UC3 - Track Unique Bogie IDs");
        System.out.println("====================================\n");

// Create Set to store unique bogie IDs
        Set<String> bogies = new HashSet<>();

// Adding bogie IDs (including duplicates)
        bogies.add("BG101");
        bogies.add("BG102");
        bogies.add("BG103");
        bogies.add("BG104");

// Duplicate entries (will be ignored)
        bogies.add("BG102");
        bogies.add("BG101");

// Display final set
        System.out.println("Bogie IDs After Insertion:");
        System.out.println(bogies);

// Note about duplicates
        System.out.println("\nNote:");
        System.out.println("Duplicates are automatically ignored by HashSet.");

        System.out.println("\nUC3 uniqueness validation completed...");
    }
}