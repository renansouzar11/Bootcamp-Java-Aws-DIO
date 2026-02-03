package Dio;

import java.util.Scanner;

public class Desafio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String solicitacao = scanner.nextLine();
        String texto = solicitacao.toLowerCase();

        if (texto.contains("servidor") || texto.contains("rodar aplicacoes") || texto.contains("rodar aplicações")) {
            System.out.println("EC2");
        } 
        else if (texto.contains("armazenar") || texto.contains("storage") || texto.contains("imagens") || texto.contains("videos") || texto.contains("arquivos")) {
            System.out.println("S3");
        } 
        else if (texto.contains("banco de dados") || texto.contains("relacional") || texto.contains("mysql") || texto.contains("postgres")) {
            System.out.println("RDS");
        } 
        else if (texto.contains("executar funcoes") || texto.contains("executar funções") || texto.contains("sem servidor") || texto.contains("serverless")) {
            System.out.println("Lambda");
        } 
        else {
            System.out.println("Servico desconhecido");
        }

        scanner.close();
    }
}
