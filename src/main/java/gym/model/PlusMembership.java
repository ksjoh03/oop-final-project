package gym.model;

public class PlusMembership extends Membership {
    private static final long serialVersionUID = 1L;

    public PlusMembership() {
        super(45, 4);
    }

    @Override
    public String getType() {
        return "Plus";
    }

    @Override
    public boolean canBookPremium() {
        return false;
    }
}
