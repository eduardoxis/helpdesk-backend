package com.dudu.helpdesk.domain.enums;

public enum Status {
	
	ADMIN(0, "ROLE_ADMIN"), CLIENTE(1, "ROLE_CLIENTE"), TECNICO(2, "ROLE_TECNICO");
	
	private Integer codigo;
	private String descricaço;
	
	private Status(Integer codigo, String descricaço) {
		this.codigo = codigo;
		this.descricaço = descricaço;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public String getDescricaço() {
		return descricaço;
	}
	
	public static Status toEnum(Integer cod) { 
		if(cod == null) {
			return null;
		}
		
		for(Status x : Status.values()) {
			if(cod.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Perfil invávlido");
		
	}
	
}
