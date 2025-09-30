package com.southwind.service;

import com.southwind.dto.SystemAdminDto;
import com.southwind.entity.SystemAdmin;

public interface SystemAdminService {
    public SystemAdminDto login(String username,String password);
    public void register(SystemAdmin systemAdmin);
}
