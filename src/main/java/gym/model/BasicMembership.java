package gym.model;

public class BasicMembership extends Membership {
    private static final long serialVersionUID = 1L;

    public BasicMembership() {
        super(30, 4);
    }

    @Override
    public String getType() {
        return "Basic";
    }
}
