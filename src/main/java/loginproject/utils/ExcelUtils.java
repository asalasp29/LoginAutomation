package loginproject.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ExcelUtils {

    public static List<List<String>> getCSVData(String filename, boolean skipHeader){
        List<List<String>> allData = new ArrayList<>();
        String path = SystemUtils.getFilePath(filename);
        int lineNumber = 0;

        try (Scanner scanner = new Scanner(new File(path))){
            if (skipHeader && scanner.hasNextLine()){
              scanner.nextLine();
              lineNumber++;
            }
            while (scanner.hasNextLine()){
                String line = scanner.nextLine().trim();
                lineNumber++;
                if (line.isEmpty()){
                    System.out.println("System ignores empty line: " + lineNumber);
                    continue;
                }
                List <String> row = Arrays.asList(line.split(",", -1));
                if(row.size() <2){
                    System.out.println("System ignores invalid line: " + lineNumber);
                    continue;
                }
                allData.add(row);
            }
        }catch (Exception e){
            System.out.println("Error, the file cannot be found: " + e);
        }
        return allData;
    }

    public static List<List<String>> getBufferReader(String filename, boolean skipHeader){
        List<List<String>> allData = new ArrayList<>();
        String getPath = SystemUtils.getFilePath(filename);

        try (BufferedReader bufferReaderData = new BufferedReader(new FileReader(getPath))){
            String line;

            if(skipHeader){
                bufferReaderData.readLine();
            }
            while ((line = bufferReaderData.readLine())!= null){
                List<String> row = Arrays.asList(line.split(","));
                allData.add(row);
            }
        } catch (IOException e){
            throw new RuntimeException("Error, the file cannot be found: " + e);
        }
        return allData;
    }
}


