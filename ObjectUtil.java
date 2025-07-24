import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import org.apache.commons.lang3.StringUtils;

//用于JAVA 1.8及以上
public class ObjectUtil {
    // DateTimeFormatter 是线程安全的，不需要 ThreadLocal
    private static final DateTimeFormatter FULL_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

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
                    LocalDateTime dateTime = LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault());
                    
                    boolean isDateOnly = dateTime.getHour() == 0 
                            && dateTime.getMinute() == 0 
                            && dateTime.getSecond() == 0;
                    
                    str = dateTime.format(isDateOnly ? DATE_FORMAT : FULL_DATE_FORMAT);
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