// Name: Jason Awuku Afari
// Student ID: 22433455
// Question 1: Encapsulation

public class WalletTest{
    public static void main(String[] args){
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241442345", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0552342379", "4321");


        System.out.println("Deposits");
        System.out.println("Deposit 2000 (valid): "+ ama.deposit(2000));
        System.out.println("Deposit -50 (invalid):"+ ama.deposit(-50));

        System.out.println("\n Withdrawals");
        System.out.println("Withdraw 500, wrong PIN:"+ama.withdraw(500,"0000"));
        System.out.println("Withdraw 500, correct PIN: "+ama.withdraw(500,"1234"));

        System.out.println("\n Transfers");
        System.out.println("Transfer 300 from Ama to Kofi"+ama.transfer(kofi,300,"1234"));
        System.out.println("Transfer to null: "+ama.transfer(null,100,"1234"));
        System.out.println("Transfer to self: "+ama.transfer(ama,100,"1234"));

        System.out.println("\n Limits");
        System.out.println("Withdraw 1500 (more than balance): "+ama.withdraw(1500,"1234"));
        ama.deposit(10000);
        System.out.println("Withdraw 4500(breaks daily limit): "+ama.withdraw(4500,"1234"));

        System.out.println("\n PIN change");
        System.out.println("Change PIN, wrong old PIN: "+ama.changePin("9999","5678"));
        System.out.println("Change PIN, new PIN too short: "+ama.changePin("1234","56"));
        System.out.println("Change PIN, valid: "+ama.changePin("1234","5678"));
        System.out.println("Withdraw 100 with old PIN: "+ama.withdraw(100,"1234"));
        System.out.println("Withdraw 100 with new PIN: "+ama.withdraw(100,"5678"));

        System.out.println("\n Invalid wallets");
        try{
            new MoMoWallet("Bad Phone", "12345", "1234");
        }catch (IllegalArgumentException e){
            System.out.println("Caught: "+ e.getMessage());
        }

        System.out.println("\n Final state");
        System.out.println(ama+ "| transactions: "+ama.getTransactionCount());
        System.out.println(kofi+"| transactions: "+kofi.getTransactionCount());

    }
}