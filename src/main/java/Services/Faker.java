package Services;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Wrapper for Java Faker to generate random test data.
 */
public class Faker {

    private static final com.github.javafaker.Faker faker = new com.github.javafaker.Faker(Locale.ENGLISH);

    private Faker() {
    }

    public static String firstName() {
        return faker.name().firstName();
    }

    public static String lastName() {
        return faker.name().lastName();
    }

    public static String fullName() {
        return faker.name().fullName();
    }

    public static String email() {
        return faker.internet().emailAddress();
    }

    public static String companyName() {
        return faker.company().name();
    }

    public static String phoneNumber() {
        return faker.phoneNumber().phoneNumber();
    }

    public static String address() {
        return faker.address().fullAddress();
    }

    public static String city() {
        return faker.address().city();
    }

    public static String country() {
        return faker.address().country();
    }

    public static String zipCode() {
        return faker.address().zipCode();
    }

    public static String number(int digits) {
        return faker.number().digits(digits);
    }

    public static int numberBetween(int min, int max) {
        return faker.number().numberBetween(min, max);
    }

    public static String uuid() {
        return faker.internet().uuid();
    }

    public static String datePast(int atMostDaysAgo) {
        return faker.date().past(atMostDaysAgo, java.util.concurrent.TimeUnit.DAYS).toString();
    }

    public static String dateFuture(int atMostDaysAhead) {
        return faker.date().future(atMostDaysAhead, java.util.concurrent.TimeUnit.DAYS).toString();
    }

    /**
     * Date in m/d/yy format (e.g. 2/2/26). Uses today.
     */
    public static String dateMdyy() {
        return new SimpleDateFormat("M/d/yy").format(new Date());
    }

    /**
     * Date in m/d/yy format, offset by days from today.
     */
    public static String dateMdyy(int daysFromToday) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, daysFromToday);
        return new SimpleDateFormat("M/d/yy").format(cal.getTime());
    }

    /**
     * Raw Faker instance for advanced usage.
     */
    public static com.github.javafaker.Faker get() {
        return faker;
    }
}
