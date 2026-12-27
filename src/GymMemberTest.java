public class GymMemberTest {

    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println(testName + ": PASS");
        } else {
            System.out.println(testName + ": FAIL");
        }
    }

    public static void main(String[] args) {
        GymMember bob = new GymMember("Bob", 20, 20000);

        check("Test 1 - Correct age", bob.getAge() == 20);
        check("Test 2 - Active membership", bob.isActive());
        bob.applyDiscount(20);
        check("Test 3 - Discount", bob.getMembershipPrice() == 16000);

        bob.deactivateMembership();
        check("Test 4 - Deactivation", !bob.isActive());

        Gym gym = new Gym(1);

        check("Test 5 - Empty gym", gym.countActiveMembers() == 0);

        check("Test 6 - Adding member", gym.addMember(bob));

        GymMember alex = new GymMember("Alex", 22);
        check("Test 7 - Full gym", !gym.addMember(alex));
        try {
            new GymMember("Test", -5);
            check("Test 8 - Invalid age", false);
        } catch (IllegalArgumentException e) {
            check("Test 8 - Invalid age", true);
        }
    }

}

