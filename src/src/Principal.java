import java.util.*;

public class Principal {
    public static void main(String[] args) throws InterruptedException {
        List<Processo> processos = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            processos.add(new Processo(i));
        }

        // Coordenador inicial
        processos.get(4).definirCoordenador(true);
        RegistradorLog.registrar("P4 é o coordenador inicial.");

        // Coordenador falha e retorna
        processos.get(4).definirAtivo(false);
        RegistradorLog.registrar("P4 falhou!");
        EleicaoBully.iniciar(processos, 2);

        Thread.sleep(3000);
        processos.get(4).definirAtivo(true);
        RegistradorLog.registrar("P4 retornou!");

        // Múltiplos processos falham
        processos.get(4).definirAtivo(false);
        processos.get(3).definirAtivo(false);
        RegistradorLog.registrar("P4 e P3 falharam!");
        EleicaoAnel.iniciar(processos, 1);

        // Estado final
        RegistradorLog.registrar("Estado final dos processos:");
        for (Processo p : processos) {
            RegistradorLog.registrar(p.toString() + " - Ativo: " + p.estaAtivo());
        }
    }
}