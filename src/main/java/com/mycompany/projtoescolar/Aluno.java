/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projtoescolar;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Carlos
 */
class Aluno {
    //Atributos
    public String nomeAluno;
    private String cpf;
    public int idade;
    private String genero;
    public String responsavel;
    public int matricula;
    List<Turma> turmas = new ArrayList <>();
    List<Diciplina> diciplinas = new ArrayList <>();
    
    //primiro construtor
    public Aluno (String nomeAluno, String cpf, String responsavel, int idade, String genero, int matricula) {
        this.nomeAluno = nomeAluno;
        this.cpf = cpf;
        this.responsavel = responsavel;
        this.idade = idade;
        this.genero = genero;
        this.matricula = matricula;
    }
    //segundo constutor
     public Aluno (String nomeAluno, String cpf, String responsavel) {
        this.nomeAluno = nomeAluno;
        this.cpf = cpf;
        this.responsavel = responsavel;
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
    public int getMatricula () {
        return this.matricula;
    }
    
    public Aluno (int matricula) {
        this.matricula = matricula;
    }
    
    //Atributos
    public void verNotas () {
        
    }
    public void consultarFrequencia () {
        
    }
    public void consultarHistorico () {
        
    }
    public void consultarComprovateMatricula () {
        System.out.println("=============== Comprovante de Matricula ====================");
        System.out.println("Nome : " + this.nomeAluno);
        System.out.println("CPF : " + this.cpf);
        System.out.println("Idade : " + this.idade);
        System.out.println("Genero : " + this.genero);
        System.out.println("Responsavel : " + this.responsavel);
        System.out.println("Matricula : " + this.matricula);
    }
    public void consultarGradeHorario () {
        
    }

    
}
