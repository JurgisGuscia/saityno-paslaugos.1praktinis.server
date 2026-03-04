package lt.viko.eif.jguscia.services;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
/**
 * Service responsible for loading XML files from the application's resources.
 * {@code <p>}
 * Reads a resource file from the classpath and returns its contents as a UTF-8 string.
 */
public class XmlFileService {
    /**
     * Reads an XML file from the application resources.
     *
     * @param resourceName name or path of the resource file
     * @return contents of the XML file as a string
     * @throws IllegalArgumentException if the resource name is null or blank
     * @throws IOException if the resource cannot be found or read
     */
    public String readXmlFromResources(String resourceName) throws IOException {
        if (resourceName == null || resourceName.isBlank()) {
            throw new IllegalArgumentException("File can not be empty");
        }
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (is == null) {
                throw new IOException("No such file: " + resourceName);
            }
            byte[] bytes = is.readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8);
        }
    }
}