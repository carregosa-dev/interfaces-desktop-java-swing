package br.com.senacead.portalaluno.model;


public class Aluno {
    
    // Variáveis
    private String nome;
    private String email;
    private String curso;
    
    // métodos para acessar e utilizar o dados
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
    
    public String getCurso(){
        return curso;
    }
    
    public void setCurso(String curso){
        this.curso = curso;
    }
    
}
