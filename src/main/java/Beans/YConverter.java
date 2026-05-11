package Beans;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import java.util.ResourceBundle;

@FacesConverter("doubleConverter")
public class YConverter implements Converter<Double> {

    private ResourceBundle getMessages(FacesContext context) {
        return ResourceBundle.getBundle("Beans.messages", context.getViewRoot().getLocale());
    }

    @Override
    public Double getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(value.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            ResourceBundle messages = getMessages(context);
            throw new ConverterException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            messages.getString("error.title"),
                            messages.getString("error.invalidNumber")));
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Double value) {
        return value == null ? "" : value.toString();
    }
}