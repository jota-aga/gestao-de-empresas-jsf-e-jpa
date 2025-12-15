package model;

import java.io.Serializable;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;

import org.hibernate.validator.constraints.NotEmpty;
import org.hibernate.validator.constraints.br.CNPJ;

import enums.TipoEmpresa;

@Entity
@Table(name = "empresa")
public class Empresa implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotEmpty
	@Column(name="nome_fantasia", nullable=false, length = 80)
	private String nomeFantasia;
	
	@NotNull
	@CNPJ
	@Column(nullable=false, unique=true, length = 18)
	private String cnpj;
	
	@NotEmpty
	@Column(name = "razao_social", nullable=false, length = 120)
	private String razaoSocial;
	
	@Column(precision=10, scale=2)
	private BigDecimal faturamento;
	
	@NotNull
	@Past
	@Temporal(TemporalType.DATE)
	@Column(name="data_fundacao")
	private Date dataFundacao;
	
	@NotNull
	@ManyToOne
	@JoinColumn(name="ramo_atividade_id", nullable=false)
	private RamoAtividade ramoAtividade;
	
	@NotNull
	@Column(nullable=false,  length = 30)
	@Enumerated(value = EnumType.STRING)
	private TipoEmpresa tipo;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public Date getDataFundacao() {
		return dataFundacao;
	}

	public void setDataFundacao(Date dataFundacao) {
		this.dataFundacao = dataFundacao;
	}

	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}

	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public TipoEmpresa getTipo() {
		return tipo;
	}

	public void setTipo(TipoEmpresa tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return "Empresa [nomeFantasia=" + nomeFantasia + "]";
	}

	public BigDecimal getFaturamento() {
		return faturamento;
	}

	public void setFaturamento(BigDecimal faturamento) {
		this.faturamento = faturamento;
	}
}
