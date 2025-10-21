package iotstar.vn.dao;

import iotstar.vn.entity.User;

public interface IUserDao {
    void insert(User user);
    User findById(String username);
}
