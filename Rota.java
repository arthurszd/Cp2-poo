/**
 * Representa uma Rota de entrega do FiapDelivery.
 *
 * A associacao com Veiculo (e nao com Caminhao ou Moto diretamente)
 * torna a classe flexivel: aceita qualquer tipo de veiculo.
 *
 * Aplica: Associacao, Encapsulamento, Construtores, Polimorfismo, Clean Code.
 *
 * @author Aluno FIAP
 * @version 1.0
 */
public class Rota {

    // Associacao com Pacote e com Veiculo (generico - polimorfismo)
    private Pacote pacote;
    private Veiculo veiculo; // aceita Caminhao, Moto ou qualquer futuro Veiculo

    /**
     * Construtor da Rota.
     *
     * @param pacote  Pacote que sera transportado nesta rota
     * @param veiculo Veiculo responsavel pelo transporte (Caminhao, Moto, etc.)
     */
    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    // ========================
    //  Getters e Setters
    // ========================

    /**
     * Retorna o pacote associado a esta rota.
     * @return pacote
     */
    public Pacote getPacote() {
        return pacote;
    }

    /**
     * Define o pacote desta rota.
     * @param pacote novo pacote
     */
    public void setPacote(Pacote pacote) {
        this.pacote = pacote;
    }

    /**
     * Retorna o veiculo associado a esta rota.
     * @return veiculo
     */
    public Veiculo getVeiculo() {
        return veiculo;
    }

    /**
     * Define o veiculo desta rota.
     * @param veiculo novo veiculo (Caminhao, Moto, etc.)
     */
    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    /**
     * Inicia a entrega: exibe informacoes do pacote e do veiculo no console.
     * Renomeado de 'vai' para nome semantico claro.
     */
    public void iniciarEntrega() {
        System.out.println("=== Iniciando Entrega ===");
        System.out.println("Levando pacote [" + pacote.getCodigo() + "]"
                + " no veiculo de placa [" + veiculo.getPlaca() + "]");
        pacote.atualizarStatus("Em transito");
        System.out.println("Status do pacote atualizado para: " + pacote.getStatus());
        System.out.println("=========================");
    }
}
