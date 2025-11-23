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
public class Escola {
    Scanner abacate = new Scanner (System.in);
    //atributos
    public String nomeEscola;
    public String diretor;
    List<Professor> professores = new ArrayList <>();
    List<Turma> turmas = new ArrayList <>();
    List<Aluno> alunos = new ArrayList<>();
    List<Colaborador> colaboradores = new ArrayList<>();
    
    
    //Metodos
    
    
    List<Aluno> maricularAluno () {
      for (int i = 0; i < 1;i ++) {
         System.out.println("Digite as informaçõs do aluno : ");
        
        System.out.println("Digite o nome do aluno : ");
        String nomeAluno;
        nomeAluno = abacate.nextLine ();
       
        System.out.println("Digite o CPF : ");
        String cpf;
        cpf = abacate.nextLine();
        
        System.out.println("Digite o nome do responsavel : ");
        String responsavel;
        responsavel = abacate.nextLine();
        
        System.out.println("Digite a idade : ");
        int idade;
        idade = abacate.nextInt ();
        abacate.nextLine();
       
        System.out.println("Digite o genero : ");
        String genero;
        genero = abacate.nextLine ();
        
         int matricula = i;
          System.out.println("A matricula do aluno é : " + matricula);
       
        
        Aluno a1 = new Aluno (nomeAluno, cpf, responsavel, idade, genero, matricula);
        this.alunos.add(a1);
      }
      
      return this.alunos;
    }
    
    
    public void exibirAluno (List<Aluno> puxarMatriculados) {
        
        Aluno x;
        for (int i = 0; i < puxarMatriculados.size(); i ++) {
            x = puxarMatriculados.get(i);
            x.consultarComprovateMatricula();
        }
        
    }
    
    
    public void expulsarAluno (List<Aluno> expulsar) { 
       System.out.println("Digite o numero de matricula do Aluno para expulsar : ");
       int num;
       num = abacate.nextInt();
    
     for (int p = 0; p < expulsar.size(); p ++) {
         if (p == num) {
             this.alunos.remove(num);
             System.out.println("Aluno expulso");
     } else {
             System.out.println("Esse aluno não esta matriulado na Escola");
         }
     
         
     }
    }
    //public void orientarAluno () {
      //  
    //}
    List<Professor> contratarPofessor () {
     for (int i = 0; i < 1; i ++) {
        System.out.println("Digite as informações do Professor : ");
        
        System.out.println("Digite o nome : ");
        String nomeProfessor;
        nomeProfessor = abacate.nextLine ();
        
        System.out.println("Digite o CPF : ");
        String cpf;
        cpf = abacate.nextLine ();
        
        System.out.println("Digite o salario : ");
        double salario;
        salario = abacate.nextDouble ();
        abacate.nextLine ();
        
        System.out.println("Digite o genero : ");
        String genero;
        genero = abacate.nextLine ();
        
         System.out.println("Numero de cadastro do professor");
         int cadastro = i;
        
        Professor p1 = new Professor (nomeProfessor, cpf, salario, genero, cadastro);
        this.professores.add(p1);
     }
        
        return this.professores;
    }
    
    public void exibirProfessor (List<Professor> exibirProfessores) {
        Professor p;
        for (int i = 0; i < exibirProfessores.size(); i ++) {
            p = exibirProfessores.get(i);
            p.informacaoProf();
        }
    }
    
    public void demitirProfessor (List<Professor> demitirProf) {
       System.out.println("Digite o numero de cadastro do professor : ");
       int num;
       num = abacate.nextInt();
    
     for (int p = 0; p < demitirProf.size(); p ++) {
         if (p == num) {
             this.professores.remove(num);
             System.out.println("Professor Demitido");
     } else {
             System.out.println("Esse professor não esta cadastrado na escola na Escola");
         }
     }
    }
    public void suspendeProfessor (List<Professor> suspender) {
       System.out.println("Digite o numero de cadastro do professor para suspender : ");
       int num;
       num = abacate.nextInt();
       boolean verificar = true;
       Professor a = new Professor (verificar);
       for (int p = 0; p < suspender.size(); p ++) {
         if (p == num) {
             a.informacaoProf();
             System.out.println("Professor suspenso");
     } else {
             System.out.println("Esse professor não esta cadastrado na escola");
         }
     }     
    }
    List<Colaborador> contratarColaborador () {
         for (int i = 0; i <  2; i ++) {
        System.out.println("Digite as informações do Colaborador : ");
        
        System.out.println("Digite o nome : ");
        String nomeColaborador;
        nomeColaborador = abacate.nextLine ();
        
        System.out.println("Digite o CPF : ");
        String cpf;
        cpf = abacate.nextLine ();
        
        System.out.println("Digite o salario : ");
        double salario;
        salario = abacate.nextDouble ();
        abacate.nextLine ();
        
        System.out.println("Digite o genero : ");
        String genero;
        genero = abacate.nextLine ();
        
        System.out.println("Digite o cargo : ");
        String cargo;
        cargo = abacate.nextLine ();
        
        System.out.println("digite a idade : ");
        int idade;
        idade = abacate.nextInt ();
        
         System.out.println("Numero de cadastro do colaborador");
         int cadastro = i;
        
        Colaborador c1 = new Colaborador (nomeColaborador, cpf, salario, genero, cargo, idade, cadastro);
        this.colaboradores.add(c1);
     }
         return this.colaboradores;
    }
        
    public void demitirColaborador (List<Colaborador> demitirC) {
       System.out.println("Digite o numero de cadastro do colaborador : ");
       int num;
       num = abacate.nextInt();
    
     for (int p = 0; p < demitirC.size(); p ++) {
         if (p == num) {
             this.colaboradores.remove(num);
             System.out.println("Colaborador Demitido");
     } else {
             System.out.println("Esse Colaborador não esta cadastrado na escola na Escola");
         }
     }
    }
   public void suspenderColaboador (List<Colaborador> suspenderC) {
       System.out.println("Digite o numero de cadastro do Colaborador : ");
       int num;
       num = abacate.nextInt();
       boolean verificar = true;
       Colaborador a = new Colaborador (verificar);
       for (int p = 0; p < suspenderC.size(); p ++) {
         if (p == num) {
             a.informacaoSuspenso();
             suspenderC.add(a);
             System.out.println("Colaborador  suspenso");
     } else {
             System.out.println("Esse Colaborador não esta cadastrado na escola na Escola");
         }
     }    
    }
    public void definirEscalaColaborador () {
        System.out.println("Digite o cargo para saber a escala : ");
        String cargo;
        cargo = abacate.nextLine();
        
        if ("Gestão".equals(cargo) || "gestão".equals(cargo)) { 
        System.out.println("============== Escala da Gestão ================");
        System.out.println("Segunda : Organizar documnações ");
        System.out.println("Terça : Gerir as reuniões co os pais ");
        System.out.println("Quarta : Gerir reunião com os professores ");
        System.out.println("Quinta : Oraganizar os demais colaboradores");
        System.out.println("Sexta : Gerir notas e boletins ");
        
    }else if ("Serviços gerais".equals(cargo) || "serviços gerais".equals(cargo)) {
        System.out.println("Segunda : Limpeza das salas de aula e corrredores ");
        System.out.println("Terça : limpeza dos banheiros ");
        System.out.println("Quarta : Manutenção dos equipameentos ");
        System.out.println("Quinta : Verificação dos sistemas de segurança ");
        System.out.println("Sexta : Limpeza geral ");
    }
    }
       public void exibirColaborador (List<Colaborador> exibirColaboradores) {
        Colaborador p;
        for (int i = 0; i < exibirColaboradores.size(); i ++) {
            p = exibirColaboradores.get(i);
            p.informacaoColaborador();
        }
    }
    
    
    
    
}
