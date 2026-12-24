final class GpaSorter {
    private GpaSorter() {
    }

    static Student[] sortDescending(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student student = students[i];
            int previous = i - 1;
            //düşük GPA’lı öğrencilerin neden sağa kaydırıldığını belli eden kısım, GPA’sı daha düşük öğrencileri sağa kaydırır. Bu yüzden eşit GPA’lı iki öğrenci ilk sıralarını korur. Ayrıca sistem sıralamadan önce bağlı listeyi bir diziye kopyalar. Sıralanan bu dizidir, asıl öğrenci listesinin sırası değişmiyor .
            while (previous >= 0 && students[previous].getGpa() < student.getGpa()) {
                students[previous + 1] = students[previous];
                previous--;
            }
            students[previous + 1] = student;
        }
        return students;
    }
}
//Kod insertion sort kullanıyor. Bir deste kartı elinde sıralanması gibi 
