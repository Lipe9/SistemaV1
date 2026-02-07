package br.com.felipesilva.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.felipesilva.projeto.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long>{

    

}
