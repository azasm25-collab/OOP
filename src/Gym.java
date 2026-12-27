public class Gym {
    private GymMember[] members;
    private int size;

    public Gym(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        this.members = new GymMember[capacity];
        this.size = 0;
    }

    public boolean addMember(GymMember member) {
        if (member == null || size >= members.length) {
            return false;
        }

        members[size] = member;
        size++;
        return true;
    }

    public GymMember findById(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    members[j] = members[j + 1];
                }

                members[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public double averageMembershipPrice() {
        if (size == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < size; i++) {
            total += members[i].getMembershipPrice();
        }

        return total / size;
    }

    public int countActiveMembers() {
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (members[i].isActive()) {
                count++;
            }
        }

        return count;
    }
}
