import java.util.ArrayList;
import java.util.List;

public class EleicaoAnel {
    public static void iniciar(List<Processo> processos, int idIniciador) {
        RegistradorLog.registrar("P" + idIniciador + " iniciou eleição (Anel)");
        int n = processos.size();

        List<Integer> idsAnel = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = (idIniciador + i) % n;
            if (processos.get(id).estaAtivo()) {
                idsAnel.add(processos.get(id).getId());
            }
        }

        int maiorId = idsAnel.stream().mapToInt(i -> i).max().orElse(-1);

        for (Processo p : processos) {
            if (p.getId() == maiorId) {
                p.definirCoordenador(true);
                RegistradorLog.registrar("Novo coordenador eleito: P" + p.getId());
            } else {
                p.definirCoordenador(false);
            }
        }
    }
}