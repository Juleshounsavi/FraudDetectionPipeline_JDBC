package com.frauddetection.service;
import com.frauddetection.model.*;
import com.frauddetection.dao.*;
import com.frauddetection.rules.*;
import com.frauddetection.config.DBConnection;
import java.util.*;
import java.sql.*;

public class FraudDetectionService {
    private List<FraudRule> rules;
    private IAlertDAOImpl alertDAO;

    public FraudDetectionService(List<FraudRule> rules, IAlertDAOImpl alertDAO){
        this.rules = rules;
        this.alertDAO = alertDAO;
    }

    public void run(Connection conn) throws SQLException {
        // pour eviter les doublons dans le fichier .csv: conn.prepareStatement("DELETE FROM alerts").executeUpdate();
        for(FraudRule rule:rules){
            List<Alert> liste = rule.check(conn);
            for(Alert a: liste){
                alertDAO.save(a);
            }
        }
    }


}
