package knav;

public final class Rejection {
    private Rejection() {
    }

    public static void show(Runnable invalidAction) {
        try {
            invalidAction.run();
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
            return;
        }
        throw new IllegalStateException("expected the action to be rejected, but it succeeded");
    }
}
