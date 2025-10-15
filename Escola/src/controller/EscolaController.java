package controller;

import model.estrutura.ListaCircularLetras;
import model.estrutura.ListaDuplaAlunos;

public class EscolaController {
    private ListaCircularLetras listaLetras;

    public EscolaController() {
        listaLetras = new ListaCircularLetras();
    }

    public void adicionarAluno(String nome) {
        if (nome == null || nome.isEmpty()) return;
        char inicial = Character.toUpperCase(nome.charAt(0));

        ListaCircularLetras.Letra letra = listaLetras.buscarLetra(inicial);
        if (letra != null) {
            letra.getAlunos().adicionar(nome);
        } else {
            System.out.println("Letra inválida!");
        }
    }

    public void mostrarAlunosPorLetra(char letra) {
        letra = Character.toUpperCase(letra);
        ListaCircularLetras.Letra encontrada = listaLetras.buscarLetra(letra);
        if (encontrada != null) {
            System.out.println("\nAlunos com a letra " + letra + ":");
            encontrada.getAlunos().imprimir();
        } else {
            System.out.println("Letra não encontrada!");
        }
    }
}
