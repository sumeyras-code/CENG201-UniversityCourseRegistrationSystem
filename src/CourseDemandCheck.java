import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

// Ders bazındaki özeti, istekler sırayla işlenirken kontrol ediyo 
public class CourseDemandCheck {
    public static void main(String[] args) {
        CourseDemandQueue queue = new CourseDemandQueue();
        RegistrationRequest first = new RegistrationRequest(1001, "CENG201", 1);
        RegistrationRequest second = new RegistrationRequest(1002, "MATH201", 2);
        RegistrationRequest third = new RegistrationRequest(1003, "CENG201", 3);

        // CENG201 için iki, MATH201 için bir istekle başlıyoruz.
        queue.enqueue(first);
        queue.enqueue(second);
        queue.enqueue(third);
        checkSummary(queue, "Waiting requests by course (3 total)", "CENG201: 2", "MATH201: 1");

        checkNextRequest(queue, first);
        checkSummary(queue, "Waiting requests by course (2 total)", "CENG201: 1", "MATH201: 1");

        // MATH201'in tek isteği çıkınca ders özetten kalkması lazım 
        // CENG201 için bekleyen son istek ise özette kalmaya devam etmeli 
        checkNextRequest(queue, second);
        checkSummary(queue, "Waiting requests by course (1 total)", "CENG201: 1");

        // Son istek de çıkınca özet, kuyruğun boş olduğunu göstermesi lazım 
        checkNextRequest(queue, third);
        checkSummary(queue, "Waiting requests by course (0 total)", "(no pending requests)");
        System.out.println("Course demand checks passed.");
    }

    private static void checkNextRequest(CourseDemandQueue queue, RegistrationRequest expected) {
        if (queue.dequeue() != expected) {
            throw new AssertionError("Requests must be processed in FIFO order.");
        }
    }

    private static void checkSummary(CourseDemandQueue queue, String... expectedLines) {
        // Özeti beklenen satırlarla karşılaştırmak için konsol çıktısını yakalıyyor 
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            queue.printDemandSummary();
        } finally {
            // Kontrol sırasında hata olsa bile normal konsol çıktısına dönecek 
            System.setOut(original);
        }

        List<String> actual = buffer.toString(StandardCharsets.UTF_8).lines()
                .collect(Collectors.toList());
        if (!actual.equals(List.of(expectedLines))) {
            throw new AssertionError("Unexpected course demand summary: " + actual);
        }
    }
}
