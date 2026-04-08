package com.iot.ai;

import com.iot.model.SensorData;
import java.util.List;
import java.net.URI;
import  java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;    //để chuyển Object sang JSON

public class PythonAiClient implements IAiAnalyzer {
    private final String pythonApiUrl = ""; //đường dẫn đến hàm trong Python, hàm này nhận dữ liệu từ Java backend, đưa vào mô hình , trả về kết quả
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    @Override
    public String analyzerRisk (List<SensorData> data){
        try {
            //chuyển mảng SensorData thành chuỗi JSON
            String requestBody = gson.toJson( data);

            //tạo HTTP POST request
            HttpRequest request = HttpRequest.newBuilder()  //thiết lập cấu hình cho 1 gói Request
                    .uri(URI.create(pythonApiUrl)).header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))     //ép chuỗi request vào phần body của gói tin
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        }catch (Exception e){
            e.printStackTrace();
            return "UNKNOWN";
        }
    }
}
