package com.iot.service;

import com.iot.ai.IAiAnalyzer;
import com.iot.model.SensorData;
import com.iot.mqtt.MqttPublisher;
import com.iot.repository.ISensorDataRepository;

import java.util.List;

public class AlertService {
    private IAiAnalyzer aiAnalyzer;
    private ISensorDataRepository repo;
    private MqttPublisher publisher;

    public AlertService(IAiAnalyzer aiAnalyzer, ISensorDataRepository repo){
        this.aiAnalyzer = aiAnalyzer;
        this.repo = repo;
        this.publisher = MqttPublisher.getInstance();
    }
    public void checkAndTriggerAlert (SensorData current){
        //Nếu nhiệt độ > 50 thì mới nhờ model phân tích ảnh
        if (current.getTemperature() > 50.0f){
            System.out.println ("Nhiệt độ cao phát hiện: " + current.getTemperature() + ". Đang phân tích......");

            //Lấy 10 bản ghi gần nhất từ database
            List<SensorData> history = repo.getRecentData(current.getMacAddress(), 10);

            //Gọi AI
            String aiResult = aiAnalyzer.analyzerRisk(history);

            if ("HIGH_RISK".equals(aiResult)){
                System.out.println("Cảnh báo: Nguy cơ cháy cao ! Kích hoạt còi báo động");

            }
        }
    }
    public void triggerManualAlarm (String mac) {
        // Gửi lệnh JSON xuống ESP32
        String payload = "{\"command\":\"alarm_on\", \"mac\":\"" + mac + "\"}";
        publisher.publishCommand("home/devices/commands", payload);
    }
}
