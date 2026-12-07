import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// classe cuja funcionalidade e imprimir relatorios e checar dados

public class Consulta {
    private static List<Centro> centros = new ArrayList<>();
    private static List<Usuario> usuarios = new ArrayList<>();
    private static List<Manutencao> equipesManutencao = new ArrayList<>();

    public static void adicionarCentro(Centro centro) {
        if(centro != null)
            centros.add(centro);
        else
            throw new NullPointerException("Centro nao existe.");
    }

    public static void adicionarUsuario(Usuario usuario) {
        if(usuario != null)
            usuarios.add(usuario);
        else
            throw new NullPointerException("Usuario nao existe.");
    }

    public static void adicionarEquipeManutencao(Manutencao equipeManutencao) {
        if(equipeManutencao != null)
            equipesManutencao.add(equipeManutencao);
        else
            throw new NullPointerException("Equipe de manutencao nao existe.");
    }

    public static List<Centro> listarCentros() {
        return centros;
    }

    public static List<Usuario> listarUsuarios() {
        return usuarios;
    }

    public static List<Manutencao> listarEquipesManutencao() {
        return equipesManutencao;
    }

    public static Usuario buscarUsuario(String cadastro) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCadastro().equals(cadastro))
                return usuario;
        }
        return null;
    }

    public static Manutencao buscarEquipeManutencao(Centro centro) {
        for (Manutencao equipeManutencao : equipesManutencao) {
            if (equipeManutencao.getCentro() == centro)
                return equipeManutencao;
        }
        return null;
    }

    public static List<Laboratorio> listarTodosLaboratorios() {
        List<Laboratorio> laboratorios = new ArrayList<>();

        for (Centro centro : centros) {
            laboratorios.addAll(centro.listarLaboratorios());
        }

        return laboratorios;
    }

    public static List<Equipamento> listarTodosEquipamentos() {
        List<Laboratorio> laboratorios = listarTodosLaboratorios();
        List<Equipamento> equipamentos = new ArrayList<>();

        for (Laboratorio laboratorio : laboratorios) {
            equipamentos.addAll(laboratorio.listarEquipamentos());
        }

        return equipamentos;
    }

    public static List<Emprestimo> listarTodosEmprestimosAndamento() {
        List<Emprestimo> todosEmprestimosAndamento = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            todosEmprestimosAndamento.addAll(usuario.listarEmprestimosAndamento());
        }

        return todosEmprestimosAndamento;
    }

    public static List<Emprestimo> listarTodosEmprestimosAtraso() {
        List<Emprestimo> todosEmprestimosAtraso = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            todosEmprestimosAtraso.addAll(usuario.listarEmprestimosAtraso());
        }

        return todosEmprestimosAtraso;
    }

    public static List<Laboratorio> consultarDisponibilidadeLaboratorio(LocalDate data, LocalTime horaInicio, LocalTime horaTermino) {
        List<Laboratorio> laboratorios = listarTodosLaboratorios();
        List<Laboratorio> laboratoriosDisponiveis = new ArrayList<>();

        for (Laboratorio laboratorio : laboratorios)
            if (!laboratorio.possuiReservaConflitante(data, horaInicio, horaTermino))
                laboratoriosDisponiveis.add(laboratorio);

        return laboratoriosDisponiveis;
    }

    public static List<Equipamento> consultarDisponibilidadeEquipamento() {
        List<Equipamento> equipamentos = listarTodosEquipamentos();
        List<Equipamento> equipamentosDisponiveis = new ArrayList<>();

        for (Equipamento equipamento : equipamentos)
            if (!equipamento.possuiEmprestimoNaoConcluido())
                equipamentosDisponiveis.add(equipamento);

        return equipamentosDisponiveis;
    }

    // checagem de identificadores unicos

    public static boolean numeroPatrimonioRepetido(String numeroPatrimonio) {
        List<Equipamento> equipamentos = listarTodosEquipamentos();

        for (Equipamento equipamento : equipamentos) {
            if (equipamento.getNumeroPatrimonio().equals(numeroPatrimonio))
                return true;
        }
        return false;
    }

    public static boolean cadastroRepetido(String cadastro) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCadastro().equals(cadastro))
                return true;
        }
        return false;
    }
}
