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

    public String getDados (){
        // lembrar que a variavel dentro de um metodo é burra, ent tem que zerar
        String auxiliar= "";

        auxiliar += "CNPJ: " + cnpj + "\n";
        auxiliar += "Cliente: " + cliente + "\n";

        return auxiliar;
    }


}
