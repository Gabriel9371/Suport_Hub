package br.com.suportHub.SuportHub.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTagRequest(

        @NotBlank(message = "O nome da tag é obrigatório.")
        @Size(max = 80, message = "O nome da tag deve ter no máximo 80 caracteres.")
        String name

) {}