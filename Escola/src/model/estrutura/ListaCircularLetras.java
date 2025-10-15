package model.estrutura;

public class ListaCircularLetras {
    private No<Letra> atual;

    // Classe interna que representa uma letra e sua lista de alunos
    public static class Letra {
        private char letra;
        private ListaDuplaAlunos alunos;

        public Letra(char letra) {
            this.letra = letra;
            this.alunos = new ListaDuplaAlunos();
        }

        public char getLetra() {
            return letra;
        }

        public ListaDuplaAlunos getAlunos() {
            return alunos;
        }
    }

    // Cria lista circular com as letras de A até Z
    public ListaCircularLetras() {
        No<Letra> anterior = null;
        No<Letra> primeiro = null;

        for (char c = 'A'; c <= 'Z'; c++) {
            No<Letra> novo = new No<>(new Letra(c));
            if (primeiro == null) {
                primeiro = novo;
            } else {
                anterior.setProximo(novo);
                novo.setAnterior(anterior);
            }
            anterior = novo;
        }

        // Torna circular
        anterior.setProximo(primeiro);
        primeiro.setAnterior(anterior);
        atual = primeiro;
    }

    // Busca uma letra específica
    public Letra buscarLetra(char letra) {
        No<Letra> temp = atual;
        do {
            if (temp.getValor().getLetra() == letra) {
                return temp.getValor();
            }
            temp = temp.getProximo();
        } while (temp != atual);
        return null;
    }
}
