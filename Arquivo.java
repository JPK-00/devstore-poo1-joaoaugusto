import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Arquivo {

    private static final String NOME_ARQUIVO = "estoque.txt";

    public static void salvar(ArrayList<Produto> lista) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(NOME_ARQUIVO));
            for (Produto p : lista) {
                if (p instanceof Eletronico) {
                    Eletronico e = (Eletronico) p;
                    pw.println("E;" + e.getCodigo() + ";" + e.getNome() + ";" + e.getPreco() + ";" + e.getQuantidade() + ";" + e.getGarantia() + ";" + e.getVoltagem());
                } else {
                    Vestuario v = (Vestuario) p;
                    pw.println("V;" + v.getCodigo() + ";" + v.getNome() + ";" + v.getPreco() + ";" + v.getQuantidade() + ";" + v.getTamanho() + ";" + v.getCor() + ";" + v.getMaterial() + ";" + v.getDesconto());
                }
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo");
        }
    }

    public static ArrayList<Produto> carregar() {
        ArrayList<Produto> lista = new ArrayList<Produto>();
        try {
            File f = new File(NOME_ARQUIVO);
            if (!f.exists()) {
                return lista;
            }
            Scanner sc = new Scanner(f);
            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                String[] campos = linha.split(";");
                if (campos[0].equals("E")) {
                    lista.add(new Eletronico(Integer.parseInt(campos[1]), campos[2], Double.parseDouble(campos[3]),
                            Integer.parseInt(campos[4]), Integer.parseInt(campos[5]), Integer.parseInt(campos[6])));
                } else if (campos[0].equals("V")) {
                    lista.add(new Vestuario(Integer.parseInt(campos[1]), campos[2], Double.parseDouble(campos[3]),
                            Integer.parseInt(campos[4]), campos[5], campos[6], campos[7], Double.parseDouble(campos[8])));
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
        return lista;
    }
}
