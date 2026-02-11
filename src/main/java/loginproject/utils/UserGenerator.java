package loginproject.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserGenerator {

    public String userDateFormatter(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        return "employee" + LocalDateTime.now().format(format);
    }

    public String userCSVDate(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("ddMMyyyy_mmss");
        return LocalDateTime.now().format(format);
    }
}
