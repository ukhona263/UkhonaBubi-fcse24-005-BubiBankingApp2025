import model.BankSystem;

public class ForceSeed {
    public static void main(String[] args) {
        new BankSystem();  // Triggers seedData()
        System.out.println("FORCED SEED: 10 customers + P5000 for ukhona");
    }
}
