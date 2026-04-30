package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.Pessoa;
import com.example.demo.enums.NivelAcesso;
import com.example.demo.repository.PessoaRepository;

@Configuration
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    public DataInitializer(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public CommandLineRunner initDatabase(PessoaRepository repository) {
        return args -> {
            if (repository.count() <= 0) {
                Pessoa pessoa = new Pessoa();

                pessoa.setEmail("admin@admin.com");
                pessoa.setNivelAcesso(NivelAcesso.ADMIN);
                pessoa.setSenha(passwordEncoder.encode("123456789"));

                repository.save(pessoa);

                System.out.println("Usuario ADMIN criado com sucesso: admin@admin.com");
            } else {
                System.out.println("Usuario ADMIN já existe no banco!");
            }

        };
    };
}
