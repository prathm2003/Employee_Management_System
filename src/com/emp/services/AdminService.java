package com.emp.services;

public interface AdminService {
    public boolean Varify_admin();
    public String AddEmp();
    public void ViewAllEmp();
    public void SearchEmp(String id);
    public void UpdateEmpSal(String eid);
    public void DeleteEmp(String emid);
}
