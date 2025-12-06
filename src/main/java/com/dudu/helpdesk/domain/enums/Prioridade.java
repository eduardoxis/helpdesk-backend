package com.dudu.helpdesk.domain.enums;

public enum Prioridade {
	
	ADMIN(0, "ROLE_ADMIN"), CLIENTE(1, "ROLE_CLIENTE"), TECNICO(2, "ROLE_TECNICO");
	
	private Integer codigo;
	private String descricaço;
	
	private Prioridade(Integer codigo, String descricaço) {
		this.codigo = codigo;
		this.descricaço = descricaço;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public String getDescricaço() {
		return descricaço;
	}
	
	public static Prioridade toEnum(Integer cod) { 
		if(cod == null) {
			return null;
		}
		
		for(Prioridade x : Prioridade.values()) {
			if(cod.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Perfil invávlido");
		
	}
	
}
