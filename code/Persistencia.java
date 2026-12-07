import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// classe cuja funcionalidade e salvar e carregar os dados do sistema em arquivos de texto
//
// Formato: um arquivo por entidade, uma linha por objeto, campos separados por ";"
// Objetos que se referenciam (ex.: equipamento -> laboratorio) guardam o identificador do outro
//
//   centros.txt       id;nome
//   laboratorios.txt  id;nome;idCentro;descricao;capacidade
//   equipamentos.txt  id;numeroPatrimonio;nome;descricao;idLaboratorio
//   usuarios.txt      tipo(DISCENTE|SERVIDOR);id;nome;email;senha;matriculaOuSIAPE
//   manutencoes.txt   id;senha;idCentro
//   reservas.txt      idSolicitante;idLaboratorio;data;horaInicio;horaTermino;status
//   emprestimos.txt   idSolicitante;idEquipamento;dataRetirada;previsaoDevolucao;status

public class Persistencia {
    private static final Path PASTA = Path.of("dados");
    private static final Path CENTROS = PASTA.resolve("centros.txt");
    private static final Path LABORATORIOS = PASTA.resolve("laboratorios.txt");
    private static final Path EQUIPAMENTOS = PASTA.resolve("equipamentos.txt");
    private static final Path USUARIOS = PASTA.resolve("usuarios.txt");
    private static final Path MANUTENCOES = PASTA.resolve("manutencoes.txt");
    private static final Path RESERVAS = PASTA.resolve("reservas.txt");
    private static final Path EMPRESTIMOS = PASTA.resolve("emprestimos.txt");

    //               identificadores
    // formato: prefixo + numero sequencial (C1, L1, E1, U1, M1...)
    // o prefixo tambem diz o tipo: reservas e emprestimos usam "U" ou "M" para saber quem solicitou

    private static final Map<String, Integer> ultimoNumero = new HashMap<>();

    private static String novoIdentificador(String prefixo) {
        int numero = ultimoNumero.merge(prefixo, 1, Integer::sum);
        return prefixo + numero;
    }

    // ao carregar, lembra o maior numero ja usado para nao repetir identificadores
    private static void registrarIdentificador(String identificador) {
        String prefixo = identificador.substring(0, 1);
        int numero = Integer.parseInt(identificador.substring(1));
        ultimoNumero.merge(prefixo, numero, Math::max);
    }

    public static String criarIdentificadorCentro() { return novoIdentificador("C"); }

    public static String criarIdentificadorLaboratorio() { return novoIdentificador("L"); }

    public static String criarIdentificadorEquipamento() { return novoIdentificador("E"); }

    public static String criarIdentificadorUsuario() { return novoIdentificador("U"); }

    public static String criarIdentificadorManutencao() { return novoIdentificador("M"); }

    //      salvar os dados adicionados antes de fechar o programa

    public static void salvar() throws IOException {
        try {
            Files.createDirectories(PASTA);

            List<String> linhas = new ArrayList<>();
            for (Centro c : Consulta.listarCentros())
                linhas.add(montar(c.getIdentificador(), c.getNome()));
            Files.write(CENTROS, linhas);

            linhas = new ArrayList<>();
            for (Laboratorio l : Consulta.listarTodosLaboratorios())
                linhas.add(montar(l.getIdentificador(), l.getNome(), l.getCentro().getIdentificador(), l.getDescricao(), String.valueOf(l.getCapacidade())));
            Files.write(LABORATORIOS, linhas);

            linhas = new ArrayList<>();
            for (Equipamento e : Consulta.listarTodosEquipamentos())
                linhas.add(montar(e.getIdentificador(), e.getNumeroPatrimonio(), e.getNome(), e.getDescricao(), e.getLaboratorio().getIdentificador()));
            Files.write(EQUIPAMENTOS, linhas);

            linhas = new ArrayList<>();
            for (Usuario u : Consulta.listarUsuarios()) {
                String tipo = (u instanceof Discente) ? "DISCENTE" : "SERVIDOR";
                linhas.add(montar(tipo, u.getIdentificador(), u.getNome(), u.getEmail(), u.getSenha(), u.getCadastro()));
            }
            Files.write(USUARIOS, linhas);

            linhas = new ArrayList<>();
            for (Manutencao m : Consulta.listarEquipesManutencao())
                linhas.add(montar(m.getIdentificador(), m.getSenha(), m.getCentro().getIdentificador()));
            Files.write(MANUTENCOES, linhas);

            // as reservas sao salvas a partir dos laboratorios, e os emprestimos a partir dos equipamentos
            linhas = new ArrayList<>();
            for (Laboratorio l : Consulta.listarTodosLaboratorios())
                for (Reserva r : l.listarReservas())
                    linhas.add(montar(r.getSolicitante().getIdentificador(), l.getIdentificador(), r.getData().toString(), r.getHoraInicio().toString(), r.getHoraTermino().toString(), r.getStatus()));
            Files.write(RESERVAS, linhas);

            linhas = new ArrayList<>();
            for (Equipamento e : Consulta.listarTodosEquipamentos())
                for (Emprestimo emp : e.listarEmprestimos())
                    linhas.add(montar(emp.getSolicitante().getIdentificador(), e.getIdentificador(),
                            emp.getDataRetirada().toString(), emp.getPrevisaoDevolucao().toString(), emp.getStatus()));
            Files.write(EMPRESTIMOS, linhas);

        } catch (IOException e) {
            throw new IOException("Erro ao salvar os dados: ");
        }
    }

    //                  carregar dados salvos anteriormente
    // deve ser chamado uma unica vez, no inicio do programa, antes de cadastrar qualquer coisa
    // devolve true se leu tudo sem problemas (ou se ainda nao ha arquivos) e false se houve erro
    // a ordem importa: cada arquivo so referencia objetos de arquivos lidos antes dele

    public static void carregar() throws IOException {
        try {
            Map<String, Centro> centros = new HashMap<>();
            for (String[] c : ler(CENTROS)) {
                registrarIdentificador(c[0]);
                centros.put(c[0], new Centro(c[0], c[1]));
            }

            Map<String, Laboratorio> laboratorios = new HashMap<>();
            for (String[] l : ler(LABORATORIOS)) {
                registrarIdentificador(l[0]);
                laboratorios.put(l[0], new Laboratorio(l[0], l[1], centros.get(l[2]), l[3], Integer.parseInt(l[4])));
            }

            Map<String, Equipamento> equipamentos = new HashMap<>();
            for (String[] e : ler(EQUIPAMENTOS)) {
                registrarIdentificador(e[0]);
                equipamentos.put(e[0], new Equipamento(e[0], e[1], e[2], e[3], laboratorios.get(e[4])));
            }

            // usuarios e equipe de manutencao ficam juntos, pois ambos podem fazer reservas e emprestimos
            Map<String, Solicitante> solicitantes = new HashMap<>();
            for (String[] u : ler(USUARIOS)) {
                registrarIdentificador(u[1]);
                if (u[0].equals("DISCENTE"))
                    solicitantes.put(u[1], new Discente(u[1], u[2], u[3], u[4], u[5]));
                else
                    solicitantes.put(u[1], new Servidor(u[1], u[2], u[3], u[4], u[5]));
            }
            for (String[] m : ler(MANUTENCOES)) {
                registrarIdentificador(m[0]);solicitantes.put(m[0], new Manutencao(m[0], m[1], centros.get(m[2])));
            }

            for (String[] r : ler(RESERVAS))
                new Reserva(solicitantes.get(r[0]), laboratorios.get(r[1]), LocalDate.parse(r[2]), LocalTime.parse(r[3]), LocalTime.parse(r[4]), r[5]);

            for (String[] e : ler(EMPRESTIMOS))
                new Emprestimo(solicitantes.get(e[0]), equipamentos.get(e[1]), LocalDate.parse(e[2]), LocalDate.parse(e[3]), e[4]);

        } catch (IOException e) {
            throw new IOException("Erro ao ler os arquivos: ");
        } catch (RuntimeException e) {
            // linha incompleta, identificador inexistente, data invalida...
            throw new RuntimeException("Arquivo de dados invalido ou corrompido: ");
        }
    }

    //               leitura e escrita de linhas

    // le um arquivo e devolve uma lista com os campos de cada linha; se o arquivo nao existe, devolve lista vazia
    private static List<String[]> ler(Path arquivo) throws IOException {
        List<String[]> registros = new ArrayList<>();
        if (!Files.exists(arquivo))
            return registros;

        for (String linha : Files.readAllLines(arquivo))
            if (!linha.isBlank())
                registros.add(dividir(linha));
        return registros;
    }
    //String... significa que o metodo aceita varios parametros do tipo String (0 a muitos)
    private static String montar(String... campos) {
        StringBuilder linha = new StringBuilder();
        for (int i = 0; i < campos.length; i++) {
            if (i > 0)
                linha.append(';');
            linha.append(escapar(campos[i]));
        }
        return linha.toString();
    }

    // campos de texto livre (nome, descricao...) podem conter ";" ou quebra de linha,
    // entao esses caracteres sao "escapados" com "\" ao gravar e restaurados ao ler
    private static String escapar(String texto) {
        return texto.replace("\\", "\\\\")
                .replace(";", "\\;")
                .replace("\r", "")
                .replace("\n", "\\n");
    }

    private static String[] dividir(String linha) {
        List<String> campos = new ArrayList<>();
        StringBuilder atual = new StringBuilder();

        for (int i = 0; i < linha.length(); i++) {
            char c = linha.charAt(i);
            if (c == '\\' && i + 1 < linha.length()) {
                char proximo = linha.charAt(++i);
                if(proximo == 'n'){
                    atual.append('\n');
                } else {
                    atual.append(proximo);
                }
            } else if (c == ';') {
                campos.add(atual.toString());
                atual.setLength(0);
            } else {
                atual.append(c);
            }
        }
        campos.add(atual.toString());

        return campos.toArray(new String[0]);
    }
}
