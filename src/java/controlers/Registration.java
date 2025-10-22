package controlers;

import beans.Userbean;
import db.HibernateUtil;
import encript.Cripting;
import java.io.IOException;
import java.io.Serializable;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

@ManagedBean(name = "registration")
@SessionScoped
public class Registration implements Serializable {

    private String regMessage;
    private String firstPassword;
    private String passwordConfirmed;
    private Date birthday;
    private Userbean user = new Userbean();

    public void sendRegistration() {

        regMessage = "";

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction trans = session.beginTransaction();

        Criteria cr = session.createCriteria(Userbean.class);

        //Cripting crypto = new Cripting();
        Userbean oldUser = (Userbean) cr.add(Restrictions.eq("username", user.getUsername())).uniqueResult();

        if (firstPassword.equals(passwordConfirmed)) {
            if (checkPassword(firstPassword)) {
                user.setPassword(firstPassword);
            } else {
                addMessage("Paznja", regMessage);
                return;
            }
        } else {
            addMessage("Greska", "Pokusajte ponovo da unesete lozinku");
            return;
        }

        if (oldUser == null) {
            if (birthday != null) {
                java.sql.Date date = new java.sql.Date(birthday.getTime());
                user.setBirthday(date);
                user.setIsAdmin(0);

                session.save(user);
                session.flush();

                addMessage("Info", "Uspesno ste se prijavili na sistem  ");

                trans.commit();
                session.close();

                user = new Userbean();
                birthday = null;
                firstPassword = "";
                passwordConfirmed = "";
            } else {
                addMessage("Greska", "Datum nije legalan");
                return;
            }
        } else {
            addMessage("Greska", "Korisnicko ime vec postoji");
            return;
        }

    }

    boolean checkPassword(String password) {
        boolean ret = true;
        int i;
        int numSmall = 0;
        int numBig = 0;
        int numNums = 0;
        int numSpec = 0;
        if (password.length() < 8 || password.length() > 12) {
            regMessage = "Lozinka treba da ima najmanje 8, a najvise 12 karaktera!";
            //addMessage("Paznja", regMessage);
            ret = false;
            return ret;
        }
        for (i = 0; i < password.length(); i++) {
            if (i == 0) {
                if (!((password.charAt(i) >= 'A' && password.charAt(i) <= 'Z') || (password.charAt(i) >= 'a' && password.charAt(i) <= 'z'))) {
                    regMessage = "Početni karakter mora biti veliko slovo!";
                    ret = false;
                    break;
                }
            }
            if (password.charAt(i) >= 'a' && password.charAt(i) <= 'z') {
                numSmall++;
            } else if (password.charAt(i) >= 'A' && password.charAt(i) <= 'Z') {
                numBig++;
            } else if (password.charAt(i) >= '0' && password.charAt(i) <= '9') {
                numNums++;
            } else if ((password.charAt(i) == '#') || (password.charAt(i) == '&') || (password.charAt(i) == '*') || (password.charAt(i) == '@') || (password.charAt(i) == '.')
                    || (password.charAt(i) == '?') || (password.charAt(i) == '^') || (password.charAt(i) == '-') || (password.charAt(i) == '_') || (password.charAt(i) == '$') || (password.charAt(i) == '!')) {
                numSpec++;
            }
            if (i != 0 && i != (password.length() - 1)) {
                if (password.charAt(i - 1) == password.charAt(i) || password.charAt(i) == password.charAt(i + 1)) {
                    regMessage = "Ne smeju se naći dva uzastopna ista znaka!";
                    ret = false;
                    break;
                }
            }
        }
        if (numSmall < 3) {
            regMessage = "Lozinka mora sadržati najmanje 3 mala slova!";
            ret = false;
        }
        if (numBig == 0) {
            regMessage = "Lozinka mora sadržati bar jedno veliko slovo!";
            ret = false;
        }
        if (numNums == 0) {
            regMessage = "Lozinka mora sadržati bar jedan broj!";
            ret = false;
        }
        if (numSpec == 0) {
            regMessage = "Lozinka mora sadržati bar jedan specijalan znak!";
            ret = false;
        }

        //addMessage("Paznja", regMessage);
        return ret;
    }

    public void addMessage(String summary, String detail) {
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail);
        FacesContext.getCurrentInstance().addMessage(null, message);
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getPasswordConfirmed() {
        return passwordConfirmed;
    }

    public void setPasswordConfirmed(String passwordConfirmed) {
        this.passwordConfirmed = passwordConfirmed;
    }

    public Userbean getUser() {
        return user;
    }

    public void setUser(Userbean user) {
        this.user = user;
    }

    public String getRegMessage() {
        return regMessage;
    }

    public void setRegMessage(String regMessage) {
        this.regMessage = regMessage;
    }

    public String getFirstPassword() {
        return firstPassword;
    }

    public void setFirstPassword(String firstPassword) {
        this.firstPassword = firstPassword;
    }

}
