package br.com.martins.leitura_escrita.model;

public class Contato {
    public String id;
    public String nome;
    public String telefone;
    public String email;

    public String separarDadosContato(){

        String contatoSeparado = id+";"+nome+";"+telefone+";"+email+"\n";

        return contatoSeparado;

    };
}

