package controller;

import java.io.Serializable;


import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import enums.TipoEmpresa;
import model.Empresa;
import model.RamoAtividade;
import repository.Empresas;
import repository.RamoAtividades;
import service.CadastroEmpresaService;
import util.FacesMessages;

@Named
@ViewScoped
public class GestaoEmpresasBean implements Serializable{
	
		private static final long serialVersionUID = 1L;
		
		@Inject
		private Empresas empresas;
		
		@Inject
		private RamoAtividades ramoAtividades;
		
		private List<Empresa> listaEmpresas;
		
		@Inject
		private FacesMessages fm;
		
		@Inject
		private CadastroEmpresaService cadastroEmpresaService;
		
		private String pesquisa;
		
		private Converter ramoAtividadeConverter;
		
		private Empresa empresa;
		
		public void prepararNovaEmpresa() {
			this.empresa = new Empresa();
			System.out.println(empresa);
		}
		
		public void prepararEdicaoEmpresa() {
			ramoAtividadeConverter = new RamoAtividadeConverter(Arrays.asList(empresa.getRamoAtividade()));
		}
		
		public void salvar() {
			cadastroEmpresaService.salvar(empresa);
			
			atualizarRegistros();
			Locale locale = FacesContext.getCurrentInstance().getViewRoot().getLocale();
			
			ResourceBundle bundle = ResourceBundle.getBundle("keywords.keywords", locale);
			String mensagem = bundle.getString("salvar_sucesso");
			fm.info(mensagem);
			
			RequestContext.getCurrentInstance().update(Arrays.asList("frm:empresasDataTable","frm:messages" ));
		}

		public List<RamoAtividade> completarRamoAtividade(String termo){
			List<RamoAtividade> ramos = ramoAtividades.pesquisar(termo);
			
			ramoAtividadeConverter = new RamoAtividadeConverter(ramos);
			
			return ramos;
		}
		
		public void pesquisar() {
			this.listaEmpresas = empresas.pesquisar(this.pesquisa);
			
			 
			if(listaEmpresas.isEmpty()) {
				Locale locale = FacesContext.getCurrentInstance().getViewRoot().getLocale();
				
				ResourceBundle bundle = ResourceBundle.getBundle("keywords.keywords", locale);
				
				String mensagem = bundle.getString("procurar_erro");
				fm.info(mensagem);
			}
		}
		
		public void todasEmpresas() {
			this.listaEmpresas = empresas.todasEmpresas();
		}
		
		public void excluir() {
			cadastroEmpresaService.excluir(empresa);
			
			this.empresa = null;
			atualizarRegistros();
			
			Locale locale = FacesContext.getCurrentInstance().getViewRoot().getLocale();
			
			ResourceBundle bundle = ResourceBundle.getBundle("keywords.keywords", locale);
			
			String mensagem = bundle.getString("excluir_sucesso");
			fm.info(mensagem);
		}
		
		public List<Empresa> getListaEmpresas(){
			return this.listaEmpresas;
		}
		
		private void atualizarRegistros() {
			if(jaHouvePesquisa()) {
				pesquisar();
			}
			else {
				todasEmpresas();
			}
			
		}
		
		public boolean jaHouvePesquisa() {
			return !(pesquisa == null || pesquisa.isEmpty());
		}
		
		public String getPesquisa() {
			return pesquisa;
		}
		
		public void setPesquisa(String pesquisa) {
			this.pesquisa = pesquisa;
		}
		
		public TipoEmpresa[] getTiposEmpresa(){
			return TipoEmpresa.values();
		}

		public RamoAtividades getRamoAtividades() {
			return ramoAtividades;
		}

		public void setRamoAtividades(RamoAtividades ramoAtividades) {
			this.ramoAtividades = ramoAtividades;
		}

		public Converter getRamoAtividadeConverter() {
			return ramoAtividadeConverter;
		}
		
		public Empresa getEmpresa() {
			return this.empresa;
		}
		
		public void setEmpresa(Empresa empresa) {
			this.empresa = empresa;
		}
		
		public boolean isEmpresaSelecionada() {
			return (empresa != null && empresa.getId() != null);
		}
}
