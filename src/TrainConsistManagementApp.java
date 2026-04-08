import java.util.LinkedList;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.Set;


public class TrainConsistManagementApp {

    // Main method - Entry point of Java program
    public static void main(String[] args) {
// UC5 - Preserve Insertion Order of Bogies
        System.out.println("\n====================================");
        System.out.println("UC5 - Preserve Insertion Order of Bogies");
        System.out.println("====================================\n");

// Create LinkedHashSet
        Set<String> formation = new LinkedHashSet<>();

// Add bogies
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");

// محاولة duplicate (will be ignored)
        formation.add("Sleeper");

// Display final formation
        System.out.println("Final Train Formation:");
        System.out.println(formation);

// Note
        System.out.println("\nNote:");
        System.out.println("LinkedHashSet preserves insertion order and removes duplicates automatically.");

        System.out.println("\nUC5 formation setup completed...");
    }
}