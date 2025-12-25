package com.emp.util;

public class IdGenerator {
    static int c = 0;
    public String generateEmpid(){
        int temp = ++c;
        return "EMP" + temp;
    }
}
