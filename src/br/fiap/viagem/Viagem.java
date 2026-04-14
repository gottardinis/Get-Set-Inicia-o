package br.fiap.viagem;

import br.fiap.carga.Carga;

public class Viagem {
    private double capacidade;
    private int index;
    private Carga [] carga;

    public Viagem() {
        this.capacidade = 10000;
        this.index = 0;
        // tem que nascer no construtor
        this.carga = new Carga[20];
    }

    public boolean reservar (Carga carga){
        if (permitidoReservar(carga.getPeso())){
            this.carga[index] = carga;
            index++;
            return true;
        }
        return false;
    }

    public  double capacidadeReservada(){
        double total = 0;

        for (int i = 0; i < index; i++) {
            total += carga[i].getPeso();
        }
        return total;
    }

    // usamos o boolean pq ele retorna verdadeiro oou falso
    public boolean permitidoReservar (double peso){
        if (index > carga.length && capacidadeReservada() + peso <= capacidade){
            return true;
        } else {
            return false;
        }
    }

}
