/*
 * Öğrenci listesi, kayıt kuyruğu, ders bırakma yığını ve GPA sıralamasının
 * sınır durumlarında sonucu tahmin ediyoruz 
 * Bir kontrol başarısız olursa program duruyor 
 */
public class ProjectCheck {
    public static void main(String[] args) {
        Student a = new Student(1, "A", "CS", 3.0, 10);
        Student b = new Student(2, "B", "CS", 4.0, 10);
        Student c = new Student(3, "C", "CS", 4.0, 10);
        /*
          Tek öğrenciyi
         *ekleyip sildiğimizde liste tekrar boş olması lazım. Daha sonra listenin
         * son düğümünü silip yeniden ekleme yaparak bağlantıların doğru
         * güncellendiğini kontrol ederiz 
         */
        StudentList list = new StudentList();
        assert list.isEmpty() && !list.removeStudent(1) && list.findStudent(1) == null;
        list.addStudent(a);
        assert list.removeStudent(1) && list.isEmpty();
        list.addStudent(a);
        list.addStudent(b);
        assert list.removeStudent(2);
        list.addStudent(b);
        list.addStudent(c);
        /*
         * Listedeki bir öğrenciyi tekrar eklemeyi deniyoruz ve  aynı numara
         * kabul edilmemeli lazım.
         */
        try {
            list.addStudent(a);
            throw new AssertionError("Duplicate ID was accepted");
        } catch (IllegalArgumentException expected) {
            assert list.size() == 3;
        }
        /*
         * Büyükten küçüğe
         * sıralamada sonuç B, C, A olmalı. Sıralamadan sonra asıl listenin
         * ilk öğrencisinin hâlâ A olduğunu da kontrol etmemiz lazım 
         */
        Student[] ranking = GpaSorter.sortDescending(list.toArray());
        assert ranking[0] == b && ranking[1] == c && ranking[2] == a;
        assert list.toArray()[0] == a;

        RegistrationRequest first = new RegistrationRequest(1, "CENG201", 1);
        RegistrationRequest second = new RegistrationRequest(2, "CENG201", 2);
        /*
         *FIFO kuralına göre ilk eklediğimiz
         * istek önce çıkmalı. İkisi de çıktıktan sonra boyut sıfır olmalı
         * ve aynı kuyruk yeni bir istek alıp çıkarabilmeli.
         */
        RegistrationQueue queue = new RegistrationQueue();
        assert queue.dequeue() == null;
        queue.enqueue(first);
        queue.enqueue(second);
        assert queue.dequeue() == first && queue.dequeue() == second && queue.size() == 0;
        queue.enqueue(second);
        assert queue.dequeue() == second && queue.dequeue() == null;

        DropRecord oldDrop = new DropRecord(1, "MATH201", 1);
        DropRecord newDrop = new DropRecord(2, "MATH201", 2);
        /*
         * peek ve pop.  İki kayıt ekledikten
         * sonra peek en yeni kaydı göstermeli ama çıkarmamalı.
         * Son pop çağrısı yığının tekrar boş olduğunu doğrulaması lazım.
         */
        DropStack stack = new DropStack();
        assert stack.pop() == null && stack.peek() == null;
        stack.push(oldDrop);
        stack.push(newDrop);
        assert stack.peek() == newDrop && stack.pop() == newDrop;
        assert stack.pop() == oldDrop && stack.pop() == null;
        System.out.println("Project edge-case checks passed.");
    }
}
