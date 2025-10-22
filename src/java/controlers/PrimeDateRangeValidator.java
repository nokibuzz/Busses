package controlers;

import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;


@FacesValidator("primeDateRangeValidator")
public class PrimeDateRangeValidator implements Validator {
private boolean validacionFechas;
    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            return;
        }

        Object startDateValue = component.getAttributes().get("timeFrom");
        if (startDateValue==null) {
            return;
        }

        Date startDate = (Date)startDateValue;
        Date endDate = (Date)value; 

        if (endDate.before(startDate)) {    
        this.validacionFechas = false;        
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Greska!", "Krajnji datum je pre pocetnog!"));           
        }

    }
}
