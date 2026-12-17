
class ApplicationConfig {

    // Static variables
    static String appName;
    static String version;
    static int maxSessions;

    // Static block
    static {

        System.out.println("Loading Application Configuration...");

        appName = "Smart Banking Application";
        version = "2.0";
        maxSessions = 500;
    }

    // Static method to display configuration
    static void displayConfig() {

        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);

        System.out.println("---------------------------");
    }

    // Static method to check version support
    static boolean supportsVersion(String requestedVersion) {

        return version.equals(requestedVersion);
    }
}

public class Main {

    public static void main(String[] args) {

        // Display configuration details
        ApplicationConfig.displayConfig();

        // Check supported version
        String checkVersion = "2.0";

        if (ApplicationConfig.supportsVersion(checkVersion)) {

            System.out.println(checkVersion + " is supported.");

        } else {

            System.out.println(checkVersion + " is not supported.");
        }

        // Check another version
        String anotherVersion = "3.0";

        if (ApplicationConfig.supportsVersion(anotherVersion)) {

            System.out.println(anotherVersion + " is supported.");

        } else {

            System.out.println(anotherVersion + " is not supported.");
        }
    }
}
