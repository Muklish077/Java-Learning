package bank;

class Account{
   public String name ;
   protected String email ;
   private String password ;
        public void Details(){
        System.out.println("Name :" +this.name + "\n" + "Email :" + this.email);
        System.out.println("password :" + this.password);
    }
        public void setPassword(String pass){
            this.password = pass;
        }
        public String getPassword(){
            return this.password;
        }
}
public class Bank {
    public static void main (String args[]){
        Account a1 = new Account();
        a1.name = "MuklishR";
        a1.email ="abcd@gmail.com";
        a1.setPassword("acbd");
        a1.Details();
    }
}
