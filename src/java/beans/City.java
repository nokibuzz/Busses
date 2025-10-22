package beans;

import java.util.Date;

public class City {

    private int numStop;
    private Date time;
    private String city;

    public City() {
        
    }

    public City(int numStop, Date time, String city) {
        this.numStop = numStop;
        this.time = time;
        this.city = city;
    }

    public int getNumStop() {
        return numStop;
    }

    public void setNumStop(int numStop) {
        this.numStop = numStop;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
    
    
    
}
