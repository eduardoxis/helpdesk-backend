package com.dudu.helpdesk.domain.enums;

public enum Prioridade {
	
	BAIXA(0, "BAIXA"), MEDIA(1, "MEDIA"), ALTA(2, "ALTA");
	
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
		
		throw new IllegalArgumentException("Prioridade inválida");
		
	}
	
}
