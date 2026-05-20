import Authentication.Account;
import BankManagement.BankManagement;
import Dto.ITransferMoneyDto;
import Dto.InfoDto;
import Dto.SignUpDto;
import Dto.TransferMoneyDto;
import extension.Sha256;

void main(){
//    InfoDto info2 = new SignUpDto("anhdoo1211@gmail.com", "Sinature", "anhdoo#include1100");
//    BankManagement.signup(info2);
//
    InfoDto info = new SignUpDto("anhdoo@gmail.com", "anhdoo", "anhdoo#include1100");
    BankManagement.signin(info);

    if(Account.checkAuthenticated()){
        //transfer to others
//        ITransferMoneyDto transferMoneyDto = new TransferMoneyDto("anhdoo1211@gmail.com", "Sinature", 10);
//        BankManagement.transferMoney(transferMoneyDto);
        //view balance
//        BankManagement.viewBalance();
        //logout
        BankManagement.logout();
    }

    if(Account.checkAuthenticated()){
        IO.println("Logout khong thanh cong");
    }
}