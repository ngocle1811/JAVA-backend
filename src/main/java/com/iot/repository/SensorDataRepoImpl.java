package com.iot.repository;

import com.iot.model.SensorData;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SensorDataRepoImpl implements ISensorDataRepository {
    private String dbUrl = "";
    private String user = "sa";
    private String pass = "your_password";

    @Override
    public boolean save(SensorData data) {
        String sql = "INSERT INTO SensorLogs (macAddress, temperature, log_time) VALUES (?, ?, ?)";

        //kết nối tới SQL server
        try (Connection conn = DriverManager.getConnection(dbUrl, user, pass);
             //PreparedStatement: công cụ biên dịch trước câu lệnh SQL tránh SQL injection
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, data.getMacAddress());
            pstmt.setFloat(2, data.getTemperature());
            //pstmt.setFloat(3, data.getHumidity());
            pstmt.setTimestamp(3, data.getTimestamp());

            return pstmt.executeUpdate() > 0; // Trả về true nếu insert thành công
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public List<SensorData> getRecentData(String mac, int limit){
        List<SensorData> list = new ArrayList<>();
        String sql = "SELECT TOP (?) FROM SensorLogs WHERE macAddress = ? ORDER BY log_time DESC";

        try(Connection conn = DriverManager.getConnection(dbUrl,user, pass);
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1,limit);
            pstmt.setString(2, mac);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new SensorData(rs.getString("macAddress"), rs.getFloat("temperature"), rs.getTimestamp("Log_time")));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return list;
    }
}
