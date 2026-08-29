package selab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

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
}
