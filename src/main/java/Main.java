
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        logger.info("Application started successfully.");

        String studentName = "Yuktha";
        int studentAge = 19;

        logger.info("Student Name: {}", studentName);
        logger.info("Student Age: {}", studentAge);

        if (studentAge >= 18) {
            logger.info("Student is eligible for registration.");
        } else {
            logger.warn("Student is not eligible for registration.");
        }

        logger.info("Application completed successfully.");
    }
}
