package com.rest.webservices.restful_webservices.user;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserDaoService {
    private static List<User> users = new ArrayList<>();

    private static int userCount = 0;

    static{
        users.add(new User(++userCount,"Abhinay", LocalDate.now().minusYears(40)));
        users.add(new User(++userCount,"Sid", LocalDate.now().minusYears(35)));
        users.add(new User(++userCount,"Saket", LocalDate.now().minusYears(30)));
    }
    
    List<User> findAll(){
        return users;
    }

    public List<User> getUser(Integer id) {
        return users.stream().filter(obj -> obj.getId().equals(id)).toList();
    }

    public User createAndSaveUser(User user){
        user.setId(++userCount);
        users.add(user);
        return user;
    }
}
