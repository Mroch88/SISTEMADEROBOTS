package sistemaderobots;

public class SISTEMADEROBOTS {

    public static void resultado() {

        Robot1 r1 = new Robot1("R1", 100);
        Robot2 r2 = new Robot2("R2", 10);
        Robot3 r3 = new Robot3("R3", 80);

        r1.tarea();
        r2.tarea();
        r3.tarea();

        System.out.println();

        r1.volar();
        r2.sumergirse();
        r3.enviardatos();
    }

    public static void main(String[] args) {
        resultado();
    }
}
