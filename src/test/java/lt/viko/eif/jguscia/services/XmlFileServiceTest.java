package lt.viko.eif.jguscia.services;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;
/**
 * Unit tests for {@link XmlFileService}.
 * Verifies reading XML files from application resources and handling error cases.
 */
class XmlFileServiceTest {
    /**
     * Verifies that the method throws {@link IllegalArgumentException}
     * when the resource name is null.
     */
    @Test
    void readXmlFromResources_shouldThrow_whenResourceNameIsNull() {
        XmlFileService service = new XmlFileService();

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.readXmlFromResources(null)
        );

        assertEquals("File can not be empty", ex.getMessage());
    }
    /**
     * Verifies that the method throws {@link IllegalArgumentException}
     * when the resource name is blank.
     */
    @Test
    void readXmlFromResources_shouldThrow_whenResourceNameIsBlank() {
        XmlFileService service = new XmlFileService();

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.readXmlFromResources("   ")
        );

        assertEquals("File can not be empty", ex.getMessage());
    }
    /**
     * Verifies that the method throws {@link IOException}
     * when the specified resource file does not exist.
     */
    @Test
    void readXmlFromResources_shouldThrowIOException_whenResourceDoesNotExist() {
        XmlFileService service = new XmlFileService();

        IOException ex = assertThrows(
                IOException.class,
                () -> service.readXmlFromResources("does-not-exist.xml")
        );

        assertEquals("No such file: does-not-exist.xml", ex.getMessage());
    }
    /**
     * Verifies that an existing XML resource file is successfully read
     * and its contents are returned as a string.
     */
    @Test
    void readXmlFromResources_shouldReadResource_whenFileExists() throws Exception {
        XmlFileService service = new XmlFileService();

        String xml = service.readXmlFromResources("test-books.xml");

        assertNotNull(xml);
        assertTrue(xml.contains("<Books>"));
        assertTrue(xml.contains("<book>"));
        assertTrue(xml.contains("<id>1</id>"));
        assertTrue(xml.contains("<title>Test</title>"));
    }
}