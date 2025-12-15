package controller;

import java.io.Serializable;


import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

@Named
@SessionScoped
public class LayoutBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	public String redirecionarAluno() {
		return "aluno?faces-redirect=true";
	}
	
	public String redirecionarProfessor() {
		return "professor?faces-redirect=true";
	}
	
	public String redirecionarCurso() {
		return "curso?faces-redirect=true";
	}
}
