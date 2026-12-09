package gym.model;

public class PlusMembership extends Membership {
    private static final long serialVersionUID = 1L;

    public PlusMembership() {
        super(50, 8);
    }

    @Override
    public String getType() {
        return "Plus";
    }
}
