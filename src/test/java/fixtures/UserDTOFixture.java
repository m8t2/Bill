package fixtures;

import org.apache.commons.lang3.RandomUtils;
import org.example.billing.DTO.UserDTO;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

public class UserDTOFixture {

    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthday;
    private String email;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private static final String ALPHABET =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom RND = new SecureRandom();

    private  String stringRandomizer(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = RND.nextInt(ALPHABET.length());
            sb.append(ALPHABET.charAt(idx));
        }
        return sb.toString();
    }

    public String emailRandomizer(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = RND.nextInt(ALPHABET.length());
            sb.append(ALPHABET.charAt(idx));
        }
        return sb.toString() + "@gmail.com";
    }

    public LocalDate birthdayRandomizer() {
        long start = java.time.LocalDate.of(1940, 1, 1).toEpochDay();
        long end = java.time.LocalDate.of(2025, 1, 1).toEpochDay();
        long random = ThreadLocalRandom.current().nextLong(start, end + 1);
        return LocalDate.ofEpochDay(random);
    }

    public LocalDateTime createdAtRandomizer() {
        long start = java.time.LocalDate.of(2020, 1, 1).toEpochDay();
        long end = java.time.LocalDate.of(2025, 10, 1).toEpochDay();
        long randomDay = java.util.concurrent.ThreadLocalRandom.current().nextLong(start, end + 1);

        long secInDay = 86_400;
        long randomSecond = java.util.concurrent.ThreadLocalRandom.current().nextLong(secInDay);

        return java.time.LocalDate.ofEpochDay(randomDay)
                .atTime(java.time.LocalTime.ofSecondOfDay(randomSecond));
    }

    public  UserDTO randomUserDTO() {
        id = RandomUtils.nextLong();
        firstName = stringRandomizer(8);
        lastName = stringRandomizer(10);
        birthday = birthdayRandomizer();
        createdAt = createdAtRandomizer();
        email = emailRandomizer(10);
        createdAt = createdAtRandomizer();
        updatedAt = createdAt;

        return new UserDTO(id,firstName,lastName,birthday,email,createdAt,updatedAt);
    }


}