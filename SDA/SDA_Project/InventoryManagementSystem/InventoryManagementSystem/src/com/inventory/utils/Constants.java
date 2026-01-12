package com.inventory.utils;

public class Constants {
    // Roles
    public static final String ROLE_OWNER = "Owner";
    public static final String ROLE_MANAGER = "Manager";
    public static final String ROLE_EMPLOYEE = "Employee";
    public static final String ROLE_DATA_ENTRY = "Data Entry Operator";
    
    // Product Categories
    public static final String[] CATEGORIES = {
        "Tablets", "Capsules", "Liquid", "Injection", "Supplements", "Other"
    };
    
    // Status
    public static final String STATUS_ACTIVE = "Active";
    public static final String STATUS_INACTIVE = "Inactive";
    
    // Stock Status
    public static final String STOCK_OK = "OK";
    public static final String STOCK_LOW = "Low Stock";
    public static final String STOCK_OUT = "Out of Stock";
}