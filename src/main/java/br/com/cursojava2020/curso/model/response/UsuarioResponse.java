package br.com.cursojava2020.curso.model.response;

public class UsuarioResponse {

    private Long id;
    private String nome;
    private String email;
    private String telefone;

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}