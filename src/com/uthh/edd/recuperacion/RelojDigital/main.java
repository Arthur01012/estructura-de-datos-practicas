public class main {
public static void main(String[] args) {
        RelojDigital reloj = new RelojDigital(23, 59, 59);
        System.out.println("Hora actual: " + reloj.toString());
        reloj.avanzarUnSegundo();
        System.out.println("Después de avanzar un segundo: " + reloj.toString());
        reloj.retrocederUnSegundo();
        System.out.println("Después de retroceder un segundo: " + reloj.toString());
    }
}
