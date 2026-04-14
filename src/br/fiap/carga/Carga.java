package br.fiap.carga;

import br.fiap.cliente.Cliente;

import java.util.Random;

public class Carga {
    private int id;
    private String destino;
    private double peso;
    private Cliente cliente;

    public Carga( String destino, Cliente cliente) {
        this.destino = destino;
        this.cliente = cliente;

        Random random = new Random();
        this.id = random.nextInt(1000,9999);
        this.peso = random.nextDouble(1000,5000);
    }

    public String getDestino() {
        return destino;

    }
    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public int getId() {
        return id;
    }

    public String getDados (){
        String auxiliar = "";

        auxiliar += "ID: " + id + "\n";
        auxiliar += "Destino: " + destino + "\n";
        auxiliar += "Peso: " + peso + " kg \n";
        auxiliar += "Cliente: " + cliente.getDados() + "\n";

        return auxiliar;
    }


}
