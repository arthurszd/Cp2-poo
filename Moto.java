/**
 * Representa uma Moto, tipo especifico de Veiculo.
 *
 * Aplica: Herança (extends Veiculo), Encapsulamento, Construtores, Clean Code.
 *
 * @author Aluno FIAP
 * @version 1.0
 */
public class Moto extends Veiculo {

    // Atributo privado especifico da Moto
    private boolean possuiBau;

    /**
     * Construtor da Moto.
     *
     * @param placa        Placa da moto
     * @param capacidadeKg Capacidade maxima de carga em kg
     * @param possuiBau    Indica se a moto possui bau de entrega
     */
    public Moto(String placa, double capacidadeKg, boolean possuiBau) {
        super(placa, capacidadeKg); // chama o construtor da classe pai
        this.possuiBau = possuiBau;
    }

    // ========================
    //  Getters e Setters
    // ========================

    /**
     * Retorna se a moto possui bau.
     * @return true se possui bau, false caso contrario
     */
    public boolean isPossuiBau() {
        return possuiBau;
    }

    /**
     * Define se a moto possui bau.
     * @param possuiBau true para bau, false para sem bau
     */
    public void setPossuiBau(boolean possuiBau) {
        this.possuiBau = possuiBau;
    }

    /**
     * Exibe as informacoes completas da moto,
     * incluindo os dados herdados de Veiculo.
     */
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        String bau = possuiBau ? "Sim" : "Nao";
        System.out.println("Tipo: Moto | Possui Bau: " + bau);
    }
}
