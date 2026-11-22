package b_java_basics.methods_and_call_stack.week2day1;

public class smartThermostatControl {
    public static String getOperatingMode(double currentTemp, double targetTemp) {
        if (currentTemp < targetTemp - 5) {
            return "Heating";
        } else if (currentTemp < targetTemp + 5) {
            return "Cooling";
        } else {
            return "Standby";
        }

    }

    public static void main(String[] args) {
        // Test case 1: Needs heating
        System.out.println("Current: 60, Target: 70 -> " + getOperatingMode(60.0, 70.0));

        // Test case 2: Needs cooling
        System.out.println("Current: 80, Target: 70 -> " + getOperatingMode(80.0, 70.0));

        // Test case 3: Within range (Standby)
        System.out.println("Current: 72, Target: 70 -> " + getOperatingMode(72.0, 70.0));
    }
}