package controlers;

import beans.Multy;
import beans.MultyLine;
import beans.MultyLineStops;
import beans.Trans;
import db.HibernateUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.application.FacesMessage;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

@ManagedBean(name = "guestcontroler")
@SessionScoped
public class GuestControler implements Serializable {

    // mozda je u pitanju konverzija datuma
    private Date timeFrom;
    private Date timeTo;
    private Date startDate;
    private String transName;
    private String startPosition;
    private String endPosition;
    private String notmater;
    private ArrayList<Multy> multy = new ArrayList<Multy>();
    private boolean filterBool = false;

    public void searchTheLines() {
        if (startDate == null) {
            addMessage("Greska", "Potrebno je uneti datum polaska");
            return;
        }
        if (startPosition.equals("") && endPosition.equals("")) {
            addMessage("Greska", "Potrebno je uneti ili polaziste ili odrediste");
            return;
        }

        if (!filterBool) {
            initMultyLines();
            filterBool = true;
        }

        ArrayList<Multy> help = new ArrayList<Multy>();

        Calendar today = Calendar.getInstance();
        today.setTime(startDate);
        Calendar tempCal = Calendar.getInstance();
        for (Multy m : multy) {
            tempCal.setTime(m.getDate());
            if (compareDates(today, tempCal)) {
                help.add(m);
            }
        }

        if (!transName.equals("")) {
            for (Multy m : help) {
                if (!m.getTrans().getName().equalsIgnoreCase(transName)) {
                    help.remove(m);
                }
            }
        }

        if (timeFrom != null) {
            Calendar bef = Calendar.getInstance();
            bef.setTime(timeFrom);
            for (Multy m : help) {
                Calendar temp = Calendar.getInstance();
                temp.setTime(m.getTimeFrom());
                if (temp.getTime().before(bef.getTime())) {
                    help.remove(m);
                }
            }
        }

        if (timeTo != null) {
            Calendar aft = Calendar.getInstance();
            aft.setTime(timeTo);
            for (Multy m : help) {
                Calendar temp = Calendar.getInstance();
                temp.setTime(m.getTimeTo());
                if (temp.getTime().after(aft.getTime())) {
                    help.remove(m);
                }
            }
        }

        if (!startPosition.equals("")) {
            for (Multy m : help) {
                if (!m.getStartPlace().equalsIgnoreCase(startPosition)) {
                    boolean rem = true;
                    for (MultyLineStops mls : m.getStops()) {
                        if (mls.getCity().equalsIgnoreCase(startPosition)) {
                            rem = false;
                        }
                    }
                    if (rem) {
                        help.remove(m);
                    }
                }
            }
        }

        if (!endPosition.equals("")) {
            for (Multy m : help) {
                if (!m.getStartPlace().equalsIgnoreCase(endPosition)) {
                    boolean rem = true;
                    for (MultyLineStops mls : m.getStops()) {
                        if (mls.getCity().equalsIgnoreCase(endPosition)) {
                            rem = false;
                        }
                    }
                    if (rem) {
                        help.remove(m);
                    }
                }
            }
        }

        multy = help;
    }

    public boolean compareDates(Calendar c1, Calendar c2) {
        if (c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
                && c1.get(Calendar.MONTH) == c2.get(Calendar.MONTH)
                && c1.get(Calendar.DAY_OF_MONTH) == c2.get(Calendar.DAY_OF_MONTH)) {
            return true;
        }
        return false;
    }

    public void initMultyLines() {
        SessionFactory sessionF = HibernateUtil.getSessionFactory();
        Session session = sessionF.openSession();
        Transaction t = session.beginTransaction();

        ArrayList<MultyLine> lines = new ArrayList<MultyLine>();
        ArrayList<MultyLineStops> stops = new ArrayList<MultyLineStops>();

        String hql = "FROM MultyLine";
        Query q = session.createQuery(hql);
        lines = (ArrayList<MultyLine>) q.list();

        for (MultyLine m : lines) {
            System.out.println(m.getDeparture());
        }

        ArrayList<Trans> trans = new ArrayList<Trans>();
        hql = "FROM Trans";
        q = session.createQuery(hql);
        trans = (ArrayList<Trans>) q.list();

        hql = "FROM MultyLineStops";
        q = session.createQuery(hql);
        stops = (ArrayList<MultyLineStops>) q.list();

        int i = 0;
        for (MultyLine l : lines) {
            multy.add(new Multy(l.getId(), l.getFromTime(), l.getToTime(), l.getDateDeparture(), l.getDeparture(), l.getDestination()));
            for (Trans tr : trans) {
                if (tr.getId() == l.getIdTrans()) {
                    multy.get(i).setTrans(tr);
                }
            }
        }
        
        for(Multy m: multy){
            hql = "SELECT m.city FROM MultyLineStops M"
                    + "WHERE m.id == Multy.id";
            q = session.createQuery(hql);
            m.setCities((ArrayList<String>)q.list());
        }

        t.commit();
        session.close();
    }

    public void addMessage(String summary, String detail) {
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail);
        FacesContext.getCurrentInstance().addMessage(null, message);
    }

    public Date getTimeFrom() {
        return timeFrom;
    }

    public void setTimeFrom(Date timeFrom) {
        this.timeFrom = timeFrom;
    }

    public Date getTimeTo() {
        return timeTo;
    }

    public void setTimeTo(Date timeTo) {
        this.timeTo = timeTo;
    }

    public String getTransName() {
        return transName;
    }

    public void setTransName(String transName) {
        this.transName = transName;
    }

    public String getStartPosition() {
        return startPosition;
    }

    public void setStartPosition(String startPosition) {
        this.startPosition = startPosition;
    }

    public String getEndPosition() {
        return endPosition;
    }

    public void setEndPosition(String endPosition) {
        this.endPosition = endPosition;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public ArrayList<Multy> getMulty() {
        return multy;
    }

    public void setMulty(ArrayList<Multy> multy) {
        this.multy = multy;
    }

    public String getNotmater() {
        return notmater;
    }

    public void setNotmater(String notmater) {
        this.notmater = notmater;
    }

    public boolean isFilterBool() {
        return filterBool;
    }

    public void setFilterBool(boolean filterBool) {
        this.filterBool = filterBool;
    }

}
