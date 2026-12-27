public class Main {
    public static void main(String[] args) {
        Gym gym = new Gym(3);

        GymMember bob = new GymMember("Bob", 20, 20000);
        GymMember john = new GymMember("John", 25);
        GymMember alex = new GymMember("Alex", 22, 18000);

        System.out.println("Adding Bob: " + gym.addMember(bob));
        System.out.println("Adding John: " + gym.addMember(john));
        System.out.println("Adding Alex: " + gym.addMember(alex));

        System.out.println(bob);
        System.out.println(john);
        System.out.println(alex);
        System.out.println("\n--- Getters ---");

        System.out.println("ID: " + bob.getId());
        System.out.println("Name: " + bob.getName());
        System.out.println("Age: " + bob.getAge());
        System.out.println("Price: " + bob.getMembershipPrice());
        System.out.println("Active: " + bob.isActive());

        System.out.println("\n--- Setters ---");

        bob.setName("Robert");
        bob.setAge(21);
        bob.setMembershipPrice(25000);

        System.out.println(bob);
        System.out.println("\n--- Membership Management ---");

        bob.deactivateMembership();
        System.out.println("After deactivation: " + bob.isActive());

        bob.activateMembership();
        System.out.println("After activation: " + bob.isActive());

        bob.applyDiscount(20);
        System.out.println("After discount: " + bob.getMembershipPrice());
        System.out.println("\n--- Gym Management ---");

        System.out.println("Found member: " + gym.findById(1));
        System.out.println("Average price: " + gym.averageMembershipPrice());
        System.out.println("Active members: " + gym.countActiveMembers());

        GymMember mike = new GymMember("Mike", 30);

        System.out.println("Adding to full gym: " + gym.addMember(mike));

        System.out.println("Removing John: " + gym.removeById(2));
        System.out.println("Searching removed member: " + gym.findById(2));

        System.out.println("Adding Mike: " + gym.addMember(mike));
        System.out.println("\n--- Validation ---");

        try {
            GymMember invalid = new GymMember("Test", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("Program completed successfully.");
    }
}