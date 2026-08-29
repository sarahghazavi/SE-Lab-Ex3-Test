package selab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordValidatorTest {

    @Test
    void passwordWithLessThanEightCharactersShouldBeInvalid() {
        boolean result = PasswordValidator.isValid("Abc123");

        assertFalse(result);
    }

    @Test
    void nullPasswordShouldBeInvalid() {
        boolean result = PasswordValidator.isValid(null);

        assertFalse(result);
    }

    @Test
    void passwordWithoutDigitShouldBeInvalid() {
        String password = "Abcdefgh";
        boolean result = PasswordValidator.isValid(password);

        assertFalse(result);
    }

    @Test
    void passwordWithoutUppercaseShouldBeInvalid() {
        String password = "abcdef12";
        boolean result = PasswordValidator.isValid(password);

        assertFalse(result);
    }

    @Test
    void validPasswordShouldBeAccepted() {
        String password = "Abcdef12";
        boolean result = PasswordValidator.isValid(password);

        assertTrue(result);
    }
}
