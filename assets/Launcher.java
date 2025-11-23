import java.io.IOException;
import java.io.FileWriter;
import java.io.File;

public class Launcher {
    private static final String EULA_FILE_PATH = "/data/eula.txt";

    /**
     * Writes the eula.txt file with "eula=true" if the EULA environment variable is set to "true" and the file does not already exist.
     */
    public static void main(String[] args) {
        Launcher.runDownloader();
        Launcher.writeEULA();
        Launcher.runServer();
    }

    /**
     * Writes the eula.txt file with "eula=true" if the EULA environment variable is set to "true" and the file does not already exist.
     */
    private static void writeEULA() {
        String eula = System.getenv("EULA");
        if ( eula != null && eula.equalsIgnoreCase("true") ) {
            File file = new File(Launcher.EULA_FILE_PATH);
            if ( !file.exists() ) {
                IO.println("Writing EULA file to accept the EULA...");
                try ( FileWriter fileWriter = new FileWriter(file) ) {
                    fileWriter.write("eula=true\n");
                } catch ( IOException ignored ) {
                    IO.println("Unable to write EULA file, you must do it manually!");
                }
            }
        }
    }

    /**
     * Executes the PaperMC downloader JAR to fetch the server JAR into /data.
     */
    private static void runDownloader() {
        Launcher.run("java", "-jar", "/bin/papermc-downloader.jar", "--out=/data/papermc.jar");
    }

    /**
     * Starts the PaperMC server using either default options or custom JVM flags provided via the MC_OPTS environment variable.
     */
    private static void runServer() {
        String options = System.getenv("MC_OPTS");
        if ( options == null || options.isBlank() ) {
            IO.println("Starting server (java -jar /data/papermc.jar nogui)...");
            Launcher.run("java", "-jar", "/data/papermc.jar", "nogui");
        } else {
            String[] optsArray = options.split(" ");
            String[] command = new String[optsArray.length + 4];
            command[0] = "java";
            System.arraycopy(optsArray, 0, command, 1, optsArray.length);
            command[command.length - 3] = "-jar";
            command[command.length - 2] = "/data/papermc.jar";
            command[command.length - 1] = "nogui";
            IO.println("Starting server (" + String.join(" ", command) + ")...");
            Launcher.run(command);
        }
    }

    /**
     * Runs an external process with the given command arguments, inheriting the current I/O streams, and throws a RuntimeException if the process fails.
     */
    private static void run(String ...command) {
        try {
            Process process = new ProcessBuilder(command).inheritIO().start();
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new RuntimeException("Process exited with code " + exitCode);
            }
        } catch (IOException|InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }
}
