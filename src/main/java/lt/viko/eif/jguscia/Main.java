package lt.viko.eif.jguscia;
/**
 * Entry point of the server application.
 * Starts the server responsible for sending XML data to clients.
 */
public class Main{
    /**
     * Launches the server.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args){
        new Server().start();
    }
}
