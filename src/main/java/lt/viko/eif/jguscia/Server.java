package lt.viko.eif.jguscia;
import lt.viko.eif.jguscia.services.XmlFileService;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
/**
 * Simple TCP server responsible for sending XML data to a connected client.
 * {@code <p>}
 * The server reads an XML file from application resources and sends it
 * to the first client that connects to the configured port.
 */
public class Server {
    private static final int PORT = 8080;
    /**
     * Starts the server and waits for a client connection.
     * {@code <p>}
     * Once a client connects, the server reads {@code data.xml} from resources,
     * sends it to the client, and then terminates.
     */
    public void start() {
        System.out.println("Server started on: " + PORT);
        XmlFileService xmlFileService = new XmlFileService();
        try (ServerSocket serverSocket = new ServerSocket(PORT);
            Socket clientSocket = serverSocket.accept()) {
            System.out.println("Client connected.");
            String xml = xmlFileService.readXmlFromResources("data.xml");
            byte[] data = xml.getBytes(StandardCharsets.UTF_8);
            clientSocket.getOutputStream().write(data);
            clientSocket.getOutputStream().flush();
            System.out.println("XML sent. Server stopped.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}