package com.iot.ai;
import com.iot.model.SensorData;
import java.util.List;

public interface IAiAnalyzer {
    //đầu vào là mảng dữ liệu đầu ra là kết quả (SAFE/HIGH_RISK)
    public String analyzerRisk(List<SensorData> data);
}
