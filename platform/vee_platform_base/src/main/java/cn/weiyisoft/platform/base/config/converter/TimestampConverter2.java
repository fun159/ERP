package cn.weiyisoft.platform.base.config.converter;


import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

@Component
public class TimestampConverter2 implements Converter<Timestamp, String> {

    private static String [] pattern = {"yyyy-MM-dd HH:mm:ss","yyyy-MM-dd"};


    @Override
    public String convert(Timestamp timestamp) {
        DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return  sdf.format(timestamp);
    }
}
