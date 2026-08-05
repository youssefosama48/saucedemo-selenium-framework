package utils;

import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class JsonReader {
    private final String TEST_DATA_PATH = "src/main/resources/testData/";
    String jsonReader;
    String jsonFileName;

    public JsonReader(String jsonFileName) {
        this.jsonFileName = jsonFileName;

        try {
            JSONObject dataobject = (JSONObject) new JSONParser().parse(new FileReader(TEST_DATA_PATH + jsonFileName + ".json"));
            jsonReader = dataobject.toJSONString();
        }
        catch (Exception e) {
            System.out.println("Error while reading from json file");
        }
    }

    public <T> T getJsonData(String jsonPath) {
        try {
            return JsonPath.read(jsonReader, jsonPath);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to read JSON path: " + jsonPath +
                            " from file: " + jsonFileName, e);
        }
    }
}
