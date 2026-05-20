package Dto;

public class TransferMoneyDto implements ITransferMoneyDto {
    String email;
    String username;
    int amount;

    public TransferMoneyDto(String email, String username, int amount){
        this.email = email;
        this.username = username;
        this.amount = amount;
    }
    @Override
    public String getEmail() {
        return this.email;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public int getAmount() {
        return this.amount;
    }

    @Override
    public void setEmail(String newEmail) {
        this.email = newEmail;
    }

    @Override
    public void setUsername(String newUsername) {
        this.username = newUsername;
    }

    @Override
    public void setAmount(int newAmount) {
        this.amount = newAmount;
    }
}
