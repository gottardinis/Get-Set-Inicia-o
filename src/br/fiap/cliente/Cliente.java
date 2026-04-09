package br.fiap.cliente;

public class Cliente {

    private int cnpj;
    private String cliente;

    public Cliente(int cnpj, String cliente) {
        this.cnpj = cnpj;
        this.cliente = cliente;
    }

    // GET -> pegar valor da variavel
    public String getCliente (){
        return cliente;
    }

    // SET -> alterar o valor da variavel
    public void setCliente (String cliente){
        this.cliente = cliente;

    }

    public int getCnpj(){
        return cnpj;
    }



}
