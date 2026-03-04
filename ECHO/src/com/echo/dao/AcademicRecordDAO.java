package com.echo.dao;

import com.echo.bean.AcademicRecord;

public interface AcademicRecordDAO {

    void addRecord(AcademicRecord record);
    void viewRecords();
    AcademicRecord getRecordById(int recordId);
    void updateRecord(AcademicRecord record);
    void deleteRecord(int recordId);
}

