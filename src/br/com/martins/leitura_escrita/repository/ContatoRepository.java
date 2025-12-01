package br.com.martins.leitura_escrita.repository;

import br.com.martins.leitura_escrita.model.Contato;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ContatoRepository {

    public Contato contato;
    //para gravar necessário usar o path e passar o caminho completp, uri é um identificador de universal de recursos
    //uri é o nome completo de um arquivo
    //atributo provado, quem está fora náo pode ver.
    private Path arquivo = Paths.get("/Users/25203738/Documents/arquivos/dados.csv");

    public void gravar(){
        //serve para se caso o caminho esteja errado realiza uma excessão
        try {
            Files.writeString(arquivo,contato.separarDadosContato(), StandardOpenOption.APPEND);
            System.out.println("Contato gravado com sucesso!");
        } catch (IOException erro) {
            erro.printStackTrace(); //mensagem tecninca para entender o erro

        }
    }

    public void exibirContato(){
        try {
            List<String> linhas = Files.readAllLines(arquivo);
            //outra opcao para realizar o loop
            //no tipo list o melhor a se usar é o foreach
            for(String linha : linhas){
                String[] linhaContato = linha.split(";");
                System.out.println("NOME: "+linhaContato[1]);
                System.out.println("TELEFONE: "+linhaContato[3]);
                System.out.println("EMAIL: "+linhaContato[3]);
                System.out.println("---------------------------");

            }
//            int contator = 0;
//            while (contator < linhas.size()){
//                System.out.println(linhas.get(contator));
//                contator++;
//            }
            System.out.println("F I M !");

        } catch (IOException erro) {
            erro.printStackTrace();
        }

    }
}
