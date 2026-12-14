package testproject;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class AggregatorResetTest {
    @Test
    void resetClearsSumAndAllowsReuse() {
        Aggregator a = new Aggregator();
        a.addValue(7);
        a.reset();
        assertThat(a.getSum()).isZero();
        a.addValue(-3);
        assertThat(a.getSum()).isEqualTo(-3);
    }
}
