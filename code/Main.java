import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main() {
        Centro centrotest1 = new Centro("Teste 1");
        Laboratorio labtest1 = new Laboratorio("Teste 1", centrotest1, "teste sem entradas invalidas", 12);
        Equipamento equiptest1 = new Equipamento("121212", "Teste 1", "teste sem entradas invalidas", labtest1);
        Discente userdistest1 = new Discente("Teste um", "email@teste1.com", "senha1", "121212");
        Servidor usersertest1 = new Servidor("Teste um", "email@teste1.com", "senha1", "1212121");

//        Centro centrotest2 = new Centro("");
//        Laboratorio labtest2 = new Laboratorio("Teste 2",   null, "teste com entradas invalidas", 0);
//        Equipamento equiptest2 = new Equipamento("121212", "Teste 1", "teste com entradas invalidas", labtest2);
//        Discente userdistest2 = new Discente("Teste 2", "", "senha2", "2121212");
//        Servidor usersertest2 = new Servidor("Teste dois", "email@teste2.com", "", "aa21aa2");
//
//        System.out.printf("----- Centro ------\nNome: %s\n----------\n", centrotest2.getNome());
//        System.out.printf("----- Laboratorio ------\nNome: %s\nDescricao: %s\nCentro: %s\nCapacidade: %d\n----------\n", labtest2.getNome(), labtest2.getDescricao(), labtest2.getCentro().getNome(), labtest2.getCapacidade());
//        System.out.printf("----- Equipamento ------\nNome: %s\nDescricao: %s\nLaboratorio: %s\nNumero de Patrimonio: %s\n----------\n", equiptest2.getNome(), equiptest2.getDescricao(), equiptest2.getLaboratorio().getNome(), equiptest2.getNumeroPatrimonio());
//        System.out.printf("----- Discente ------\nNome: %s\nEmail: %s\nMatricula: %s\n----------\n", userdistest2.getNome(), userdistest2.getEmail(), userdistest2.getCadastro());
//        System.out.printf("----- Docente ------\nNome: %s\nEmail: %s\nSIAPE: %s\n----------\n", usersertest2.getNome(), usersertest2.getEmail(), usersertest2.getCadastro());

        Manutencao man1 = new Manutencao("1234",centrotest1);
        //TESTE PARA LOGICA DE RESERVA E EMPRESTIMO
        Gerenciador.solicitarReserva(userdistest1,labtest1, LocalDate.of(2026,11,30), LocalTime.of(8,0),LocalTime.of(10,0));
        Gerenciador.solicitarEmprestimo(userdistest1,equiptest1,LocalDate.of(2026,11,29),LocalDate.of(2026,11,30));
        Gerenciador.solicitarReserva(man1,labtest1, LocalDate.of(2026,11,30), LocalTime.of(8,0),LocalTime.of(10,0));
        //TESTE PARA EMPRESTIMO DE EQUIPAMENTO INDISPONIVEL
        Gerenciador.solicitarEmprestimo(usersertest1,equiptest1,LocalDate.of(2026,11,29),LocalDate.of(2026,11,30));
        //TESTE PARA RESERVA DE DATA ANTERIOR A ATUAL
        Gerenciador.solicitarReserva(userdistest1,labtest1,LocalDate.of(2026,11,20), LocalTime.of(8,0),LocalTime.of(10,0));
    }
}
