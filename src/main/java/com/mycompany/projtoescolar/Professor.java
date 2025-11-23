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
class Professor {
    Scanner abacate = new Scanner (System.in);
    //Atributos
    public String nomeProfessor;
    private String cpf;
    private String genero;
    private double salario;
    public int cadastro;
    public boolean suspenso;
    public double media;
    List<Diciplina> diciplinas = new ArrayList <>();
    List<Turma> turmas = new ArrayList<>();
    List<Aluno> alunos = new ArrayList <>();
    
    //Construtor
    public Professor (String nomeProfessor, String cpf, double salario, String genero, int cadastro) {
        this.nomeProfessor = nomeProfessor;
        this.cpf = cpf;
        this.salario = salario;
        this.genero = genero;
        this.cadastro = cadastro;
    }
    
    //Segundo constutor
      public Professor (boolean suspenso) {
      this.suspenso = suspenso;
    }
    
    //get e set dos privados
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
    public boolean getSuspenso () {
        return this.suspenso;
    }
    public void setSuspenso (boolean novoSuspenso) {
        this.suspenso = novoSuspenso;
    }
    
    
    //Metodos
    
    public void informacaoProf () {
        System.out.println("============== Informações do Professor =================");
        System.out.println("Nome : " + this.nomeProfessor);
        System.out.println("CPF : "+ this.cpf);
        System.out.println("Salario : R$" + this.salario);
        System.out.println("Genero : " + this.genero);
        System.out.println("Numro de Cadastro : " + this.cadastro);
    }
    
    public void informacaoSuspenso () {
        System.out.println("============== Informações do Professor =================");
        System.out.println("Nome : " + this.nomeProfessor);
        System.out.println("CPF : "+ this.cpf);
        System.out.println("Salario : R$" + this.salario);
        System.out.println("Genero : " + this.genero);
        System.out.println("Numero de Cadastro : " + this.cadastro);
        System.out.println("Professor suspenso : " + this.suspenso);
    }
    
    public void verificarDiciplina () {
        
    }
    public double inserirNotas (List<Aluno> inserirNota) {
        double [] notas = new double [4];
        Aluno x;
        double nota;
        for (int i = 0; i < inserirNota.size(); i ++) {
            for (int y = 1; y <= notas.length; y ++) {
                System.out.println("Digite a " + y + " Nota");
                nota = abacate.nextDouble();
                double media = (notas [1] + notas [2] + notas [3] + notas [4]) / 4;
                media = this.media;
            }
            
            
        }
            return this.media;
           
    }
    public void colocarPresenca () {
        
    }
    public void verificarConogramaDiciplina () {
        
    }
    public void verificarPresenca () {
        
    }
    public void definirSituacaoAcademicaDoAluno (List<Aluno> situacaoAcadeimca) {
        
    }
        
        
}
