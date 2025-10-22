package beans;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bus")
public class Bus implements Serializable{

    @Id
    @Column(name="idbus")
    private int id;
    @Column(name="mark")
    private String mark;
    @Column(name="model")
    private String model;
    @Column(name="availablesits")
    private int numSits;
    @Column(name="pic1")
    private String pic1 = null;
    @Column(name="pic2")
    private String pic2 = null;
    @Column(name="pic3")
    private String pic3 = null;
    @Column(name="pic4")
    private String pic4 = null;
    @Column(name="pic5")
    private String pic5 = null;
    @Column(name="free")
    private int free;

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getNumSits() {
        return numSits;
    }

    public void setNumSits(int numSits) {
        this.numSits = numSits;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPic1() {
        return pic1;
    }

    public void setPic1(String pic1) {
        this.pic1 = pic1;
    }

    public String getPic2() {
        return pic2;
    }

    public void setPic2(String pic2) {
        this.pic2 = pic2;
    }

    public String getPic3() {
        return pic3;
    }

    public void setPic3(String pic3) {
        this.pic3 = pic3;
    }

    public String getPic4() {
        return pic4;
    }

    public void setPic4(String pic4) {
        this.pic4 = pic4;
    }

    public String getPic5() {
        return pic5;
    }

    public void setPic5(String pic5) {
        this.pic5 = pic5;
    }

    public int getFree() {
        return free;
    }

    public void setFree(int free) {
        this.free = free;
    }

    
}
