package com.frauddetection.report;
import com.frauddetection.model.*;
import com.frauddetection.dao.*;
import com.frauddetection.rules.*;
import com.frauddetection.config.DBConnection;
import java.util.*;
import java.sql.*;
import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.io.IOException;



public class ReportExporter {
    private IAlertDAOImpl alertDAO;
    public ReportExporter(IAlertDAOImpl alertDAO){
        this.alertDAO = alertDAO;
    }

    public void export(String filePath){
        List<Alert> alertes = alertDAO.findAll();
        try(CSVWriter writer = new CSVWriter(new FileWriter(filePath))){
            writer.writeNext(new String[]{"id", "transaction_id", "reason", "timestamp"});
            for(Alert a : alertes){
                writer.writeNext(new String[]{
                        String.valueOf(a.getId()),
                        String.valueOf(a.getTransactionId()),
                        a.getReason(),
                        a.getTimestamp().toString()
                });
            }
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}