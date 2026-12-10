package gym.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String memberId;
    private final String name;
    private final Membership membership;
    private final List<Integer> bookedClassIds = new ArrayList<>();

    public User(String name, String memberId, String tier) {
        this.name = name;
        this.memberId = memberId;
        if ("Basic".equals(tier)) {
            membership = new BasicMembership();
        } else if ("Plus".equals(tier)) {
            membership = new PlusMembership();
        } else if ("Premium".equals(tier)) {
            membership = new PremiumMembership();
        } else {
            throw new IllegalArgumentException("Unknown tier: " + tier);
        }
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getBookings() {
        return new ArrayList<>(bookedClassIds);
    }

    public String getMembershipType() {
        return membership.getType();
    }

    public int getMonthlyFee() {
        return membership.getMonthlyFee();
    }

    public boolean canBook(GymClass gymClass) {
        // Basic and Plus members can only book Standard classes
        if (gymClass.getLevel().equals("Premium") && !membership.canBookPremium()) {
            return false;
        }
        return !bookedClassIds.contains(gymClass.getClassId())
                && bookedClassIds.size() < membership.getMaxBookings();
    }

    public void addBooking(int classId) {
        bookedClassIds.add(classId);
    }

    public void removeBooking(int classId) {
        bookedClassIds.remove(Integer.valueOf(classId));
    }
}
