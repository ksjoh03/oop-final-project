package gym.model;

public class PremiumMembership extends Membership {
    private static final long serialVersionUID = 1L;

    public PremiumMembership() {
        super(80, 20);
    }

    @Override
    public String getType() {
        return "Premium";
    }
}
