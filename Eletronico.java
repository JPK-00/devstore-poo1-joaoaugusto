public class Eletronico extends Produto implements Vendavel {

    private int garantia;
    private int voltagem;

    public Eletronico(int codigo, String nome, double preco, int quantidade, int garantia, int voltagem) {
        super(codigo, nome, preco, quantidade);
        this.garantia = garantia;
        this.voltagem = voltagem;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    public int getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(int voltagem) {
        this.voltagem = voltagem;
    }

    public double calcularPrecoFinal() {
        // imposto de importação de 15%
        return getPreco() + getPreco() * 0.15;
    }

    public String gerarNotaFiscal() {
        return "NOTA FISCAL - ELETRONICO\n" + getNome() + " - R$ " + calcularPrecoFinal() + " - garantia " + garantia + " meses";
    }

    public String toString() {
        return super.toString() + " | Tipo: Eletronico | Garantia: " + garantia + " | Voltagem: " + voltagem;
    }
}
