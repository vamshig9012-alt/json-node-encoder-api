import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.vamshi.Main;
import org.vamshi.service.JService;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = Main.class)
class JsonServiceTest {

    @Autowired
    private JService service;

    @Test
    void testEncodeName() {
        String json = "{ \"name\": \"John\" }";

        String result = service.encodeNode(json, "name");

        assertEquals("Sm9obg==", result);
    }

    @Test
    void testEncodeDocument() {
        String json = "{ \"document\": \"ConfidentialData\" }";

        String result = service.encodeNode(json, "document");

        assertEquals("Q29uZmlkZW50aWFsRGF0YQ==", result);
    }
}
