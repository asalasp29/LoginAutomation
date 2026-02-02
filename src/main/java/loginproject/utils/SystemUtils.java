package loginproject.utils;

public class SystemUtils {

    public static String data_files_path = System.getProperty("user.dir");

    public static String getFilePath(String fileName){
        return  data_files_path + fileName;
    }
}
