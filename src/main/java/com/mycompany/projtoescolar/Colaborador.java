/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projtoescolar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Carlos
 */
class Colaborador {
    Scanner abacate = new Scanner (System.in);
    //Atributos
    public String nome;
    private String cpf;
    private String genero;
    private double salario;
    public int idade;
    public String cargo;
    public int cadastro;
    public boolean verificar;
    List<Colaborador> colaboradoresPonto = new ArrayList<>();
    
    //construtor
    public Colaborador (String nome, String cpf, double salario, String genero, String cargo, int idade, int cadastro) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
        this.genero = genero;
        this.cargo = cargo;
        this.idade = idade;
        this.cadastro = cadastro;
    }
    public Colaborador (boolean verificar) {
        this.verificar = verificar;
    }
    
    //set e get
    public String getCpf () {
        return this.cpf;
    }
    public void setCpf (String novoCpf) {
        this.cpf = novoCpf;
    }
    public String getGenero () {
        return this.genero;
    }
    public void setGenero (String novoGenero) {
        this.genero = novoGenero;
    }
    
    public double getSalario () {
        return this.salario;
    }
    public void setSalario (double novoSalario) {
        this.salario = novoSalario;
    }
    public String getCargo () {
        return this.cargo;
    }
    
    //Metodos
    public void verificarEscalaDeTrabalhoGestao () {
        
    }
    

    
    List<Colaborador> baterPonto (List<Colaborador> ponto) {
        Colaborador x;
        System.out.println("Digite seu numero de cadastro para bater o ponto : ");
        int num;
        num = abacate.nextInt();
        for (int i = 0; i < ponto.size(); i++) {
            if (num == i) {
                x = ponto.get(i);
                this.colaboradoresPonto.add(x);
            }
            
        }
        return this.colaboradoresPonto;
        
        
    }
    public void exibirColaboradoresPonto (List<Colaborador> exibir) {
        System.out.println("============ Colaboradores que baateram ponto ============");
        Colaborador y;
        for (int i = 0; i < exibir.size(); i ++) {
            y = exibir.get(i);
            y.informacaoColaborador();
    }
    } 
    
    
    public void informacaoSuspenso () {
        System.out.println("============== Informações do Colaborador=================");
        System.out.println("Nome : " + this.nome);
        System.out.println("CPF : "+ this.cpf);
        System.out.println("Salario : " + this.salario);
        System.out.println("Genero : " + this.genero);
        System.out.println("Cargo : " + this.cargo);
        System.out.println("Idade : " + this.idade);
        System.out.println("Numero de Cadastro : " + this.cadastro);
        System.out.println("Colaborador suspenso : " + this.verificar);
    }
        public void informacaoColaborador () {
        System.out.println("============== Informações do Colaborador=================");
        System.out.println("Nome : " + this.nome);
        System.out.println("CPF : "+ this.cpf);
        System.out.println("Salario : " + this.salario);
        System.out.println("Genero : " + this.genero);
        System.out.println("Cargo : " + this.cargo);
        System.out.println("Idade : " + this.idade);
        System.out.println("Numero de Cadastro : " + this.cadastro);
    }
  
    
}
