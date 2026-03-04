package Homework4_2;

/*getSensorType() – Return the name of the Sensor
o getReading() – Return the sensor data in double
o getLocation() – Return the Home location where sensor deployed. [ Garden,
Kitchen, etc.,]
o getLastUpdated() – Return the system current time.
o String performAction(); - Return the action taken based on the Sensor alert*/

import java.time.LocalDateTime;

public interface Sensor {

    String getSensorType();

    double getReading();

    String getLocation();

    LocalDateTime getLastUpdated();

    String performAction();
}
