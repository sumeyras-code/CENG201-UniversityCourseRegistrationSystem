import java.util.Map;
import java.util.TreeMap;
//Bu sınıf normal kayıt kuyruğuna ek olarak ders kodu başına bir sayaç tutuyoruz 
public final class CourseDemandQueue extends RegistrationQueue {
    private final Map<String, Integer> pendingByCourse = new TreeMap<>();
//Kuyruk isteklerin sırasını 

//sayaç ise her ders için kaç istek kaldığını 
    @Override
    public void enqueue(RegistrationRequest request) {
        super.enqueue(request);
        pendingByCourse.merge(request.getCourseCode(), 1, Integer::sum);
    }
//önce isteği normal kuyruğa ekler, sonra o dersin sayacını bir arttıryor
    @Override
    public RegistrationRequest dequeue() {
        RegistrationRequest request = super.dequeue();
        if (request != null) {
            pendingByCourse.computeIfPresent(request.getCourseCode(), (course, count) -> {
                return count == 1 ? null : count - 1;
            });
        }
        return request;
    }
//önce sıradaki isteği çıkarır, sonra çıkan isteğin dersine ait sayacı bir azaltıyor
    public void printDemandSummary() {
        System.out.println("Waiting requests by course (" + size() + " total)");
        if (pendingByCourse.isEmpty()) {
            System.out.println("(no pending requests)");
            return;
        }
        //o anki sayıları yazdır
        for (Map.Entry<String, Integer> course : pendingByCourse.entrySet()) {
            System.out.println(course.getKey() + ": " + course.getValue());
        }
    }
}
