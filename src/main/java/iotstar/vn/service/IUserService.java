package iotstar.vn.service;

import iotstar.vn.entity.User;

public interface IUserService {
    void insert(User user);
    User findById(String username);
}
