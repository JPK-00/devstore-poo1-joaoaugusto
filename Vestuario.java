public class Vestuario extends Produto implements Vendavel {

    private String tamanho;
    private String cor;
    private String material;
    private double desconto;

    public Vestuario(int codigo, String nome, double preco, int quantidade, String tamanho, String cor, String material, double desconto) {
        super(codigo, nome, preco, quantidade);
        this.tamanho = tamanho;
        this.cor = cor;
        this.material = material;
        this.desconto = desconto;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public double calcularPrecoFinal() {
        return getPreco() - (getPreco() * desconto / 100);
    }

    public void aplicarCupom(double percentual) {
        desconto = desconto + percentual;
    }

    public String gerarNotaFiscal() {
        return "NOTA FISCAL - VESTUARIO\n" + getNome() + " (" + tamanho + ", " + cor + ") - R$ " + calcularPrecoFinal();
    }

    public String toString() {
        return super.toString() + " | Tipo: Vestuario | Tamanho: " + tamanho + " | Cor: " + cor + " | Material: " + material + " | Desconto: " + desconto + "%";
    }
}
