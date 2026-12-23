package io.github.ratnakumar16.labs;

import io.github.ratnakumar16.labs.advanced.*;
import io.github.ratnakumar16.labs.core.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class AllLabsTest {
    @Test
    void testsStringsAndCustomExceptions() {
        assertEquals("Hello Java World", StringAndExceptionLabs.normalizeWhitespace("  Hello   Java\tWorld "));
        assertTrue(StringAndExceptionLabs.isPalindrome("A man, a plan, a canal: Panama"));
        assertThrows(StringAndExceptionLabs.InvalidFormatException.class, () -> StringAndExceptionLabs.normalizeWhitespace("   "));
    }

    @Test
    void testsGenericsCollectionsAndStreams() {
        var readings = List.of(
                new CollectionsGenericsStreams.Reading("S2", "TEMP", 25.0),
                new CollectionsGenericsStreams.Reading("S1", "TEMP", 27.0),
                new CollectionsGenericsStreams.Reading("S3", "HUM", 60.0)
        );
        assertEquals(26.0, CollectionsGenericsStreams.averageByType(readings).get("TEMP"), 1e-9);
        assertEquals(Set.of("S1", "S2", "S3"), CollectionsGenericsStreams.uniqueSortedSensors(readings));
        assertEquals(9, CollectionsGenericsStreams.maxOf(List.of(2, 9, 4)));
    }

    @Test
    void testsConcurrencyAndAtomicCounters() throws Exception {
        assertEquals(55, ConcurrencyLab.sumSquaresParallel(List.of(1, 2, 3, 4, 5), 3));
        assertEquals(4000, ConcurrencyLab.safeConcurrentIncrement(4, 1000));
    }

    @Test
    void testsJdbcCrudWithH2MySqlMode() throws Exception {
        String url = "jdbc:h2:mem:labdb;MODE=MySQL;DB_CLOSE_DELAY=-1";
        SensorJdbcRepository repo = new SensorJdbcRepository(url);
        repo.initSchema();
        repo.save(new SensorJdbcRepository.SensorRow("DHT-1", "DHT22", "Environment", 24.5));
        assertEquals("DHT22", repo.findById("DHT-1").orElseThrow().name());
    }

    @Test
    void testsTcpLoopbackEcho() throws Exception {
        assertEquals("ECHO:hello-socket", TcpEchoLab.echoRoundTrip("hello-socket"));
    }
}
