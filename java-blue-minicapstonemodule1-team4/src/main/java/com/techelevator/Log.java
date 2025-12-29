package com.techelevator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Log {
    private static String directoryName = "data;";
    private static String fileName = "log.txt";
    private static File logDirectory = new File(directoryName);
    private static File logFile = new File(logDirectory, fileName);



    public static void writeLog(String reason){
        if(!logDirectory.exists()){
            logDirectory.mkdir();
        }
        try(FileOutputStream outputStream = new FileOutputStream(logFile, true); PrintWriter pw = new PrintWriter(outputStream)){
            String dateTimeForOutput = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm:ss a"));
            pw.println(dateTimeForOutput + " -- "+ reason);
        }catch (Exception e){

        }
    }
    //need to log everytime someone's purchases something
}
