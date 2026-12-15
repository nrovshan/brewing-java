public class Robot {
    public static void main(String[] args) {
        RobotFeatures bot = new RobotFeatures();

        bot.performTask();      // Valid
        bot.performTask();      // Valid

        // bot.batteryLevel = 0;        // Compile error: Direct access blocked
        // bot.logDiagnostics("Test");  // Compile error: Internal method hidden
    }
}


class RobotFeatures {
    private int batteryLevel = 100; // Start fully charged

    // Public method: Controlled action
    public void performTask() {
        if (batteryLevel >= 10) {
            batteryLevel -= 10;
            logDiagnostics("Task performed. Energy consumed.");
        } else {
            System.out.println("Error: Low battery. Cannot perform task.");
        }
    }

    // Public method: Controlled access to recharge
    public void recharge() {
        batteryLevel = 100;
        logDiagnostics("System recharged.");
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Private helper: Internal use only
    private void logDiagnostics(String message) {
        System.out.println("[SYSTEM] " + message + " | Battery: " + batteryLevel + "%");
    }
}
