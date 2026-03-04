package Homework4_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LightSensor implements Sensor {
    String location;
    LocalDateTime lastupdated;
    double lightlevel;

    public LightSensor(String location, LocalDateTime lastupdated, double lightlevel) {
        this.location = location;
        this.lastupdated = lastupdated;
        this.lightlevel = lightlevel;
    }

    @Override
    public String getSensorType() {
        return "";
    }

    @Override
    public double getReading() {
        return 0;
    }

    @Override
    public String getLocation() {
        return "";
    }

    @Override
    public LocalDateTime getLastUpdated() {
        lastupdated = LocalDateTime.now();
        return lastupdated;
    }

    @Override
    public String performAction() {
        String output = "Light level is too low! Turning on the lights.";
        String output2= "Light is sufficient";
        if(lightlevel<100){
            return output;
        }else{
            return output2;
        }

    }

    @Override
    public String toString(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm a");
        return this.getClass().getSimpleName() + "\nLocation:" + location + "\nLast Updated:" + getLastUpdated().format(f) + "\nLight Level : " + lightlevel + "\nSystem Message:  " +  performAction();
    }
}

