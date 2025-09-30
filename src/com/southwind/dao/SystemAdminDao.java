package com.southwind.dao;

import com.southwind.entity.SystemAdmin;

public interface SystemAdminDao {
    public SystemAdmin findByUsername(String username);
    public Integer save(SystemAdmin systemAdmin);
}
