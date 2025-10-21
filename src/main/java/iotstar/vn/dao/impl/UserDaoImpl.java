package iotstar.vn.dao.impl;

import iotstar.vn.dao.IUserDao;
import iotstar.vn.entity.User;

public class UserDaoImpl extends AbstractEntityDao<User> implements IUserDao {
    public UserDaoImpl() {
        super(User.class);
    }

    
    @Override
    public User findById(String username) {
        return super.findById(username);
    }
}

