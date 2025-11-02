import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;

@Test
public class BoardingTest {

    @Test
    void starting_boarding_changes_status_to_BOARDING() {
        Flight f = sampleFlight(); // helper creates scheduled flight
        f.startBoarding();

        assertThat(f.status()).isEqualTo(FlightStatus.BOARDING);
    }
}
