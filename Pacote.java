/**
 * Representa um Pacote a ser entregue pelo sistema FiapDelivery.
 *
 * Aplica: Encapsulamento, Construtores, Validacao, Clean Code.
 *
 * @author Aluno FIAP
 * @version 1.0
 */
public class Pacote {

    // Atributos privados - Encapsulamento
    private String codigo;
    private double pesoKg;
    private String status;

    /**
     * Construtor do Pacote.
     *
     * @param codigo  Codigo unico de identificacao do pacote (ex: "BR999")
     * @param pesoKg  Peso do pacote em quilogramas (deve ser positivo)
     * @param status  Status inicial do pacote (ex: "Pendente", "Em transito")
     */
    public Pacote(String codigo, double pesoKg, String status) {
        this.codigo = codigo;
        setPesoKg(pesoKg); // usa setter para validar
        this.status = status;
    }

    // ========================
    //  Getters e Setters
    // ========================

    /**
     * Retorna o codigo do pacote.
     * @return codigo
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Define o codigo do pacote.
     * @param codigo novo codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Retorna o peso do pacote em kg.
     * @return pesoKg
     */
    public double getPesoKg() {
        return pesoKg;
    }

    /**
     * Define o peso do pacote com validacao.
     * Nao permite valores negativos ou zero.
     *
     * @param pesoKg peso em kg (deve ser maior que 0)
     */
    public void setPesoKg(double pesoKg) {
        if (pesoKg <= 0) {
            throw new IllegalArgumentException(
                "Peso invalido: " + pesoKg + ". Deve ser maior que zero."
            );
        }
        this.pesoKg = pesoKg;
    }

    /**
     * Retorna o status atual do pacote.
     * @return status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Atualiza o status do pacote.
     * Renomeado de 'muda' para nome semantico claro.
     *
     * @param novoStatus novo status (ex: "Em transito", "Entregue")
     */
    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    /**
     * Exibe as informacoes do pacote no console.
     */
    public void exibirInformacoes() {
        System.out.println("Pacote | Codigo: " + codigo
                + " | Peso: " + pesoKg + " kg"
                + " | Status: " + status);
    }
}
