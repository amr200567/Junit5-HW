package main.najah.test;

import main.najah.code.UserService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UserService Tests")
public class TestUserService {

    UserService userService;

    @BeforeAll
    static void initAll() {
        System.out.println("[BeforeAll] Starting UserService tests");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("[AfterAll] UserService tests complete");
    }

    @BeforeEach
    void setUp() {
        userService = new UserService();
        System.out.println("[BeforeEach] Setup complete - UserService instance ready");
    }

    @AfterEach
    void tearDown() {
        System.out.println("[AfterEach] Teardown complete");
    }


    @Test
    @DisplayName("isValidEmail: valid email returns true")
    void testValidEmail() {
        assertTrue(userService.isValidEmail("test@example.com"));
    }

    @Test
    @DisplayName("isValidEmail: email without @ returns false")
    void testEmailWithoutAt() {
        assertFalse(userService.isValidEmail("testexample.com"));
    }

    @Test
    @DisplayName("isValidEmail: email without dot returns false")
    void testEmailWithoutDot() {
        assertFalse(userService.isValidEmail("test@examplecom"));
    }

    @Test
    @DisplayName("isValidEmail: null email returns false (null check in code)")
    void testNullEmailReturnsFalse() {
        // The code does: email != null && ... so null returns false, no exception
        assertFalse(userService.isValidEmail(null));
    }

    @Test
    @DisplayName("isValidEmail: empty string returns false")
    void testEmptyEmailReturnsFalse() {
        assertFalse(userService.isValidEmail(""));
    }

    @ParameterizedTest
    @CsvSource({
        "user@mail.com,   true",
        "badmail.com,     false",
        "no-dot@com,      false",
        "good@domain.org, true"
    })
    @DisplayName("isValidEmail: parameterized email validation")
    void testEmailParameterized(String email, boolean expected) {
        assertEquals(expected, userService.isValidEmail(email));
    }

    @Test
    @Timeout(1)
    @DisplayName("isValidEmail: timeout test")
    void testEmailTimeout() {
        assertTrue(userService.isValidEmail("a@b.c"));
    }


    @Test
    @DisplayName("authenticate: correct credentials returns true")
    void testAuthenticateValid() {
        assertTrue(userService.authenticate("admin", "1234"));
    }

    @Test
    @DisplayName("authenticate: wrong password returns false")
    void testAuthenticateWrongPassword() {
        assertFalse(userService.authenticate("admin", "wrong"));
    }

    @Test
    @DisplayName("authenticate: wrong username returns false")
    void testAuthenticateWrongUsername() {
        assertFalse(userService.authenticate("user", "1234"));
    }

    @Test
    @DisplayName("authenticate: null username returns false (uses .equals)")
    void testAuthenticateNullUsername() {
        assertFalse(userService.authenticate(null, "1234"));
    }

    @Test
    @DisplayName("authenticate: null password returns false")
    void testAuthenticateNullPassword() {
        assertFalse(userService.authenticate("admin", null));
    }

    @ParameterizedTest
    @CsvSource({
        "admin, 1234,   true",
        "admin, wrong,  false",
        "guest, 1234,   false",
        "guest, wrong,  false"
    })
    @DisplayName("authenticate: parameterized credentials test")
    void testAuthenticateParameterized(String username, String password, boolean expected) {
        assertEquals(expected, userService.authenticate(username, password));
    }


    @Test
    @DisplayName("multiple assertions: valid email + valid auth + invalid cases")
    void testMultipleAssertions() {
        assertTrue(userService.isValidEmail("admin@najah.edu"));
        assertTrue(userService.authenticate("admin", "1234"));
        assertFalse(userService.authenticate("hacker", "pass"));
        assertFalse(userService.isValidEmail("notanemail"));
    }
}
