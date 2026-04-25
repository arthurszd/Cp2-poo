/**
 * Classe abstrata que representa um Veiculo generico.
 * Serve como base para os tipos especificos de veiculo (Caminhao, Moto).
 *
 * Aplica: Herança, Encapsulamento, Construtores, Clean Code.
 *
 * @author Aluno FIAP
 * @version 1.0
 */
public abstract class Veiculo {

    // Atributos privados - Encapsulamento
    private String placa;
    private double capacidadeKg;

    /**
     * Construtor da classe Veiculo.
     *
     * @param placa         Placa do veiculo (ex: "ABC1D23")
     * @param capacidadeKg  Capacidade maxima de carga em quilogramas (deve ser positiva)
     */
    public Veiculo(String placa, double capacidadeKg) {
        this.placa = placa;
        setCapacidadeKg(capacidadeKg); // usa setter para validar
    }

    // ========================
    //  Getters e Setters
    // ========================

    /**
     * Retorna a placa do veiculo.
     * @return placa
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * Define a placa do veiculo.
     * @param placa nova placa
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * Retorna a capacidade maxima de carga em kg.
     * @return capacidadeKg
     */
    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    /**
     * Define a capacidade de carga com validacao.
     * Nao permite valores negativos ou zero.
     *
     * @param capacidadeKg capacidade em kg (deve ser maior que 0)
     */
    public void setCapacidadeKg(double capacidadeKg) {
        if (capacidadeKg <= 0) {
            throw new IllegalArgumentException(
                "Capacidade invalida: " + capacidadeKg + ". Deve ser maior que zero."
            );
        }
        this.capacidadeKg = capacidadeKg;
    }

    /**
     * Exibe as informacoes basicas do veiculo.
     * Cada subclasse pode (e deve) sobrescrever para adicionar detalhes proprios.
     */
    public void exibirInformacoes() {
        System.out.println("Veiculo | Placa: " + placa + " | Capacidade: " + capacidadeKg + " kg");
    }
}
