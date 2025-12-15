package util;

import java.io.Serializable;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

public class FacesMessages implements Serializable{
	private void add(String msg, FacesMessage.Severity severety) {
		FacesMessage fm = new FacesMessage(msg);
		fm.setSeverity(severety);
		
		FacesContext.getCurrentInstance().addMessage(null, fm);
	}
	
	public void info(String msg) {
		add(msg, FacesMessage.SEVERITY_INFO);
	}
}
