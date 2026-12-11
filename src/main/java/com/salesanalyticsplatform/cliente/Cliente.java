package com.salesanalyticsplatform.cliente;

import com.salesanalyticsplatform.validation.ValidCpfCnpj;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Erro: o nome é obrigatório")
    @Size(max = 150, message = "Erro: o nome deve ter no máximo 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nome;

    @NotBlank(message = "Erro: o e-mail é obrigatório")
    @Email(message = "Erro: o e-mail informado é inválido")
    @Size(max = 150, message = "Erro: o e-mail deve ter no máximo 150 caracteres")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotBlank(message = "Erro: o CPF/CNPJ é obrigatório")
    @Size(min = 11, max = 14, message = "Erro: informe um CPF com 11 dígitos ou um CNPJ com 14 dígitos")
    @Pattern(regexp = "[0-9]{11}|[0-9]{14}",
            message = "Erro: informe um CPF com 11 dígitos ou um CNPJ com 14 dígitos")
    @ValidCpfCnpj
    @Column(nullable = false, unique = true, length = 14)
    private String cpfCnpj;

    @Size(max = 20, message = "Erro: o telefone deve ter no máximo 20 caracteres")
    @Column(length = 20)
    private String telefone;

    @Size(max = 255, message = "Erro: o endereço deve ter no máximo 255 caracteres")
    @Column(length = 255)
    private String endereco;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;

    @PrePersist
    protected void prePersist() {
        dataCadastro = LocalDateTime.now();
    }

    @Column(nullable = false)
    private Boolean ativo = true;


    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}