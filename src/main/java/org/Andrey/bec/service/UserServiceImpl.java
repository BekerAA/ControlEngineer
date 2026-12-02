package org.Andrey.bec.service;

import org.Andrey.bec.dao.UserDao;
import org.Andrey.bec.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService{

    @Autowired
    private UserDao userDao;

    @Override
    @Transactional
    public void save(User user) {
        userDao.save(user);
    }

    @Override
    @Transactional
    public void update(Long id, User newUser) {
        userDao.update(id, newUser);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userDao.delete(id);
    }

    @Override
    public User findById(Long id) {
        return userDao.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userDao.findAll();
    }

    @Override
    public List<User> fidByIdOrAll(Long id) {
        List<User> users;

        if(id != null){
            users = new ArrayList<>();
            users.add(userDao.findById(id));
        } else {
            users = userDao.findAll();
        }

        return users;
    }
}
