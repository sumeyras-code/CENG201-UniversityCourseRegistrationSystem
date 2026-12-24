public class CourseDemandDemo {
    public static void main(String[] args) {
        //// Ders başına bekleyen istek sayısını ve  ilk istek işlenmeden önce ve sonra gösteriyor 
        CourseDemandQueue queue = new CourseDemandQueue();
        long requestTime = 1_800_000_000_000L;
        queue.enqueue(new RegistrationRequest(1001, "CENG201", requestTime));
        queue.enqueue(new RegistrationRequest(1002, "MATH201", requestTime + 1_000));
        queue.enqueue(new RegistrationRequest(1003, "CENG201", requestTime + 2_000));

        queue.printDemandSummary();

        System.out.println();
        System.out.println("Processed: " + queue.dequeue());
        queue.printDemandSummary();
    }
}
//// İlk ceng 201 isteği çıkınca bu dersin sayısı 2'den 1'e düşmesi lazım
// MATH201 isteğine dokunulmadığı için onun sayısı 1 kalmalı gerekiyor 
