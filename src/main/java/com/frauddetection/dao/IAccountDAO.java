package com.frauddetection.dao;
import com.frauddetection.model.*;
import java.util.*;

public interface IAccountDAO {
    void createCA(CurrentAccount ca);
    void createSA(SavingsAccount sa);
    List<Account> findAll();
    Account findByAccountId(int id);
}
