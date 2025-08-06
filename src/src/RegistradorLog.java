import java.time.LocalTime;

public class RegistradorLog {
    public static void registrar(String msg) {
        System.out.println("[" + LocalTime.now() + "] " + msg);
    }
}