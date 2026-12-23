
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ritag
 */
public class Utilizador implements Serializable{
    public String nome;
    public TipoUtilizador tipo;
    public String username;
    public String password;
    
    public Utilizador(){}
    
    public Utilizador(String nome, String username, String password, TipoUtilizador tipo){
        this.nome = nome;        
        this.username = username;
        this.password = password;
        this.tipo = tipo;
    }    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoUtilizador getTipo() {
        return tipo;
    }

    public void setTipo(TipoUtilizador tipo) {
        this.tipo = tipo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }   
    
}

