import java.util.Scanner;

class Estudante {
    int matricula;
    String nome;

    Estudante(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }
}

public class SistemaEstudantes {
    static int comparacoesIterativa = 0;
    static int comparacoesRecursiva = 0;

    static void quickSort(Estudante[] arr, int inicio, int fim) {
        if (inicio < fim) {
            int p = partition(arr, inicio, fim);
            quickSort(arr, inicio, p - 1);
            quickSort(arr, p + 1, fim);
        }
    }

    static int partition(Estudante[] arr, int inicio, int fim) {
        Estudante pivot = arr[fim];
        int i = inicio - 1;
        for (int j = inicio; j < fim; j++) {
            if (arr[j].matricula <= pivot.matricula) {
                i++;
                Estudante temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Estudante temp = arr[i + 1];
        arr[i + 1] = arr[fim];
        arr[fim] = temp;
        return i + 1;
    }

    static int buscaBinariaIterativa(Estudante[] arr, int matricula) {
        int inicio = 0, fim = arr.length - 1;
        comparacoesIterativa = 0;
        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            comparacoesIterativa++;
            if (arr[meio].matricula == matricula) return meio;
            else if (arr[meio].matricula < matricula) inicio = meio + 1;
            else fim = meio - 1;
        }
        return -1; 
    }

    static int buscaBinariaRecursiva(Estudante[] arr, int inicio, int fim, int matricula) {
        comparacoesRecursiva++;
        if (inicio > fim) return -1;
        int meio = (inicio + fim) / 2;
        if (arr[meio].matricula == matricula) return meio;
        else if (arr[meio].matricula < matricula)
            return buscaBinariaRecursiva(arr, meio + 1, fim, matricula);
        else
            return buscaBinariaRecursiva(arr, inicio, meio - 1, matricula);
    }

    static int posicaoInsercao(Estudante[] arr, int matricula) {
        int inicio = 0, fim = arr.length - 1;
        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if (arr[meio].matricula < matricula) inicio = meio + 1;
            else fim = meio - 1;
        }
        return inicio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos estudantes deseja cadastrar? ");
        int n = sc.nextInt();
        sc.nextLine();

        Estudante[] alunos = new Estudante[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nome do estudante: ");
            String nome = sc.nextLine();
            System.out.print("Matrícula: ");
            int mat = sc.nextInt();
            sc.nextLine();
            alunos[i] = new Estudante(mat, nome);
        }

        quickSort(alunos, 0, alunos.length - 1);
        System.out.println("\nEstudantes ordenados por matrícula:");
        for (Estudante e : alunos) {
            System.out.println("Matrícula: " + e.matricula + ", Nome: " + e.nome);
        }

        System.out.print("\nDigite matrícula para buscar: ");
        int busca = sc.nextInt();

        int idxIterativa = buscaBinariaIterativa(alunos, busca);
        if (idxIterativa != -1)
            System.out.println("Iterativa: Encontrado " + alunos[idxIterativa].nome + " (Comparações: " + comparacoesIterativa + ")");
        else
            System.out.println("Iterativa: Matrícula não encontrada (Comparações: " + comparacoesIterativa + ")");

        comparacoesRecursiva = 0;
        int idxRecursiva = buscaBinariaRecursiva(alunos, 0, alunos.length - 1, busca);
        if (idxRecursiva != -1)
            System.out.println("Recursiva: Encontrado " + alunos[idxRecursiva].nome + " (Comparações: " + comparacoesRecursiva + ")");
        else
            System.out.println("Recursiva: Matrícula não encontrada (Comparações: " + comparacoesRecursiva + ")");

        int posInsert = posicaoInsercao(alunos, busca);
        System.out.println("Posição para inserção mantendo ordenação: " + posInsert);

        sc.close();
    }
}
