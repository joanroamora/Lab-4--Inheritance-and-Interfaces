package Homework4_2;

import Homework4_1.Product;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SensorTest {
    static void main(String[] args) {
        Sensor sensor1 = new TemparatureSensor("Living Room", LocalDateTime.of(2026,03,02,15,55,00), 23.5);
        Sensor sensor2 = new LightSensor("Garden", LocalDateTime.of(2026,03,02,15,55,00), 80.0);
        Sensor sensor3 = new SoundSensor("Bedroom", LocalDateTime.of(2026,03,02,15,55,00) , 65.0);
        Sensor sensor4 = new TemparatureSensor("Restroom", LocalDateTime.of(2026,03,02,15,55,00), 65.8);
        Sensor sensor5 = new LightSensor("Kitchen", LocalDateTime.of(2026,03,02,15,55,00), 12.12);

        Sensor[] srArr = {sensor1,sensor2,sensor3,sensor4,sensor5};

        for (Sensor a: srArr){
            DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm a");
            System.out.println(a.toString() + "\n");
        }
    }
}
