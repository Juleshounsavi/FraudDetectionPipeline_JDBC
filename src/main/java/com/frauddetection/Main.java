package com.frauddetection;
import com.frauddetection.model.*;
import com.frauddetection.dao.*;
import com.frauddetection.rules.*;
import com.frauddetection.service.*;
import com.frauddetection.config.DBConnection;
import com.frauddetection.report.ReportExporter;
import java.sql.*;
import java.util.*;


public class Main {

    public static void main(String[] args) throws SQLException {

        try(Connection conn = DBConnection.getConnection()){
            List<FraudRule> rules = new ArrayList<>();
            rules.add(new LargeAmountRule());
            rules.add(new HighFrequencyRule());
            rules.add(new ForeignCountryRule());

            IAlertDAOImpl alertDAO = new IAlertDAOImpl();
            FraudDetectionService service = new FraudDetectionService(rules, alertDAO);
            service.run(conn);
            ReportExporter exporter = new ReportExporter(alertDAO);
            exporter.export("fraud_report.csv");

        } catch(Exception e){
            e.printStackTrace();
        }



    }

}