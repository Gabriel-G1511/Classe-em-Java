/**
 * classe que representa um cliente e seus dados pessoais
 */

public class Cliente {

    //Dados do cliente

    String nome;
    String Cpf;
    String  Rg;
    double limiteCredito;



    void exibirDados(){
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + Cpf);
        System.out.println("RG: " + Rg);
        System.out.println("limite: " + limiteCredito);
    }

    void aumentarLimite(double valor){
        limiteCredito += valor;
    }
}
