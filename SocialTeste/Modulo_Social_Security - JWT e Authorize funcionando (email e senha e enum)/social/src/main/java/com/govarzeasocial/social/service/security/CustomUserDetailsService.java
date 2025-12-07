package com.govarzeasocial.social.service.security;

import com.govarzeasocial.social.model.Pessoa;
import com.govarzeasocial.social.repository.PessoaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//SERVIÇO PARA CARREGAR O USER OU COMO VAMOS FAZER ELE
@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private PessoaRepo pessoaRepoRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("loadUserByUsername(-)");
        Pessoa pessoa = pessoaRepoRepo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found with:" + username));

        //Lidar com ROLE
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(pessoa.getTipoPerfil().name()));
        System.out.println("Perfil atual: " + pessoa.getTipoPerfil().name());
        return org.springframework.security.core.userdetails.User.builder()
                .username(pessoa.getEmail()) // usando email como identificador
                .password(pessoa.getSenha()) // senha já codificada
                .authorities(authorities) // você pode adicionar roles depois
                .accountLocked(false)
                .accountExpired(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}
