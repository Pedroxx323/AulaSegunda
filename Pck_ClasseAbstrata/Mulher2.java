package Pck_ClasseAbstrata;

public class Mulher2 extends PessoaAbstrata{
    private float dinheiro;
    private String cabelo;


    @Override
    public void setTelefone(String telefone) {
    this.telefone = telefone;
    }
    @Override
    public String getTelefone() {
        return telefone;
    }
    @Override
    public void setEndereco(String endereco) {
    this.endereco = endereco;
    }
    @Override
    public String getEndereco() {
        return endereco;
    }
    @Override
    public String getNome() {
        return nome;
    }
    @Override
    public void setNome(String nome) {
    this.nome = nome;
    }



    public void setCabelo(String cabelo) {
        this.cabelo = cabelo;
    }

    public String getCabelo() {
        return cabelo;
    }

    public void setDinheiro(float dinheiro) {
        this.dinheiro = dinheiro;
    }

    public float getDinheiro() {
        return dinheiro;
    }
}
