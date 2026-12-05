import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Estoque estoque = new Estoque();
    static Produto[][] galpao = new Produto[3][3];

    public static void main(String[] args) {
        ArrayList<Produto> salvos = Arquivo.carregar();
        for (Produto p : salvos) {
            try {
                estoque.adicionar(p);
            } catch (EstoqueException e) {
                System.out.println(e.getMessage());
            }
        }

        int op = -1;
        while (op != 0) {
            System.out.println("\n===== DEVSTORE =====");
            System.out.println("1 - Cadastrar eletronico");
            System.out.println("2 - Cadastrar vestuario");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Listar produtos");
            System.out.println("5 - Alocar no galpao");
            System.out.println("6 - Mostrar galpao");
            System.out.println("7 - Ordenar por preco");
            System.out.println("8 - Ordenar por nome");
            System.out.println("9 - Precos finais");
            System.out.println("10 - Vender");
            System.out.println("11 - Remover");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            op = sc.nextInt();
            sc.nextLine();

            try {
                switch (op) {
                    case 1:
                        cadastrarEletronico();
                        break;
                    case 2:
                        cadastrarVestuario();
                        break;
                    case 3:
                        buscar();
                        break;
                    case 4:
                        listar();
                        break;
                    case 5:
                        alocar();
                        break;
                    case 6:
                        mostrarGalpao();
                        break;
                    case 7:
                        estoque.ordenarPorPreco();
                        listar();
                        break;
                    case 8:
                        estoque.ordenarPorNome();
                        listar();
                        break;
                    case 9:
                        precosFinais();
                        break;
                    case 10:
                        vender();
                        break;
                    case 11:
                        remover();
                        break;
                    case 0:
                        Arquivo.salvar(estoque.getLista());
                        System.out.println("Tchau!");
                        break;
                    default:
                        System.out.println("Opcao invalida");
                }
            } catch (EstoqueException e) {
                System.out.println("ERRO: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    static void cadastrarEletronico() throws EstoqueException {
        System.out.print("Codigo: ");
        int cod = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Preco: ");
        double preco = sc.nextDouble();
        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();
        System.out.print("Garantia (meses): ");
        int gar = sc.nextInt();
        System.out.print("Voltagem (110/220/0): ");
        int volt = sc.nextInt();
        sc.nextLine();

        estoque.adicionar(new Eletronico(cod, nome, preco, qtd, gar, volt));
        Arquivo.salvar(estoque.getLista());
        System.out.println("Cadastrado!");
    }

    static void cadastrarVestuario() throws EstoqueException {
        System.out.print("Codigo: ");
        int cod = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Preco: ");
        double preco = sc.nextDouble();
        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();
        sc.nextLine();
        System.out.print("Tamanho (P/M/G): ");
        String tam = sc.nextLine();
        System.out.print("Cor: ");
        String cor = sc.nextLine();
        System.out.print("Material: ");
        String mat = sc.nextLine();
        System.out.print("Desconto (%): ");
        double desc = sc.nextDouble();
        sc.nextLine();

        estoque.adicionar(new Vestuario(cod, nome, preco, qtd, tam, cor, mat, desc));
        Arquivo.salvar(estoque.getLista());
        System.out.println("Cadastrado!");
    }

    static void buscar() {
        System.out.print("Codigo: ");
        int cod = sc.nextInt();
        sc.nextLine();
        Produto p = estoque.buscar(cod);
        if (p == null) {
            System.out.println("Nao achei");
        } else {
            System.out.println(p);
        }
    }

    static void listar() {
        if (estoque.getLista().size() == 0) {
            System.out.println("Estoque vazio");
        }
        for (Produto p : estoque.getLista()) {
            System.out.println(p);
        }
    }

    static void alocar() {
        System.out.print("Codigo do produto: ");
        int cod = sc.nextInt();
        System.out.print("Corredor (0 a 2): ");
        int c = sc.nextInt();
        System.out.print("Prateleira (0 a 2): ");
        int l = sc.nextInt();
        sc.nextLine();
        Produto p = estoque.buscar(cod);
        if (p == null) {
            System.out.println("Produto nao existe");
            return;
        }
        if (c < 0 || c > 2 || l < 0 || l > 2) {
            System.out.println("Posicao invalida");
            return;
        }
        if (galpao[c][l] != null) {
            System.out.println("Posicao ocupada!");
            return;
        }
        galpao[c][l] = p;
        System.out.println("Alocado");
    }

    static void mostrarGalpao() {
        for (int i = 0; i < 3; i++) {
            System.out.print("Corredor " + i + ": ");
            for (int j = 0; j < 3; j++) {
                if (galpao[i][j] == null) {
                    System.out.print("[LIVRE] ");
                } else {
                    System.out.print("[OCUPADO] ");
                }
            }
            System.out.println();
        }
    }

    static void precosFinais() {
        for (Produto p : estoque.getLista()) {
            System.out.println(p.getNome() + " -> R$ " + p.calcularPrecoFinal());
        }
    }

    static void vender() throws EstoqueException {
        System.out.print("Codigo: ");
        int cod = sc.nextInt();
        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();
        sc.nextLine();
        double total = estoque.vender(cod, qtd);
        Produto p = estoque.buscar(cod);
        if (p instanceof Vendavel) {
            Vendavel v = (Vendavel) p;
            System.out.println(v.gerarNotaFiscal());
        }
        System.out.println("Total: R$ " + total);
        Arquivo.salvar(estoque.getLista());
    }

    static void remover() throws EstoqueException {
        System.out.print("Codigo: ");
        int cod = sc.nextInt();
        sc.nextLine();
        estoque.remover(cod);
        Arquivo.salvar(estoque.getLista());
        System.out.println("Removido!");
    }
}
