package com.kd.basic.admin.login;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AdminLoginMapper {
	
	AdminLoginVO ad_login(String ad_userid);
}
