package com.frauddetection.rules;
import com.frauddetection.config.DBConnection;
import com.frauddetection.dao.*;
import com.frauddetection.model.*;
import java.util.*;
import java.sql.*;

public interface FraudRule {
    List<Alert> check(Connection conn) throws SQLException;
}
