/**
 * Representa um Caminhao, tipo especifico de Veiculo.
 *
 * Aplica: Herança (extends Veiculo), Encapsulamento, Construtores, Clean Code.
 *
 * @author Aluno FIAP
 * @version 1.0
 */
public class Caminhao extends Veiculo {

    // Atributo privado especifico do Caminhao
    private int numeroDeEixos;

    /**
     * Construtor do Caminhao.
     *
     * @param placa          Placa do caminhao
     * @param capacidadeKg   Capacidade maxima de carga em kg
     * @param numeroDeEixos  Numero de eixos do caminhao (deve ser positivo)
     */
    public Caminhao(String placa, double capacidadeKg, int numeroDeEixos) {
        super(placa, capacidadeKg); // chama o construtor da classe pai
        setNumeroDeEixos(numeroDeEixos);
    }

    // ========================
    //  Getters e Setters
    // ========================

    /**
     * Retorna o numero de eixos do caminhao.
     * @return numeroDeEixos
     */
    public int getNumeroDeEixos() {
        return numeroDeEixos;
    }

    /**
     * Define o numero de eixos com validacao.
     * @param numeroDeEixos deve ser maior que zero
     */
    public void setNumeroDeEixos(int numeroDeEixos) {
        if (numeroDeEixos <= 0) {
            throw new IllegalArgumentException(
                "Numero de eixos invalido: " + numeroDeEixos + ". Deve ser maior que zero."
            );
        }
        this.numeroDeEixos = numeroDeEixos;
    }

    /**
     * Exibe as informacoes completas do caminhao,
     * incluindo os dados herdados de Veiculo.
     */
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tipo: Caminhao | Eixos: " + numeroDeEixos);
    }
}
