package controlers;

import javax.faces.bean.ManagedBean;
import javax.faces.event.ActionEvent;

@ManagedBean(name="indexchanger")
public class IndexchangerNOT { 
    
    private boolean enabledL = true;
    private boolean enabledR = false;
    private boolean enabledG = false;
    
    
    public String login(){
        enabledL = true;
        enabledR = false;
        enabledG = false;
        return "/index.xhtml?faces-redirect=true";
    }
    
    public String reg(){
        enabledL = false;
        enabledR = true;
        enabledG = false;
        return "/registration.xhtml?faces-redirect=true";
    }
    
    public String guest(){
        enabledL = false;
        enabledR = false;
        enabledG = true;
        return "/admin.xhtml?faces-redirect=true";
    }

    public boolean isEnabledL() {
        return enabledL;
    }

    public void setEnabledL(boolean enabledL) {
        this.enabledL = enabledL;
    }

    public boolean isEnabledR() {
        return enabledR;
    }

    public void setEnabledR(boolean enabledR) {
        this.enabledR = enabledR;
    }

    public boolean isEnabledG() {
        return enabledG;
    }

    public void setEnabledG(boolean enabledG) {
        this.enabledG = enabledG;
    }
    
}
