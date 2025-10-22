package beans;

import java.io.Serializable;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "multycitystops")
public class MultyLineStops implements Serializable {

    @Id
    @Column(name = "idline")
    private int id;
    @Column(name = "city")
    private String city;
    @Column(name = "timeDeparture")
    private Date time;
    @Id
    @Column(name = "numStop")
    private int numStop;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public java.util.Date getTime() {
        return new Date(time.getTime());
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public int getNumStop() {
        return numStop;
    }

    public void setNumStop(int numStop) {
        this.numStop = numStop;
    }
    
}
