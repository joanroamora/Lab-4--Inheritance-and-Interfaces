package Homework4_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SoundSensor implements Sensor {
    String location;
    LocalDateTime lastupdated;
    double soundlevel;

    public SoundSensor(String location, LocalDateTime lastupdated, double soundlevel) {
        this.location = location;
        this.lastupdated = lastupdated;
        this.soundlevel = soundlevel;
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
        if(soundlevel>70){
            return "Turn ON Noise Cancellation!!!";
        }else{
            return "Sound level is within the normal range.";
        }
    }

    @Override
    public String toString(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm a");
        return this.getClass().getSimpleName() + "\nLocation:" + location + "\nLast Updated:" + getLastUpdated().format(f) + "\nSound Level : " + soundlevel + "\nSystem Message:  " +  performAction();
    }
}
