package iotstar.vn.service.impl;

import iotstar.vn.dao.IUserDao;
import iotstar.vn.dao.impl.UserDaoImpl;
import iotstar.vn.entity.User;
import iotstar.vn.service.IUserService;

public class UserServiceImpl implements IUserService {

    IUserDao userDao = new UserDaoImpl();

    @Override
    public void insert(User user) {
        userDao.insert(user);
    }

    @Override
    public User findById(String username) {
        return userDao.findById(username);
    }
}
