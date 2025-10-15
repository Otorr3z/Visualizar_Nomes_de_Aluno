package model.estrutura;

public class ListaDuplaAlunos {
    private No<String> inicio;
    private No<String> fim;
    private int tamanho;

    public void adicionar(String nome) {
        No<String> novo = new No<>(nome);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.setProximo(novo);
            novo.setAnterior(fim);
            fim = novo;
        }
        tamanho++;
    }

    public void imprimir() {
        if (inicio == null) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        No<String> atual = inicio;
        while (atual != null) {
            System.out.println("- " + atual.getValor());
            atual = atual.getProximo();
        }
    }

    public int getTamanho() {
        return tamanho;
    }
}
