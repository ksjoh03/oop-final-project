package gym.model;

import java.io.Serializable;

public abstract class Membership implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int monthlyFee;
    private final int maxBookings;

    protected Membership(int monthlyFee, int maxBookings) {
        this.monthlyFee = monthlyFee;
        this.maxBookings = maxBookings;
    }

    public int getMonthlyFee() {
        return monthlyFee;
    }

    public int getMaxBookings() {
        return maxBookings;
    }

    public abstract String getType();

    // only Premium members can book Premium classes
    public abstract boolean canBookPremium();
}
