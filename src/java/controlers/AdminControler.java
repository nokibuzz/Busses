package controlers;

import beans.Bus;
import beans.Driver;
import db.HibernateUtil;
import java.io.Serializable;
import java.util.Date;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

@ManagedBean(name = "admincontroler")
@SessionScoped
public class AdminControler implements Serializable {

    private Driver driver = new Driver();
    private Bus bus = new Bus();
    private int year = 2018;
    private Date birthday;
    private boolean lab0 = false, lab1 = false, lab2 = false, lab3 = false, lab4 = false, lab5 = false, lab6 = false;
    private boolean text0 = false, text1 = false, text2 = false, text3 = false, text4 = false, text5 = false, text6 = false;

    public AdminControler() {
        lab0 = false;
        lab1 = false;
        lab2 = false;
        lab3 = false;
        lab4 = false;
        lab5 = false;
        lab6 = false;
        text0 = false;
        text1 = false;
        text2 = false;
        text3 = false;
        text4 = false;
        text5 = false;
        text6 = false;
    }

    public void addDriver() {
        //Calendar today = Calendar.getInstance();
        //today.set(Calendar.HOUR_OF_DAY, 0);
        if (birthday != null) {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session session = sf.openSession();
            Transaction trans = session.beginTransaction();
            java.sql.Date date = new java.sql.Date(birthday.getTime());
            driver.setBirthday(date);
            driver.setExperience(year - driver.getYearBeginning());
            driver.setFree(1);
            session.save(driver);
            session.flush();
            addMessage("Info", "Vozac je uspesno dodat u bazu");
            trans.commit();
            session.close();

            driver = new Driver();
            birthday = null;
        } else {
            addMessage("Greska", "Neispravni format datuma");
            return;
        }
    }

    public void addBus() {
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction trans = session.beginTransaction();

        if(bus.getPic1()!=null){
            bus.setPic1("resources/images/Logo/" + bus.getPic1().toLowerCase());
        }
        if(bus.getPic2()!=null){
            bus.setPic2("resources/images/Logo/" + bus.getPic2().toLowerCase());
        }
        if(bus.getPic3()!=null){
            bus.setPic3("resources/images/Logo/" + bus.getPic3().toLowerCase());
        }
        if(bus.getPic4()!=null){
            bus.setPic4("resources/images/Logo/" + bus.getPic4().toLowerCase());
        }
        if(bus.getPic5()!=null){
            bus.setPic5("resources/images/Logo/" + bus.getPic5().toLowerCase());
        }
        bus.setFree(1);
        
        session.save(bus);
        session.flush();
        addMessage("Info", "Autobus je uspesno dodat u bazu");
        trans.commit();
        session.close();
        
        bus = new Bus();
    }

    public void addLine(){
        
    }
    
    public void ren(int i) {
        switch (i) {
            case 0:
                lab0 = true;
                text0 = true;
                break;
            case 1:
                lab1 = true;
                text1 = true;
                break;
            case 2:
                lab2 = true;
                text2 = true;
                break;
            case 3:
                lab3 = true;
                text3 = true;
                break;
            case 4:
                lab4 = true;
                text4 = true;
                break;
            case 5:
                lab5 = true;
                text5 = true;
                break;
            case 6:
                lab6 = true;
                text6 = true;
                break;
        }
    }

    public String cityLines() {
        return "/cityLinesA.xhtml?faces-redirect=true";
    }

    public void addMessage(String summary, String detail) {
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail);
        FacesContext.getCurrentInstance().addMessage(null, message);
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public boolean isLab0() {
        return lab0;
    }

    public void setLab0(boolean lab0) {
        this.lab0 = lab0;
    }

    public boolean isLab1() {
        return lab1;
    }

    public void setLab1(boolean lab1) {
        this.lab1 = lab1;
    }

    public boolean isLab2() {
        return lab2;
    }

    public void setLab2(boolean lab2) {
        this.lab2 = lab2;
    }

    public boolean isText0() {
        return text0;
    }

    public void setText0(boolean text0) {
        this.text0 = text0;
    }

    public boolean isText1() {
        return text1;
    }

    public void setText1(boolean text1) {
        this.text1 = text1;
    }

    public boolean isText2() {
        return text2;
    }

    public void setText2(boolean text2) {
        this.text2 = text2;
    }

    public boolean isLab3() {
        return lab3;
    }

    public void setLab3(boolean lab3) {
        this.lab3 = lab3;
    }

    public boolean isLab4() {
        return lab4;
    }

    public void setLab4(boolean lab4) {
        this.lab4 = lab4;
    }

    public boolean isLab5() {
        return lab5;
    }

    public void setLab5(boolean lab5) {
        this.lab5 = lab5;
    }

    public boolean isLab6() {
        return lab6;
    }

    public void setLab6(boolean lab6) {
        this.lab6 = lab6;
    }

    public boolean isText3() {
        return text3;
    }

    public void setText3(boolean text3) {
        this.text3 = text3;
    }

    public boolean isText4() {
        return text4;
    }

    public void setText4(boolean text4) {
        this.text4 = text4;
    }

    public boolean isText5() {
        return text5;
    }

    public void setText5(boolean text5) {
        this.text5 = text5;
    }

    public boolean isText6() {
        return text6;
    }

    public void setText6(boolean text6) {
        this.text6 = text6;
    }

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }
}
