/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.appnotas;

/**
 *
 * @author Rogerio Pupo Toledo - DSM2
 */

import javax.swing.JOptionPane;

public class AppNotas {
    public static void main(String[] args) {
        // Cadastro do aluno
        String nome = JOptionPane.showInputDialog(
            null,
            "Digite o nome completo do aluno:",
            "Cadastro de Aluno",
            JOptionPane.QUESTION_MESSAGE
        );

        // Criação do objeto Aluno
        Aluno aluno = new Aluno(nome);

        // Lançamento das três notas (TP1, TP2, TP3)
        String[] descNotas = {"TP1", "TP2", "TP3"};
        for (int i = 0; i < 3; i++) {
            String valorNota = JOptionPane.showInputDialog(
                null,
                "Digite a nota de " + descNotas[i] + ":",
                "Lançamento de Notas",
                JOptionPane.QUESTION_MESSAGE
            );
            double nota = Double.parseDouble(valorNota); // Sem validação
            aluno.definirNota(i, nota);
        }

        // Cálculo da média e status
        double media = aluno.calcularMedia();
        String status = aluno.obterStatus();

        // Exibição do resultado
        String resultado = "Aluno: " + aluno.getNome() + "\n" +
                           "Notas:\n" +
                           "  TP1 = " + aluno.getNota(0) + "\n" +
                           "  TP2 = " + aluno.getNota(1) + "\n" +
                           "  TP3 = " + aluno.getNota(2) + "\n" +
                           "Média: " + String.format("%.2f", media) + "\n" +
                           "Status: " + status;

        JOptionPane.showMessageDialog(
            null,
            resultado,
            "Resultado Final",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}

