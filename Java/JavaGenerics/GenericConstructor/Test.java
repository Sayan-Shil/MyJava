package JavaCore.Generics.GenericConstructor;

public class Test {
    public static void main(String[] args) {
        Password p = new Password(61,"Sayan");
        Password p2 = new Password(62,"Bibek");
        DirectPassword dp = new DirectPassword("61Sayan");
        DirectPassword dp2 = new DirectPassword("62Bibek");
        String str = "61Sayan";
        String str2 = "62Bibek";

        Vault vp= new Vault(p);
        Vault vp2= new Vault(p2);

        Vault vdp= new Vault(dp);
        Vault vdp2= new Vault(dp2);

        Vault vstr= new Vault(str);
        Vault vstr2= new Vault(str2);

        vp.getGoldReward();
        vp2.getGoldReward();
        vdp.getGoldReward();
        vdp2.getGoldReward();
        vstr.getGoldReward();
        vstr2.getGoldReward();
    }
}
