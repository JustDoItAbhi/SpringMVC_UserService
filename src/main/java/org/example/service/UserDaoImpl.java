package org.example.service;

import jakarta.transaction.Transactional;
import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;
import org.example.entity.User;
import org.example.mappers.UserMappers;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class UserDaoImpl implements iUserDao{
    @Autowired
    private SessionFactory sessionFactory;

    public Session getCurrentSession(){
        return sessionFactory.getCurrentSession();
    }
    @Transactional
    @Override
    public UserResponseDto createUse(UserRequestDto dto) {
        try {
            User user = UserMappers.fromRequestDto(dto);
            getCurrentSession().persist(user);
            getCurrentSession().flush();
            return UserMappers.fromEntity(user);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("USER NOT SAVED "+e.getMessage());
        }
    }


    @Override
    @Transactional
    public UserResponseDto getById(int id) {

           User user = sessionFactory.getCurrentSession().get(User.class, id);
           if (user != null) {
               UserResponseDto dto = UserMappers.fromEntity(user);
               return dto;
           }else {
               throw new RuntimeException("USER NOT SAVED ");
           }
    }

    @Override
    @Transactional
    public List<UserResponseDto> getAll() {
        Query<User>list =sessionFactory.getCurrentSession().createQuery("from User",User.class);
       List<User>users= list.getResultList();
       List<UserResponseDto>responseDtos=new ArrayList<>();
       for(User user:users){
           UserResponseDto dto= UserMappers.fromEntity(user);
           responseDtos.add(dto);
       }
        return responseDtos;
    }

    @Override
    @Transactional
    public boolean deleteUser(int id) {
        try {
            User user = sessionFactory.getCurrentSession().get(User.class, id);
            if (user != null) {
                sessionFactory.getCurrentSession().remove(user);
                return true;
            }else {
                return false;
            }
        }catch (Exception e){
            e.printStackTrace();
           throw new RuntimeException ("USER NOT EXSISTS "+e.getMessage());
        }
    }
@Transactional
    @Override
    public UserResponseDto updteUser(int id, UserRequestDto dto) {
        try {
            User user = sessionFactory.getCurrentSession().get(User.class, id);
            if (user != null) {
                user.setUserEmail(dto.getEmail());
                user.setUserName(dto.getName());
                user.setUserPassword(dto.getPassword());
                sessionFactory.getCurrentSession().merge(user);
                return UserMappers.fromEntity(user);
            }else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("USER NOT EXSISTS "+e.getMessage());
        }
    }


}
