public class JedliksToyCar {
    private int drivenMeters = 0;
    private int batteryPercentage = 100;
    
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        return String.format("Driven %s meters", drivenMeters);
    }

    public String batteryDisplay() {
        if (batteryPercentage > 0)
            return String.format("Battery at %s%%", batteryPercentage);
        return "Battery empty";
    }

    public void drive() {
        if (batteryPercentage > 0) {
            drivenMeters += 20;
            batteryPercentage -= 1;
        }
    }
}
