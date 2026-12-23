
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
public class Reserva implements Serializable{
    public int id;
    public Utilizador utilizador;
    public Veiculo veiculo;
    public Date data;
    public boolean isValida;

    public Reserva(int id, Utilizador utilizador, Veiculo veiculo, Date data) {
        this.id = id;
        this.utilizador = utilizador;
        this.veiculo = veiculo;
        this.data = new Date();
        this.isValida = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
       
    public Utilizador getUtilizador() {
        return utilizador;
    }

    public void setUtilizador(Utilizador utilizador) {
        this.utilizador = utilizador;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }   

    public boolean isIsValida() {
        return isValida;
    }

    public void setIsValida(boolean isValida) {
        this.isValida = isValida;
    }
    
    
}
