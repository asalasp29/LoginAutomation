package loginproject.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserGenerator {

    public String userDateFormatter(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        System.out.println("employee"+ LocalDateTime.now().format(format));
        return "employee"+ LocalDateTime.now().format(format);

    }
}
