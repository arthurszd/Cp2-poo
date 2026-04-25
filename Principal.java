/**
 * Classe principal do FiapDelivery.
 * Demonstra o funcionamento do sistema refatorado com:
 * - Heranca (Caminhao e Moto estendem Veiculo)
 * - Encapsulamento (atributos privados, acesso via getters/setters)
 * - Associacao flexivel (Rota aceita qualquer Veiculo)
 * - Construtores com validacao
 * - Clean Code (nomes significativos, metodos com responsabilidade unica)
 *
 * @author Aluno FIAP
 * @version 1.0
 */
public class Principal {

    public static void main(String[] args) {

        // -------------------------------------------------------
        // Cenario 1: Entrega com Caminhao
        // -------------------------------------------------------
        System.out.println(">>> CENARIO 1: Entrega com Caminhao");

        Caminhao caminhao = new Caminhao("ABC1D23", 5000.0, 6);
        Pacote pacotePesado = new Pacote("BR999", 120.0, "Pendente");

        Rota rotaCaminhao = new Rota(pacotePesado, caminhao);
        rotaCaminhao.iniciarEntrega();

        caminhao.exibirInformacoes();
        pacotePesado.exibirInformacoes();

        System.out.println();

        // -------------------------------------------------------
        // Cenario 2: Entrega com Moto
        // (antes impossivel — Rota so aceitava Caminhao)
        // -------------------------------------------------------
        System.out.println(">>> CENARIO 2: Entrega com Moto");

        Moto moto = new Moto("XYZ5E67", 30.0, true);
        Pacote pacoteLeve = new Pacote("SP001", 2.5, "Pendente");

        Rota rotaMoto = new Rota(pacoteLeve, moto);
        rotaMoto.iniciarEntrega();

        moto.exibirInformacoes();
        pacoteLeve.exibirInformacoes();

        System.out.println();

        // -------------------------------------------------------
        // Cenario 3: Tentativa de criar veiculo com capacidade negativa
        // Demonstra a validacao do setter (protecao do encapsulamento)
        // -------------------------------------------------------
        System.out.println(">>> CENARIO 3: Validacao de dados invalidos");

        try {
            Caminhao caminhaoInvalido = new Caminhao("ZZZ0000", -500.0, 4);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado corretamente: " + e.getMessage());
        }

        try {
            Pacote pacoteInvalido = new Pacote("ERR001", -10.0, "Pendente");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado corretamente: " + e.getMessage());
        }
    }
}
