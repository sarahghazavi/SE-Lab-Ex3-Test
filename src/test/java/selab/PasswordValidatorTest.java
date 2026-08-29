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
        // Arrange
        String password = "Abcdefgh";

        // Act
        boolean result = PasswordValidator.isValid(password);

        // Assert
        assertFalse(result);
    }
}
