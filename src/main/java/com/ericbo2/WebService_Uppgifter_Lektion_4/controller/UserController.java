package com.ericbo2.WebService_Uppgifter_Lektion_4.controller;

import com.ericbo2.WebService_Uppgifter_Lektion_4.moduls.CustomUser;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/user/")
public class UserController {

    @RequestMapping("benny")
    public CustomUser getBenny() {
        return new CustomUser(0,"Benny","gud",true);
    }

    @RequestMapping("custom/{username}")
    public CustomUser getCustom(@PathVariable String username) {
        return new CustomUser(10,username,"159",true);
    }

    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(1,"Eric","123",true),
                    new CustomUser(2,"Alva","961",false),
                    new CustomUser(3,"Alva","321",true),
                    new CustomUser(4,"Marie","456",true),
                    new CustomUser(5,"Michael","654",true)
            )
    );
    @DeleteMapping("delete/{username}")
    public CustomUser deleteUser(@PathVariable("username") String username){

        for (CustomUser customUser : userList) {
            if (customUser.username().equals(username)){
                userList.remove(customUser);
                return  customUser;
            }
        }
        return null;
    }
    @RequestMapping("allusers")
    public List<CustomUser> getAllUsers(){
        return userList;
    }
}
