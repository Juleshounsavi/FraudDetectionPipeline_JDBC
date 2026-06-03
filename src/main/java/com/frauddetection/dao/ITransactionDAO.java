package com.frauddetection.dao;
import com.frauddetection.model.*;
import java.util.*;


public interface ITransactionDAO {
    List<Transaction> findAll();
    List<Transaction> findByAccountId(int accountId);
}
