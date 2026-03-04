package Homework4_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TemparatureSensor implements Sensor {
    String location;
    LocalDateTime lastupdated;
    double temperature;

    public TemparatureSensor(String location, LocalDateTime lastupdated, double temperature) {
        this.location = location;
        this.lastupdated = lastupdated;
        this.temperature = temperature;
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
        if(temperature>30){
            return "Turn ON the AC!!!";
        }else if (temperature < 18){
            return "Turn On the heater!!!";
        }else{
            return "Temperature is in normal range";
        }
    }

    @Override
    public String toString(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm a");
        return this.getClass().getSimpleName() + "\nLocation:" + location + "\nLast Updated:" + getLastUpdated().format(f) + "\nTemperature : " + temperature + "\nSystem Message:  " +  performAction();
    }
}
