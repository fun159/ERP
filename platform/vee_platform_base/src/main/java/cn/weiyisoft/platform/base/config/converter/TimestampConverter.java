package cn.weiyisoft.platform.base.config.converter;


import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class TimestampConverter implements Converter<String, Timestamp> {

    private static String [] pattern = {"yyyy-MM-dd HH:mm:ss","yyyy-MM-dd"};

    @Override
    public Timestamp convert(String s) {

        for (int i=0;i<pattern.length;i++){
            try {
                Date date = new SimpleDateFormat(pattern[i]).parse(s);
                return new Timestamp(date.getTime());
            } catch (Throwable e) {
                continue;
            }
        }
        return null;
    }



}
