package com.iot.mqtt;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttPublisher {
    private static MqttPublisher instance;
    private MqttClient client;  //các đối tượng của thư viện, để kết nối và gửi tin nhắn

    private MqttPublisher (){
        try {
            client = new MqttClient("", "BackendPublisher");
            client.connect();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //hàm static chỉ dùng với biến static, lấy instance
    public static MqttPublisher getInstance(){
        if (instance == null){
            instance = new MqttPublisher();
        }
        return instance;
    }
    //hàm thực hiện chức năng gửi tin đi
    public void publishCommand (String topic, String payload){
        try{
            MqttMessage message = new MqttMessage(payload.getBytes());  //biến chuỗi dữ liệu String thành mảng Bytes
            message.setQos(1);  //đảm bảo gửi ít nhất 1 lần
            client.publish(topic, message);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}