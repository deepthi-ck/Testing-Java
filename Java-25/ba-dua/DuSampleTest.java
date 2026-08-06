package fixture;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DuSampleTest {
    @Test
    void bothConditionsTrue() {
        assertEquals(1, new DuSample().classify(80, true));
    }

    @Test
    void bothConditionsFalse() {
        assertEquals(0, new DuSample().classify(50, false));
    }
}
