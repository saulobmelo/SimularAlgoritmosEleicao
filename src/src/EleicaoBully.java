import java.util.List;

public class EleicaoBully {
    public static void iniciar(List<Processo> processos, int idIniciador) {
        RegistradorLog.registrar("P" + idIniciador + " iniciou eleição (Bully)");

        int eleito = -1;
        for (Processo p : processos) {
            if (p.getId() > idIniciador && p.estaAtivo()) {
                RegistradorLog.registrar("P" + idIniciador + " envia mensagem de eleição para P" + p.getId());
            }
        }

        for (int i = processos.size() - 1; i >= 0; i--) {
            Processo p = processos.get(i);
            if (p.estaAtivo()) {
                eleito = p.getId();
                p.definirCoordenador(true);
                RegistradorLog.registrar("Novo coordenador eleito: P" + p.getId());
                break;
            }
        }

        for (Processo p : processos) {
            if (p.getId() != eleito) {
                p.definirCoordenador(false);
            }
        }
    }
}