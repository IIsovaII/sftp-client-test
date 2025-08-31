package org.example.unit;

import org.example.Validator;
import org.example.dto.Arguments;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Collections;

import static org.testng.Assert.*;

public class ValidationTest {
    // ==================== validateHost ====================
    @DataProvider(name = "hostTestCases")
    public Object[][] hostTestCases() {
        return new Object[][] {
                // Валидные hosts
                {"localhost", "localhost", true},
                {"test-example.com", "test-example.com", true},
                {"123.example.com", "123.example.com", true},

                // Невалидные hosts
                // Символы которых не должно быть в названии хоста, пробел, кирилица
                {"example.com;", null, false},
                {"ex$ample.com", null, false},
                {"<example.com", null, false},
                {"example com", null, false},
                {"@#$%", null, false},
                {"экзампле.ком", null, false},
                // Пустые строки
                {null, null, false},
                {"", null, false},
                {"   ", null, false}
        };
    }

    @Test(priority = 2, dataProvider = "hostTestCases")
    public void testValidateHost(String input, String expected, boolean shouldPass) {
        if (shouldPass) {
            String result = Validator.validateHost(input);
            assertEquals(result, expected);
        } else {
            assertThrows(IllegalArgumentException.class,
                    () -> Validator.validateHost(input));
        }
    }


    // ==================== validatePort ====================
    @DataProvider(name = "portTestCases")
    public Object[][] portTestCases() {
        return new Object[][] {
                // Валидные порты
                {"1", "1", true}, // граничное
                {"2222", "2222", true},
                {"65535", "65535", true}, // граничное

                // Невалидные порты
                {"0", null, false}, // граничное
                {"65536", null, false}, // граничное
                {"-1", null, false}, // отрицательное
                {"not_a_number", null, false}, // не число
                {"@#$%", null, false}, // спецсимволы
                // Пустые строки
                {null, null, false},
                {"", null, false},
                {"   ", null, false}
        };
    }

    @Test(priority = 2, dataProvider = "portTestCases")
    public void testValidatePort(String input, String expected, boolean shouldPass) {
        if (shouldPass) {
            int result = Validator.validatePort(input);
            assertEquals(result, Integer.parseInt(expected));
        } else {
            assertThrows(IllegalArgumentException.class,
                    () -> Validator.validatePort(input));
        }
    }


    // ==================== validateUsername ====================

    @DataProvider(name = "usernameTestCases")
    public Object[][] usernameTestCases() {
        return new Object[][] {
                // Валидные hosts
                {"john", "john", true},
                {"john_smith", "john_smith", true},
                {"JOHN", "JOHN", true},
                {"1234", "1234", true},
                {"john.smith", "john.smith", true},

                // Невалидные hosts
                // Символы которых не должно быть в названии хоста, пробел, кирилица
                {"john smith", null, false},
                {"john#smith", null, false},
                {"-john", null, false}, // начинается на -
                {"john.", null, false}, // заканчивается на .
                {"@#$%", null, false},
                // Пустые строки
                {null, null, false},
                {"", null, false},
                {"   ", null, false}
        };
    }

    @Test(priority = 2, dataProvider = "usernameTestCases")
    public void testValidateUsername(String input, String expected, boolean shouldPass) {
        if (shouldPass) {
            String result = Validator.validateUsername(input);
            assertEquals(result, expected);
        } else {
            assertThrows(IllegalArgumentException.class,
                    () -> Validator.validateUsername(input));
        }
    }

    // ==================== validatePassword ====================

    @DataProvider(name = "passwordTestCases")
    public Object[][] passwordTestCases() {
        return new Object[][] {
                // Валидные пароли
                {"password123", "password123", true},
                {"P@ssw0rd!", "P@ssw0rd!", true},
                {"normal_password", "normal_password", true},
                {"Test123", "Test123", true},
                {String.join("", Collections.nCopies( 100, "a")),
                        String.join("", Collections.nCopies( 100, "a")), true}, // граничное

                // Невалидные пароли
                {"pass;word", null, false},
                {"pass|word", null, false},
                {"pass&word", null, false},
                {"pass$word", null, false},
                {"pass>word", null, false},
                {"pass<word", null, false},
                {null, null, false},
                {"", null, false},
                {"   ", null, false},
                {String.join("", Collections.nCopies( 101, "a")), null, false}
        };
    }

    @Test(priority = 2, dataProvider = "passwordTestCases")
    public void testValidatePassword(String input, String expected, boolean shouldPass) {
        if (shouldPass) {
            String result = Validator.validatePassword(input);
            assertEquals(result, expected);
        } else {
            assertThrows(IllegalArgumentException.class,
                    () -> Validator.validatePassword(input));
        }
    }

    // ==================== validateArguments ====================

    @Test(priority = 1)
    public void testValidateAndSanitizeArguments_ValidArgs() {
        String[] args = {"example.com", "2222", "test_user", "password123"};

        Arguments result = Validator.validateAndSanitizeArguments(args);

        assertEquals(result.getHost(), "example.com");
        assertEquals(result.getPort(), 2222);
        assertEquals(result.getUsername(), "test_user");
        assertEquals(result.getPassword(), "password123");
    }

    @DataProvider(name = "negativeArgumentsTestCases")
    public Object[][] negativeArgumentsTestCases() {
        return new Object[][] {
                {"localhost"},
                {"localhost", "2222", "user", "pass", "extra"},
                {null, null, null, null},
                {"@#$%", "2222", "user", "pass"},
                {"localhost", "not_number", "user", "pass"},
                {"localhost", "2222", "@", "pass"},
                {"localhost", "2222", "user", ";"},
                {"localhost", "2222", "user@name", "pass"},
                {"localhost", "2222", "user", "pass;word"}
        };
    }

    @Test(priority = 1, dataProvider = "negativeArgumentsTestCases")
    public void testNegativeArgumentsTestCases(String[] args) {
        assertThrows(IllegalArgumentException.class,
                () -> Validator.validateAndSanitizeArguments(args));
    }

    @Test(priority = 1, expectedExceptions = NullPointerException.class)
    public void testValidateAndSanitizeArguments_NullArgs() {
        Validator.validateAndSanitizeArguments(null);
    }
}
