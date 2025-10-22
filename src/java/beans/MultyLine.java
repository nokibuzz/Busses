package beans;

import java.io.Serializable;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "multicity")
public class MultyLine implements Serializable {

    @Id
    @Column(name = "idmultycity")
    private int id;
    @Column(name = "timeDeparture")
    private Date fromTime;
    @Column(name = "timeArrival")
    private Date toTime;
    @Column(name = "placeDeparture")
    private String departure;
    @Column(name = "placeArrival")
    private String destination;
    @Column(name = "dateDeparture")
    private Date dateDeparture;
    @Column(name = "idtrans")
    private int idTrans;
    //private String stops;

    public MultyLine() {

    }

    public java.util.Date getFromTime() {
        return new java.util.Date(fromTime.getTime());
    }

    public void setFromTime(Date fromTime) {
        this.fromTime = fromTime;
    }

    public java.util.Date getToTime() {
        return new java.util.Date(toTime.getTime());
    }

    public void setToTime(Date toTime) {
        this.toTime = toTime;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public java.util.Date getDateDeparture() {
        return new java.util.Date(dateDeparture.getTime());
    }

    public void setDateDeparture(Date dateDeparture) {
        this.dateDeparture = dateDeparture;
    }

    public int getIdTrans() {
        return idTrans;
    }

    public void setIdTrans(int idTrans) {
        this.idTrans = idTrans;
    }

   /* public String getStops() {
        return stops;
    }

    public void setStops(String stops) {
        this.stops = stops;
    }
    */
}
