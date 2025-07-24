import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import org.apache.commons.lang3.StringUtils;

//用于JAVA 1.8以下
public class ObjectUtil {
    // 使用ThreadLocal确保SimpleDateFormat的线程安全
    private static final ThreadLocal<SimpleDateFormat> FULL_DATE_FORMAT = ThreadLocal.withInitial(() -> 
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT = ThreadLocal.withInitial(() -> 
        new SimpleDateFormat("yyyy-MM-dd"));

    /**
     * 清理当前线程的ThreadLocal资源
     */
    public static void clearThreadLocals() {
        FULL_DATE_FORMAT.remove();
        DATE_FORMAT.remove();
    }

    public static String getString(Object obj) {
        String exceptionStr = " ";
        String str = "";
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    str = String.valueOf(obj);
                } else if (obj instanceof String[]) {
                    String[] tmp = (String[]) obj;
                    if (tmp.length > 0 && tmp[0] != null) {
                        str = tmp[0];
                    }
                } else if (obj instanceof Date) {
                    Date d = (Date) obj;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(d);
                    int hour = calendar.get(Calendar.HOUR_OF_DAY);
                    int minute = calendar.get(Calendar.MINUTE);
                    int seconds = calendar.get(Calendar.SECOND);
                    
                    try {
                        SimpleDateFormat formatter = (hour == 0 && minute == 0 && seconds == 0) 
                            ? DATE_FORMAT.get() 
                            : FULL_DATE_FORMAT.get();
                        str = formatter.format(d);
                    } finally {
                        // 使用完后清理ThreadLocal
                        DATE_FORMAT.remove();
                        FULL_DATE_FORMAT.remove();
                    }
                } else if (obj instanceof Long) {
                    str = String.valueOf(obj);
                } else {
                    str = String.valueOf(obj);
                }
            } catch (Exception e) {
                // 可以根据需要进行日志记录
                str = "";
            }
        }

        return StringUtils.trim(str).replace(exceptionStr, "");
    }
}