package BankManagement;

import Authentication.Account;
import Database.DBConnect;
import Dto.IInfoDto;
import Dto.ITransferMoneyDto;
import extension.EmailValidation;
import extension.Sha256;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.UUID;

public class BankManagement {
    static Connection connection = DBConnect.getConnection();
    public static boolean signup(IInfoDto signupDto){
        if(
                signupDto.getEmail().isEmpty() || signupDto.getEmail() == null || !EmailValidation.checkEmail(signupDto.getEmail()) ||
                signupDto.getUsername().isEmpty() || signupDto.getUsername() == null ||
                signupDto.getPassword().isEmpty() || signupDto.getPassword() == null
        ){
            IO.println("Infomations are required");
            return false;
        }
        try{
            String query = "select username from customer where email = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, signupDto.getEmail());

            //execute
            ResultSet resultSet = ps.executeQuery();
            if(resultSet.next()){
                System.out.println("Account exixted");
                return false;
            }

            String signUpQuery = "INSERT INTO customer(id, email, username, balance, password) VALUES (?,?,?,1000,?)";
            ps = connection.prepareStatement(signUpQuery);

            //generate UUID for account
            UUID accountId = UUID.randomUUID();

            ps.setString(1, accountId.toString());
            ps.setString(2, signupDto.getEmail());
            ps.setString(3, signupDto.getUsername());

            String passHashed = Sha256.hash(signupDto.getPassword());
            if(passHashed == null){
                IO.println("Error creatting Account");
                return false;
            }

            ps.setString(4, passHashed); //Ma hoa sha256

            int rows = ps.executeUpdate();
            if (rows == 1) {
                System.out.println("Account created successfully! You can now login.");
                return true;
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public static boolean signin(IInfoDto signinDto){
        if(
                signinDto.getEmail().isEmpty() || signinDto.getEmail() == null || !EmailValidation.checkEmail(signinDto.getEmail()) ||
                        signinDto.getUsername().isEmpty() || signinDto.getUsername() == null ||
                        signinDto.getPassword().isEmpty() || signinDto.getPassword() == null
        ){
            IO.println("Infomations are required");
            return false;
        }
        try{

            String passHashed = Sha256.hash(signinDto.getPassword());
            if(passHashed == null){
                IO.println("Error signin account");
                return false;
            }

            String query = "select * from customer where email = ? and username = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, signinDto.getEmail());
            ps.setString(2, signinDto.getUsername());

            ResultSet resultSet = ps.executeQuery();
            if(resultSet.next()){
                if(!passHashed.equals(resultSet.getString("password"))){
                    IO.println("Infomation is not match");
                    return false;
                }
                String id = resultSet.getString("id");
                String username = resultSet.getString("username");
                String email = resultSet.getString("email");

                Account.setId(id);
                Account.setUsername(username);
                Account.setEmail(email);

                IO.println(
                        String.format("Dang Nhap Thanh Cong! id: %s | username: %s | pass: %s",
                                id, username, email
                        ));
                return true;
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public static int viewBalance(){
        if(!Account.checkAuthenticated()){
            IO.println("Account is not signin");
            return 0;
        }
        try{
           String query = "select balance from customer where id = ?";
           PreparedStatement ps = connection.prepareStatement(query);
           ps.setString(1, Account.getId());
           ResultSet resultSet = ps.executeQuery();
           if(resultSet.next()){
               int balance = resultSet.getInt("balance");
               IO.println(String.format("Balance of username %s is %d", Account.getUsername(), balance));
               return balance;
           }
           else{
               IO.println("Error checking balance");
               return 0;
           }
        }
        catch (Exception e){
            IO.println("Error checking balance");
            return 0;
        }
    }
    public static boolean transferMoney(ITransferMoneyDto transferMoneyDto){
        if(!Account.checkAuthenticated()){
            IO.println("Account is not signin");
            return false;
        }
        if(
               transferMoneyDto.getEmail().isEmpty() || transferMoneyDto.getEmail() == null || !EmailValidation.checkEmail(transferMoneyDto.getEmail()) ||
               transferMoneyDto.getUsername().isEmpty() || transferMoneyDto.getUsername() == null
        ){
            IO.println("Infomations are required");
            return false;
        }
        try{
            connection.setAutoCommit(false);
            //check balance of this account
            int balance = BankManagement.viewBalance();
            if(balance < transferMoneyDto.getAmount()){
                IO.println("Your balance is not enough to transfer");
                return false;
            }
            int newBalance = balance - transferMoneyDto.getAmount();
            //remove balance from this account
            String query = "update customer set balance = balance - ? where email = ? and username = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, transferMoneyDto.getAmount());
            ps.setString(2, Account.getEmail());
            ps.setString(3, Account.getUsername());
            ps.executeUpdate();

            //add balance to recvAccount
            String credit = "UPDATE customer SET balance = balance + ? WHERE email = ? and username = ?";
            PreparedStatement psCredit = connection.prepareStatement(credit);
            psCredit.setInt(1, transferMoneyDto.getAmount());
            psCredit.setString(2, transferMoneyDto.getEmail());
            psCredit.setString(3, transferMoneyDto.getUsername());
            psCredit.executeUpdate();

            connection.commit();
            return true;
        }
        catch (Exception e){
            IO.println("Error checking balance");
            return false;
        }
    }
    public static boolean logout(){
        Account.setId(null);
        Account.setEmail(null);
        Account.setUsername(null);
        IO.println("Logout thanh cong!");
        return true;
    }
}
