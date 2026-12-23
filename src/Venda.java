
import java.io.Serializable;
import java.util.Date;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ritag
 */
public class Venda implements Serializable{
    public int id;
    public Utilizador user;
    public boolean isConcluida;
    public Date data;

    public Venda(int id, Utilizador user, Date data) {
        this.id = id;
        this.user = user;
        this.isConcluida = false;
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }  

    public boolean isIsConcluida() {
        return isConcluida;
    }

    public void setIsConcluida(boolean isConcluida) {
        this.isConcluida = isConcluida;
    }

    public Utilizador getUser() {
        return user;
    }

    public void setUser(Utilizador user) {
        this.user = user;
    }   
}
