import java.util.Scanner;

class Produto {
    int codigo;
    String nome;
    Produto esquerdo, direito;

    Produto(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        esquerdo = direito = null;
    }
}

class Catalogo {
    Produto raiz;

    void inserir(int codigo, String nome) {
        raiz = inserirRec(raiz, codigo, nome);
    }

    Produto inserirRec(Produto raiz, int codigo, String nome) {
        if (raiz == null) {
            return new Produto(codigo, nome);
        }
        if (codigo < raiz.codigo) {
            raiz.esquerdo = inserirRec(raiz.esquerdo, codigo, nome);
        } else if (codigo > raiz.codigo) {
            raiz.direito = inserirRec(raiz.direito, codigo, nome);
        }
        return raiz;
    }

    Produto buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    Produto buscarRec(Produto raiz, int codigo) {
        if (raiz == null || raiz.codigo == codigo) {
            return raiz;
        }
        if (codigo < raiz.codigo) {
            return buscarRec(raiz.esquerdo, codigo);
        } else {
            return buscarRec(raiz.direito, codigo);
        }
    }

    void listar() {
        listarRec(raiz);
    }

    void listarRec(Produto raiz) {
        if (raiz != null) {
            listarRec(raiz.esquerdo);
            System.out.println("Código: " + raiz.codigo + ", Nome: " + raiz.nome);
            listarRec(raiz.direito);
        }
    }

    Produto menor() {
        Produto atual = raiz;
        if (atual == null) return null;
        while (atual.esquerdo != null) {
            atual = atual.esquerdo;
        }
        return atual;
    }

    Produto maior() {
        Produto atual = raiz;
        if (atual == null) return null;
        while (atual.direito != null) {
            atual = atual.direito;
        }
        return atual;
    }
}

public class SistemaCatalogo {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n1 - Inserir produto");
            System.out.println("2 - Buscar produto");
            System.out.println("3 - Listar produtos");
            System.out.println("4 - Produto com menor código");
            System.out.println("5 - Produto com maior código");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch(opcao) {
                case 1:
                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    catalogo.inserir(codigo, nome);
                    System.out.println("Produto inserido!");
                    break;
                case 2:
                    System.out.print("Código para buscar: ");
                    int codBusca = sc.nextInt();
                    Produto p = catalogo.buscar(codBusca);
                    if (p != null) {
                        System.out.println("Produto encontrado: " + p.nome);
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;
                case 3:
                    System.out.println("Produtos em ordem crescente:");
                    catalogo.listar();
                    break;
                case 4:
                    Produto menor = catalogo.menor();
                    if (menor != null) System.out.println("Menor código: " + menor.codigo + ", Nome: " + menor.nome);
                    else System.out.println("Catálogo vazio.");
                    break;
                case 5:
                    Produto maior = catalogo.maior();
                    if (maior != null) System.out.println("Maior código: " + maior.codigo + ", Nome: " + maior.nome);
                    else System.out.println("Catálogo vazio.");
                    break;
            }
        } while (opcao != 0);
        sc.close();
    }
}
