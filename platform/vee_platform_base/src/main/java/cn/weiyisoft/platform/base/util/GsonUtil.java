package cn.weiyisoft.platform.base.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * @author hong
 * @date 2019/9/22
 */

public class GsonUtil {


    public  static Gson createGson(){
        Gson gson = new GsonBuilder()
                .setDateFormat("yyyy-MM-dd HH:mm:ss")
                .create();

        return gson;
    }
}
