public class GymMember {
    private static int nextId = 1;

    private final int id;
    private String name;
    private int age;
    private double membershipPrice;
    private boolean active;

    public GymMember(String name, int age, double membershipPrice) {
        setName(name);
        setAge(age);
        setMembershipPrice(membershipPrice);

        this.id = nextId++;
        this.active = true;
    }

    public GymMember(String name, int age) {
        this(name, age, 15000.0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMembershipPrice() {
        return membershipPrice;
    }

    public boolean isActive() {
        return active;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }
        this.name = name;
    }

    public void setMembershipPrice(double membershipPrice) {
        if (!Double.isFinite(membershipPrice) || membershipPrice < 0) {
            throw new IllegalArgumentException("Invalid price");
        }
        this.membershipPrice = membershipPrice;
    }

    public void activateMembership() {
        this.active = true;
    }

    public void deactivateMembership() {
        this.active = false;
    }

    public void applyDiscount(double percent) {
        if (!Double.isFinite(percent) || percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid discount");
        }

        this.membershipPrice *= (1 - percent / 100);
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Price: " + membershipPrice +
                ", Active: " + active;
    }
}