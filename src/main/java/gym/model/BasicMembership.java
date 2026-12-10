package gym.model;

public class BasicMembership extends Membership {
    private static final long serialVersionUID = 1L;

    public BasicMembership() {
        super(30, 2);
    }

    @Override
    public String getType() {
        return "Basic";
    }

    @Override
    public boolean canBookPremium() {
        return false;
    }
}
