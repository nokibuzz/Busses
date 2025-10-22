package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Multy implements Serializable{

    private int id;
    private Date timeFrom;
    private Date timeTo;
    private Date date;
    private String startPlace;
    private String endPlace;
    private Trans trans;
    private ArrayList<MultyLineStops> stops = new ArrayList<MultyLineStops>();
    private ArrayList<String> cities = new ArrayList<String>();

    public Multy() {

    }

    public Multy(int id, Date timeFrom, Date timeTo, Date date, String startPlace, String endPlace) {
        this.id = id;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
        this.date = date;
        this.startPlace = startPlace;
        this.endPlace = endPlace;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getStartPlace() {
        return startPlace;
    }

    public void setStartPlace(String startPlace) {
        this.startPlace = startPlace;
    }

    public String getEndPlace() {
        return endPlace;
    }

    public void setEndPlace(String endPlace) {
        this.endPlace = endPlace;
    }

    public Trans getTrans() {
        return trans;
    }

    public void setTrans(Trans trans) {
        this.trans = trans;
    }

    public ArrayList<MultyLineStops> getStops() {
        return stops;
    }

    public void setStops(ArrayList<MultyLineStops> stops) {
        this.stops = stops;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public ArrayList<String> getCities() {
        return cities;
    }

    public void setCities(ArrayList<String> cities) {
        this.cities = cities;
    }

}
