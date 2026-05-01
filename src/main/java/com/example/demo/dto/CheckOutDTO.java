package com.example.demo.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CheckOutDTO {


    @NotNull (message= " o id do posto é obrigatório")
    private Long PostoId;
    
    private MultipartFile foto;
}
