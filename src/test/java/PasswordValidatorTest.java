package org.mavensample;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    @Test
    void testValidPassword() {
        PasswordValidator validator = new PasswordValidator("Abc123$%");
        assertTrue(validator.isValid());
    }

    @Test
    void testShortPassword() {
        PasswordValidator validator = new PasswordValidator("A1$");
        assertFalse(validator.isValid());
    }

    @Test
    void testNullPassword() {
        assertThrows(IllegalArgumentException.class, () -> {
            new PasswordValidator(null).isValid();
        });
    }
}


