package com.iot.service;

import com.iot.model.SensorData;
import com.iot.repository.ISensorDataRepository;
import com.google.gson.Gson;
import java.sql.Timestamp;

public class DataProcessingService {
    private ISensorDataRepository repo;
    private AlertService alertService;
    private Gson gson = new Gson();

    public DataProcessingService (ISensorDataRepository repo, AlertService alertService){
        this.repo = repo;
        this.alertService = alertService;
    }

    //Hàm nhận JSON- dữ liệu thô từ Broker
    public void processingIncomingJson (String json){
        try{
            //chuyển JSON thành đối tượng SensorData
            SensorData data = gson.fromJson(json, SensorData.class);
            if (data.getTimestamp() == null){
                data = new SensorData(data.getMacAddress(), data.getTemperature(), data.getTimestamp());
            }
            if (data.isValid()){
                repo.save(data);
                //gọi sang hệ thống cảnh báo
                alertService.checkAndTriggerAlert(data);
            }
            else{
                System.out.println("Dữ liệu không hợp lệ, đã bị xoá: " + data.toString());
            }
        }catch (Exception e){
            System.err.println("Lỗi phân tích JSON: " + json);
        }
    }
}
