public class Main {

    public static void main(String[] args) {

        HistoricoDocumento historico = new HistoricoDocumento();

        Documento documento = new Documento(
                "Relatório Clínico",
                "Conteúdo inicial do documento.",
                "Pedro Eduardo",
                "Versão 1"
        );

        // Estado inicial
        System.out.println("ESTADO INICIAL:");
        documento.exibir();

        // Salvar primeira versão
        historico.adicionarMemento(documento.salvar());

        // Alteração 1
        documento.editarConteudo(
                "Conteúdo atualizado com informações importantes.",
                "Versão 2"
        );

        System.out.println("\nAPÓS PRIMEIRA ALTERAÇÃO:");
        documento.exibir();

        // Salvar segunda versão
        historico.adicionarMemento(documento.salvar());

        // Alteração 2
        documento.editarConteudo(
                "Conteúdo alterado incorretamente pelo usuário.",
                "Versão 3"
        );

        System.out.println("\nAPÓS SEGUNDA ALTERAÇÃO:");
        documento.exibir();

        // Restaurar versão anterior
        System.out.println("\nRESTAURANDO VERSÃO 2...");
        documento.restaurar(historico.obterMemento(1));
        documento.exibir();

        // Restaurar versão mais antiga
        System.out.println("\nRESTAURANDO VERSÃO 1...");
        documento.restaurar(historico.obterMemento(0));
        documento.exibir();
    }
}