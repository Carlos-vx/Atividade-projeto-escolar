/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projtoescolar;

import java.util.List;

/**
 *
 * @author Carlos
 */
public class ProjtoEscolar {

    public static void main(String[] args) {
        Escola p1 = new Escola();
        //List<Aluno> listaMatriculados = p1.maricularAluno();
        //p1.exibirAluno(listaMatriculados);
        //p1.expulsarAluno(listaMatriculados);
        //p1.exibirAluno(listaMatriculados);
        
        //p1.definirEscalaColaborador();
        
        //List<Professor> professoresC = p1.contratarPofessor();
        //p1.exibirProfessor(professoresC);
       // p1.demitirProfessor(professoresC);
        //p1.exibirProfessor(professoresC);
        //p1.suspendeProfessor(professoresC);
        //p1.exibirProfessor(professoresC);
        
        
        
        List<Colaborador> colaboradoress = p1.contratarColaborador();
        p1.exibirColaborador(colaboradoress);
        Colaborador p2 = null;
        p2.baterPonto(colaboradoress);
        p2.exibirColaboradoresPonto(colaboradoress);
        
    }
}
