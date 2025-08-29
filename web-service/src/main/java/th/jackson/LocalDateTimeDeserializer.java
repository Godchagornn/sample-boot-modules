package th.jackson;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;

public class LocalDateTimeDeserializer extends StdDeserializer<LocalDateTime> {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public LocalDateTimeDeserializer() {
        super(LocalDateTime.class);
    }

    @Override
    public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String dateString = p.getText();
        if (dateString != null && !dateString.trim().isEmpty()) {
            try {
                // Try the first format (with space)
                return LocalDateTime.parse(dateString, formatter1);
            } catch (Exception e1) {
                try {
                    // Try the second format (with T)
                    return LocalDateTime.parse(dateString, formatter2);
                } catch (Exception e2) {
                    // If both fail, try ISO format
                    return LocalDateTime.parse(dateString);
                }
            }
        }
        return null;
    }
}
