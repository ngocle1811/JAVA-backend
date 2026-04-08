package com.iot.repository;
import com.iot.model.SensorData;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public interface ISensorDataRepository {
    boolean save (SensorData data);     //lưu dữ liệu thành công thì trả về true
    List<SensorData> getRecentData (String mac, int limit); //(địa chỉ mac thiết bị, số lượng bản ghi muốn lấy)
}

