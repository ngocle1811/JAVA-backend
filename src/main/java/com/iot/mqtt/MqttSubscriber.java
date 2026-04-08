//đẩy dữ liệu thô từ MQTT sang Service để xử lí
package com.iot.mqtt;

import com.iot.service.DataProcessingService;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttSubscriber implements MqttCallback {
    private MqttClient client;
    private DataProcessingService dataService;

    public MqttSubscriber(String brokerUrl, DataProcessingService dataService){
        this.dataService = dataService;
        try{
            client = new MqttClient(brokerUrl, "BackendSubscriber");
            client.setCallback(this);   //khai báo class này hứng sự kiện
            client.connect();
            client.subscribe("home/sensors");
            System.out.println("Đã kết nối và subscribe topic home/sensors");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @Override
    public void connectionLost (Throwable cause){
        System.out.println("Mất kêt nối tới MQTT Broker");

        if (cause != null){
            System.out.println("Nguyên nhân đứt kết nối: " + cause.getMessage());
            cause.printStackTrace();
        }
    }
    @Override
    public void messageArrived (String topic, MqttMessage message){
        //Hàm này tự động chạy khi ESP32 publish lên topic "home/sensors"
        String payload = new String(message.getPayload());
        System.out.println("Nhận được từ " + topic + ": " + payload);   //payload :nội dung chuỗi dữ liệu thực

        //Đẩy chuỗi JSON thô vào dataprocessing

    }
    @Override
    public void deliveryComplete (IMqttDeliveryToken token){
        //để kiểm tra xem message publish đã đến broker chưa
    }
}
