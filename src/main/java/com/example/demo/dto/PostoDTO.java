package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostoDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "O campo posto deve ser preenchido" )
    @Size(max = 50, message = "O campo posto deve ter no minimo 50 caracteres")
    private String posto;

    @NotBlank(message = "O campo descrição deve ser preenchido")
    @Size (max = 200, message = "O campo descrição deve ter no minimo 200 caracteres")
    private String descricao;

}
