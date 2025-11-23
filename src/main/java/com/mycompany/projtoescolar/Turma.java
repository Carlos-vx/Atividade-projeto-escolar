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
class Turma {
    //Atributos
    public String identificador;
    public String local;
    public String horario;
    List<Aluno> alunos = new ArrayList <>();
    List<Professor> professores = new ArrayList <>();
    
    //construtor
    public Turma (String identificador, String local, String horario) {
        this.identificador = identificador;
        this.local = local;
        this.horario = horario;
    }
    //Metodos
    public void definirLimiteDeAlunos () {
        
    }
    public void inserirProfessorTurma () {
        
    }
    public void inserirAlunoTurma () {
        
    }
    public void removerProfessorTurma () {
        
    }
    public void removerAlunoTurma () {
        
    }
}
