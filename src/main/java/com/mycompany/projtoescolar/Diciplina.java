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
class Diciplina {
    public String nome;
    public String horario;
    List<Professor> professores = new ArrayList <>();
    List<Turma> turmas = new ArrayList<>();
    List<Aluno> alunos = new ArrayList <>();
    
    
    public Diciplina (String nome, String hoario) {
        this.nome = nome;
        this.horario = nome;
    }
    
    //metodos
    public void exibirGradeHorario () {
        
    }
    public void exibirProfessores () {
        
    }
    
    
    
    
}
