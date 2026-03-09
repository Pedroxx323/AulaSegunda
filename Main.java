import Pck_ClasseAbstrata.*;

public class Main {
    public static void main(String[] args) {
        Mulher2 obj_maria = new Mulher2();
        obj_maria.setNome("Maria");
        obj_maria.setEndereco("Rua das alamedas");
        obj_maria.setTelefone("123456789");
        obj_maria.setCabelo("Grande");
        obj_maria.setDinheiro(123456);


        System.out.println("Nome: "+ obj_maria.getNome());
        System.out.println("Endereco: " + obj_maria.getEndereco());



    }
}