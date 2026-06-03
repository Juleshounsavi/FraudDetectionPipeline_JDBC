package com.frauddetection.dao;
import com.frauddetection.model.*;
import java.util.*;

public interface IAlertDAO {
    void save(Alert alert);
    List<Alert> findAll();

}
