package controlers;

import beans.Userbean;
import db.HibernateUtil;
import encript.Cripting;
import java.io.Serializable;
import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

@ManagedBean(name = "logIn")
@SessionScoped
public class Login implements Serializable {

    private String username;
    private String password;
    private String message;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String logIn() {
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        session.beginTransaction();

        Criteria cr = session.createCriteria(Userbean.class);

        //Cripting crypto = new Cripting();
        //password = crypto.encrypt(password);
 
        Userbean user = (Userbean) cr.add(Restrictions.eq("username", username)).add(Restrictions.eq("password", password)).uniqueResult();
        session.getTransaction().commit();
        session.close();
        if (user != null) {
            FacesContext fc = FacesContext.getCurrentInstance();
            HttpSession sesija = (HttpSession) fc.getExternalContext().getSession(false);
            sesija.setAttribute("user", user);
            if(user.getIsAdmin()==1){
                return "/admin.xhtml?faces-redirect=true";
            } else {
                return "/RegUser.xhtml?faces-redirect=true";
            }
        } else {
            message = "Proverite svoje korisnicko ime i lozinku!";
            addMessage("Paznja", message);
            return null;
        }
    }

    public String logOut() {
        FacesContext fc = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) fc.getExternalContext().getSession(false);
        session.invalidate();
        return "/index.xhtml?faces-redirect=true";
    }     
    
    public void addMessage(String summary, String detail) {
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail);
        FacesContext.getCurrentInstance().addMessage(null, message);
    }
    
}
