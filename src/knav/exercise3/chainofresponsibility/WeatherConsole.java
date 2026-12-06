package knav.exercise3.chainofresponsibility;

public final class WeatherConsole extends Console {
    private static final int MAX_WIND_KMH = 40;

    public WeatherConsole() {
        super("Weather");
    }

    @Override
    protected boolean isGo(LaunchConditions conditions) {
        return conditions.windKmh() <= MAX_WIND_KMH;
    }
}
