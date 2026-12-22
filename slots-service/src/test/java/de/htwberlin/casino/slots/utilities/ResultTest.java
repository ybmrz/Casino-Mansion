package de.htwberlin.casino.slots.utilities;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultTest {

    @Test
    void success_containsData() {

        Result<String, String> result = Result.success("Hello");

        assertTrue(result.isSuccess());
        assertFalse(result.isFailure());
        assertEquals("Hello", result.getSuccessData());
        assertNull(result.getFailureData());
    }

    @Test
    void failure_containsError() {

        Result<String, String> result = Result.failure("Invalid input");

        assertFalse(result.isSuccess());
        assertTrue(result.isFailure());
        assertNull(result.getSuccessData());
        assertEquals("Invalid input", result.getFailureData());
    }

    @Test
    void success_rejectsNullData() {

        assertThrows(NullPointerException.class,
                () -> Result.success(null));
    }

    @Test
    void failure_rejectsNullError() {

        assertThrows(NullPointerException.class,
                () -> Result.failure(null));
    }
}