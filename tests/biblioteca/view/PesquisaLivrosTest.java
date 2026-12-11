package biblioteca.view;

import dao.LivrosDAO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import modelo.Livro;

public class PesquisaLivrosTest {
    public static void main(String[] args) {
        isbnEncaminhaConsulta();
        isbnSemResultado();
        tituloEncaminhaConsulta();
        autorEncaminhaConsulta();
        todosListaCatalogo();
        pesquisaVaziaListaCatalogo();
        disponibilidadePreservada();
        filtroDesconhecidoListaCatalogo();
        System.out.println("8 testes de pesquisa passaram.");
    }

    private static void isbnEncaminhaConsulta() {
        DaoFalso dao = new DaoFalso();
        List<Livro> livros = LivrosForm.consultarLivros(dao, "978-1", "ISBN");
        verificar(dao.chamadas.equals(Arrays.asList("isbn:978-1")),
                "O filtro ISBN deve encaminhar o texto ao DAO, sem listar todo o catálogo");
        verificarIds(livros, 2);
    }

    private static void isbnSemResultado() {
        DaoFalso dao = new DaoFalso();
        List<Livro> livros = LivrosForm.consultarLivros(dao, "inexistente", "ISBN");
        verificar(dao.chamadas.equals(Arrays.asList("isbn:inexistente")),
                "ISBN inexistente também deve usar a busca por ISBN");
        verificar(livros.isEmpty(), "A ausência de resultado não pode virar catálogo completo");
    }

    private static void tituloEncaminhaConsulta() {
        DaoFalso dao = new DaoFalso();
        List<Livro> livros = LivrosForm.consultarLivros(dao, "Java", "Título");
        verificar(dao.chamadas.equals(Arrays.asList("titulo:Java")), "Título deve manter sua consulta");
        verificarIds(livros, 1);
    }

    private static void autorEncaminhaConsulta() {
        DaoFalso dao = new DaoFalso();
        List<Livro> livros = LivrosForm.consultarLivros(dao, "Ana", "Autor");
        verificar(dao.chamadas.equals(Arrays.asList("autor:Ana")), "Autor deve manter sua consulta");
        verificarIds(livros, 3);
    }

    private static void todosListaCatalogo() {
        DaoFalso dao = new DaoFalso();
        verificarIds(LivrosForm.consultarLivros(dao, "texto", "Todos"), 1, 2, 3);
        verificar(dao.chamadas.equals(Arrays.asList("todos")), "Todos deve manter a listagem completa");
    }

    private static void pesquisaVaziaListaCatalogo() {
        DaoFalso dao = new DaoFalso();
        verificarIds(LivrosForm.consultarLivros(dao, "", "ISBN"), 1, 2, 3);
        verificar(dao.chamadas.equals(Arrays.asList("todos")), "Limpar a pesquisa deve restaurar o catálogo");
    }

    private static void disponibilidadePreservada() {
        DaoFalso dao = new DaoFalso();
        verificarIds(LivrosForm.consultarLivros(dao, "texto", "Disponíveis"), 1, 3);
        verificarIds(LivrosForm.consultarLivros(dao, "texto", "Indisponíveis"), 2);
        verificar(dao.chamadas.equals(Arrays.asList("todos", "todos")),
                "Os filtros de disponibilidade devem manter o comportamento com pesquisa preenchida");
    }

    private static void filtroDesconhecidoListaCatalogo() {
        DaoFalso dao = new DaoFalso();
        verificarIds(LivrosForm.consultarLivros(dao, "texto", "Outro"), 1, 2, 3);
        verificar(dao.chamadas.equals(Arrays.asList("todos")), "Filtro desconhecido deve listar o catálogo");
    }

    private static void verificarIds(List<Livro> livros, Integer... ids) {
        List<Integer> encontrados = new ArrayList<>();
        for (Livro livro : livros) encontrados.add(livro.getId());
        verificar(encontrados.equals(Arrays.asList(ids)), "Livros inesperados: " + encontrados);
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static class DaoFalso extends LivrosDAO {
        final List<String> chamadas = new ArrayList<>();

        @Override
        public List<Livro> listarLivros() {
            chamadas.add("todos");
            return new ArrayList<>(Arrays.asList(livro(1, true), livro(2, false), livro(3, true)));
        }

        @Override
        public List<Livro> buscarLivroPorISBN(String pesquisa) {
            chamadas.add("isbn:" + pesquisa);
            return "978-1".equals(pesquisa)
                    ? new ArrayList<>(Arrays.asList(livro(2, false))) : new ArrayList<>();
        }

        @Override
        public List<Livro> buscarLivroPorTitulo(String pesquisa) {
            chamadas.add("titulo:" + pesquisa);
            return new ArrayList<>(Arrays.asList(livro(1, true)));
        }

        @Override
        public List<Livro> buscarLivroPorAutor(String pesquisa) {
            chamadas.add("autor:" + pesquisa);
            return new ArrayList<>(Arrays.asList(livro(3, true)));
        }

        private Livro livro(int id, boolean disponivel) {
            Livro livro = new Livro();
            livro.setId(id);
            livro.setDisponivel(disponivel);
            return livro;
        }
    }
}
