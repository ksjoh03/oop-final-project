package gym.model;

public class PremiumMembership extends Membership {
    private static final long serialVersionUID = 1L;

    public PremiumMembership() {
        super(70, 6);
    }

    @Override
    public String getType() {
        return "Premium";
    }

    @Override
    public boolean canBookPremium() {
        return true;
    }
}
