package JavaCore.Generics.GenericConstructor;

public class Vault {
    String prKey = "61Sayan";
    String pbKey;
    boolean isPassKey = false;

    public <T extends Password> Vault(T pass){
        isPassKey = true;
        pbKey = pass.pass;
    }

    public Vault(String pass){
        pbKey = pass;
    }

    public void getGoldReward(){
        if(!prKey.equals(pbKey) || !isPassKey){
            System.out.println("No gold !!");
        }
        else{
            System.out.println("Got Gold");
        }
    }
}
