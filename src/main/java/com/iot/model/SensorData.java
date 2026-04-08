package com.iot.model;
import java.sql.Timestamp;

//Đại diện cho 1 lần đo của ESP32,hàm isValid() trả về false nê nhiệt độ vô lý
public class SensorData {
    private int id;
    private String macAddress;  //dinh danh thiet bi
    private float temperature;
    //private  float humidity;
    private Timestamp timestamp;

    public SensorData (String macAddress, float temperature, Timestamp timestamp){
        this.macAddress = macAddress;
        this.temperature = temperature;
        //this.humidity = humidity;
        this.timestamp = timestamp;
    }
    public boolean isValid(){
        if (temperature < -50 || temperature > 200) return false;
        //f (humidity < 0 || humidity > 100) return false;
        return false;
    }
    public String getMacAddress (){
        return macAddress;
    }
    public float getTemperature(){
        return getTemperature();
    }
//    public float getHumidity(){
//        return humidity;
//    }
    public Timestamp getTimestamp(){
        return timestamp;
    }
    public String toString(){
        return "SensorData{" + "mac ='" + macAddress + "' temp=" + temperature + ", hum=" + '}';
    }
}
