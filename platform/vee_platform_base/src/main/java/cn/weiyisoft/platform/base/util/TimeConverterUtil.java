package cn.weiyisoft.platform.base.util;

public class TimeConverterUtil {
    public static String secondToTime(long time) {
        String timeStr = null;
        long hour = 0;
        long minute = 0;
        long second = 0;
        if (time <= 0) {
            return "0秒";
        } else {
            minute = time / 60;
            if (minute < 60) {
                second = time % 60;
                if(minute <=0) {
                    timeStr = unitFormat(second) +"秒";
                }else {

                    if(second>0) {
                        timeStr = unitFormat(minute) + "分" + unitFormat(second) + "秒";
                    }else {
                        timeStr = unitFormat(minute) + "分";
                    }
                }

            } else {
                hour = minute / 60;
//                if (hour > 99) {
//                    return "99:59:59";
//                }

                minute = minute % 60;
                second = time - hour * 3600 - minute * 60;
                if(second>0) {
                    timeStr = unitFormat(hour) +"时" + unitFormat(minute) +"分"+ unitFormat(second) + "秒";


                }else{
                    if(minute > 0){
                        timeStr = unitFormat(hour) +"时" + unitFormat(minute) +"分";
                    }else{
                        timeStr = unitFormat(hour) +"时" ;
                    }

                }

            }
        }
        return timeStr;
    }

    public static String unitFormat(long i) {
        String retStr = null;
        if (i >= 0 && i < 10) {
            retStr = "0" + Long.toString(i);
        } else {
            retStr = "" + i;
        }
        return retStr;
    }

    public static void main(String[] args) {
        System.out.println(TimeConverterUtil.secondToTime(0));;
        System.out.println(TimeConverterUtil.secondToTime(60));;
        System.out.println(TimeConverterUtil.secondToTime(61));;
        System.out.println(TimeConverterUtil.secondToTime(600));;
        System.out.println(TimeConverterUtil.secondToTime(601));;
        System.out.println(TimeConverterUtil.secondToTime(1200));;
        System.out.println(TimeConverterUtil.secondToTime(60*60));;
        System.out.println(TimeConverterUtil.secondToTime(1200001));;
        System.out.println(TimeConverterUtil.secondToTime(129900));;
    }
}
