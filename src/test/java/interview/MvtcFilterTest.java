package interview;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MvtcFilterTest {

    enum Operator { ALL, ANY, NONE, EXACTLY }

    static boolean matches(List<String> sampleValues, Operator operator, List<String> filterValues) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Test
    public void all() {
        assertFalse(matches(List.of("PCR", "WGS"), Operator.ALL, List.of("PCR", "Sanger")));
    }

    @Test
    public void any() {
        assertTrue(matches(List.of("PCR", "WGS"), Operator.ANY, List.of("Sanger", "WGS")));
    }

    @Test
    public void none() {
        assertTrue(matches(List.of("PCR", "WGS"), Operator.NONE, List.of("Sanger")));
    }

    @Test
    public void exactly() {
        assertTrue(matches(List.of("PCR", "WGS"), Operator.EXACTLY, List.of("WGS", "PCR")));
    }
}
