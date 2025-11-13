/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appnotas;

/**
 *
 * @author Rogerio Pupo TOledo - DSM2
 */

import javax.swing.JOptionPane;

public class Aluno {
    private String nome;
    private double[] notas; // Array estático de 3 posições (como ensinado na aula 1.3)

    // Construtor (aula 1.4)
    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new double[3]; // TP1, TP2, TP3
    }

    // Método para armazenar nota em uma posição específica
    public void definirNota(int indice, double nota) {
        this.notas[indice] = nota;
    }

    // Método para calcular a média aritmética
    public double calcularMedia() {
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        return soma / notas.length;
    }

    // Método para retornar o status com base na média
    public String obterStatus() {
        double media = calcularMedia();
        if (media < 6.0) {
            return "Reprovado";
        } else if (media <= 9.0) {
            return "Aprovado";
        } else {
            return "Ótimo Aproveitamento";
        }
    }

    // Getters (encapsulamento – aula 1.4)
    public String getNome() {
        return nome;
    }

    public double getNota(int indice) {
        return notas[indice];
    }
}