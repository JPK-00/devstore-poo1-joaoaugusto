import java.util.ArrayList;

public class Estoque {

    private ArrayList<Produto> lista = new ArrayList<Produto>();

    public void adicionar(Produto p) throws EstoqueException {
        if (buscar(p.getCodigo()) != null) {
            throw new EstoqueException("Já existe produto com esse código!");
        }
        lista.add(p);
    }

    public Produto buscar(int codigo) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo() == codigo) {
                return lista.get(i);
            }
        }
        return null;
    }

    public void remover(int codigo) throws EstoqueException {
        Produto p = buscar(codigo);
        if (p == null) {
            throw new EstoqueException("Produto não encontrado");
        }
        lista.remove(p);
    }

    public double vender(int codigo, int qtd) throws EstoqueException {
        Produto p = buscar(codigo);
        if (p == null) {
            throw new EstoqueException("Produto não encontrado");
        }
        if (p.getQuantidade() < qtd) {
            throw new EstoqueException("Estoque insuficiente! Só tem " + p.getQuantidade());
        }
        p.setQuantidade(p.getQuantidade() - qtd);
        return p.calcularPrecoFinal() * qtd;
    }

    public void ordenarPorPreco() {
        // bubble sort
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                if (lista.get(j).getPreco() > lista.get(j + 1).getPreco()) {
                    Produto aux = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, aux);
                }
            }
        }
    }

    public void ordenarPorNome() {
        // selection sort
        for (int i = 0; i < lista.size() - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < lista.size(); j++) {
                if (lista.get(j).getNome().compareTo(lista.get(menor).getNome()) < 0) {
                    menor = j;
                }
            }
            Produto aux = lista.get(i);
            lista.set(i, lista.get(menor));
            lista.set(menor, aux);
        }
    }

    public ArrayList<Produto> getLista() {
        return lista;
    }
}
