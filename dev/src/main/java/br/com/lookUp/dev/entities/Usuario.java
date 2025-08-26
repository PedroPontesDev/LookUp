package br.com.lookUp.dev.entities;

import java.io.Serializable;
import java.util.Set;

import br.com.lookUp.dev.entities.enums.Role;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

public class Usuario implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "usuario")
	private String username;
	@Column(name = "senha")
	private String psswrd;
	
	@ManyToMany(cascade = CascadeType.MERGE )
	@JoinTable(
		    name = "roles_usuarios", // nome da tabela intermediária
		    joinColumns = @JoinColumn(name = "usuario_id"), // coluna que referencia Usuario
		    inverseJoinColumns = @JoinColumn(name = "role_id")) // coluna que referencia Role
		
	private Set<Role> acessosDeUsuario;
	
	public Usuario usuario() {
		
	}
}