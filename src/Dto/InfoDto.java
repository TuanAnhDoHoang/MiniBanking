package Dto;

import com.mysql.cj.xdevapi.Schema;
import extension.EmailValidation;

public class InfoDto implements IInfoDto{
    String email;
    String username;
    String password;

    public InfoDto(String email, String username, String password){
        this.email = email;
        this.username = username;
        this.password = password;
    }

    //getters
    public String getEmail(){
        return this.email;
    }
    public String getUsername(){
        return this.username;
    }
    public String getPassword(){
        return this.password;
    }

    //setters
    public void setEmail(String newEmail){
        this.email = newEmail;
    }
    public void setUsername(String newUsername){
        this.username = newUsername;
    }
    public void setPassword(String newPassword){
        this.password = newPassword;
    }
}


