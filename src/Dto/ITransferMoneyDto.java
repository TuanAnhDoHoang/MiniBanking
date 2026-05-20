package Dto;

public interface ITransferMoneyDto {
    //getters
    String getEmail();
    String getUsername();
    int getAmount();

    //setters
    void setEmail(String newEmail);
    void setUsername(String newUsername);
    void setAmount(int newAmount);
}
