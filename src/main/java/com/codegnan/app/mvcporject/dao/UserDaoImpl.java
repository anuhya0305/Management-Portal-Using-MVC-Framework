package com.codegnan.app.mvcporject.dao;

import com.codegnan.app.mvcporject.dto.CredentialsDto;
import com.codegnan.app.mvcporject.dto.UserDto;
import com.codegnan.app.mvcporject.entity.Credentials;
import com.codegnan.app.mvcporject.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {
    @Override
    public boolean save(UserDto userDto, CredentialsDto credentialsDto) {
        boolean isSaved = false;

        Credentials credentials = new Credentials(credentialsDto.getUsername(), credentialsDto.getLoginPassword());
        User user = new User(userDto.getFirstName(), userDto.getLastName());
        user.setCredentials(credentials);

        SessionFactory sessionFactory = DatabaseUtility.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        session.save(user);

        transaction.commit();
        isSaved = true;

        session.close();

        return isSaved;
    }

    @Override
    public boolean deleteByUserId(int userId) {
        boolean isDeleted = false;

        Session session = DatabaseUtility.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        User user = session.get(User.class, userId);
        if (user != null) {
            session.delete(user);

            transaction.commit();
            isDeleted = true;
        }

        session.close();

        return isDeleted;
    }

    @Override
    public boolean updateLoginPasswordByUserId(int userId, String newLoginPassword) {
        boolean isUpdated = false;

        Session session = DatabaseUtility.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        User user = session.get(User.class, userId);
        if (user != null) {
            Credentials credentials = user.getCredentials();
            credentials.setLoginPassword(newLoginPassword);

            user.setCredentials(credentials);

            session.merge(user);

            transaction.commit();
            isUpdated = true;
        }

        session.close();

        return isUpdated;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> usersList = new ArrayList<>();

        Session session = DatabaseUtility.getSessionFactory().openSession();

        String hql = "FROM User";
        Query query = session.createQuery(hql);

       usersList.addAll(query.list());

        return usersList;
    }

    @Override
    public User findByUsernameAndLoginPassword(String username, String loginPassword) {
        User user = null;

        Session session = DatabaseUtility.getSessionFactory().openSession();

        String hql = "FROM User u WHERE u.credentials.username = :usr AND u.credentials.loginPassword = :lpass";
        Query query = session.createQuery(hql);
        query.setParameter("usr", username);
        query.setParameter("lpass", loginPassword);

        List<User> usersList = query.list();

        if (usersList != null && usersList.size() > 0) {
            user = usersList.get(0);
        }

        session.close();

        return user;
    }
}