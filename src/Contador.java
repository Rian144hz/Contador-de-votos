import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // scanner padrão

        Map<String,Integer> votos = new LinkedHashMap<>(); // nosso querido map key -> value

        System.out.print("Digite o caminho do seu arquivo.csv: "); // peço o caminho do arquivo
        String caminho = sc.nextLine();// leio esse caminho

        try(BufferedReader br = new BufferedReader(new FileReader(caminho))){ //instancio nosso bufferreader passando nosso camninho

            String linha = br.readLine(); // crio a linha para ser lida
            while (linha!= null){ // enquanto nao for null, ou seja enquanto houver linha
                String[] campos = linha.split(","); // divido por campos ou seja "," virgula
                String nome = campos[0]; // nome é a posição [0]
                int qtd = Integer.parseInt(campos[1]); // e qtd é posição [1]

                if (votos.containsKey(nome)){ // vejo se no meu map tem a chave nome
                    int totalVotos = votos.get(nome); // se existir pego todos os votos usando votos.get(nome) passando nome com key
                    votos.put(nome,qtd + totalVotos); // e aqui eu "somo" qtd com totatl votos pois put adiona.
                }
                else{
                    votos.put(nome,qtd); // caso o contrario so coloco o qtd mesmo
                }
                linha = br.readLine(); // leio a ultima linha
            }
            for ( String chave: votos.keySet()){ // faço um foreach para cada chave do tipo string eu faço votos.keySet() para setar esses dados
                System.out.println(chave+": "+votos.get(chave)); // aqui eu printo acessandp com o votos.get(chave)
            }

        } catch (Exception e) { // trato uma possivel excessao
            System.out.println("Erro: "+e.getMessage()); // retorno a msg de erro
        }
    }
}
