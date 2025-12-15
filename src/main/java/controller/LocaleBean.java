package controller;

import java.io.Serializable;

import java.util.Locale;

import javax.enterprise.context.SessionScoped;
import javax.faces.component.UIViewRoot;
import javax.faces.context.FacesContext;
import javax.inject.Named;

@Named
@SessionScoped
public class LocaleBean implements Serializable{
	private Locale currentLocale = FacesContext.getCurrentInstance().getExternalContext().getRequestLocale();
	
	public void englishLocale() {
		UIViewRoot ui =  FacesContext.getCurrentInstance().getViewRoot();
		
		currentLocale = Locale.US;
		
		ui.setLocale(currentLocale);
	}
	
	public void portugueseLocale() {
		UIViewRoot ui =  FacesContext.getCurrentInstance().getViewRoot();
		
		currentLocale = new Locale("pt", "BR");
		
		ui.setLocale(currentLocale);
	}

	public Locale getCurrentLocale() {
		return currentLocale;
	}
}
