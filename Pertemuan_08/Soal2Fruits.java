package Pertemuan_08;

class Fruits {
    void info() { System.out.println("Buah  : Jeruk"); }
}
class Orange extends Fruits {
    @Override void info() {
        super.info();
        System.out.println("Warna : Orange");
        System.out.println("Rasa  : Manis");
    }
}
class Mandarin extends Orange {
    @Override void info() {
        super.info();
        System.out.println("Jenis : Jeruk Mandarin");
    }
}

public class Soal2Fruits {
    public static void main(String[] args) {
        System.out.println("=== SOAL 2: FRUITS ===");
        new Mandarin().info();
    }
}