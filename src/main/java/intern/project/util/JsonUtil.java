package intern.project.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;

public class JsonUtil {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T readValue(InputStream is, Class<T> clazz) throws IOException {
        return mapper.readValue(is, clazz);
    }

    public static void writeValue(Writer writer, Object value) throws IOException {
        mapper.writeValue(writer, value);
    }

    public static String writeValueAsString(Object value) throws IOException {
        return mapper.writeValueAsString(value);
    }
}
