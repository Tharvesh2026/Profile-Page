package intern.project.audit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AuditService {
    private static final Logger logger = LogManager.getLogger("AuditLogger");

    public static void logEvent(String eventType, String details) {
        logger.info("{}\n{}", eventType, details);
    }
}
