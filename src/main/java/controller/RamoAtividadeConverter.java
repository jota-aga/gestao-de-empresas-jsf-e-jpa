package controller;

import java.util.List;

import javax.faces.component.UIComponent;

import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import model.RamoAtividade;

@FacesConverter(forClass = RamoAtividade.class)
public class RamoAtividadeConverter implements Converter {
	
	private List<RamoAtividade> ramos;
	
	public RamoAtividadeConverter(List<RamoAtividade> ramos) {
		super();
		this.ramos = ramos;
	}

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if(value == null) {
			return null;
		}
		
		Long id = Long.valueOf(value);
		
		for(RamoAtividade ramo : ramos) {
			if(id.equals(ramo.getId())) {
				return ramo;
			}
		}
		return null;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if(value == null) {
			return null;
		}
		
		RamoAtividade ramoAtividade = (RamoAtividade) value;
		
		return ramoAtividade.getId().toString();
	}

}
