package com.dudu.helpdesk.domain.enums;

public enum Perfil {
	
	ABERTO(0, "ABERTO"), ANDAMENTO(1, "ANDAMENTO"), ENCERRADO(2, "ENCERRADO");
	
	private Integer codigo;
	private String descricaço;
	
	private Perfil(Integer codigo, String descricaço) {
		this.codigo = codigo;
		this.descricaço = descricaço;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public String getDescricaço() {
		return descricaço;
	}
	
	public static Perfil toEnum(Integer cod) { 
		if(cod == null) {
			return null;
		}
		
		for(Perfil x : Perfil.values()) {
			if(cod.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Status invávlido");
		
	}
	
}
