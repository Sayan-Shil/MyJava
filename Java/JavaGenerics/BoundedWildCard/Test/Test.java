package JavaCore.Generics.BoundedWildCard.Test;

import JavaCore.Generics.BoundedWildCard.Dimension.*;

public class Test {

    public static void showX(Dimension<?> dm){
        for (int i = 0; i < dm.dms.length; i++) {
            System.out.println("X is " +dm.dms[i].x);
        }
    }
    public static void showY(Dimension<? extends TwoD> dm){
        for (int i = 0; i < dm.dms.length; i++) {
            System.out.println("Y is " +dm.dms[i].y);
        }
    }
    public static void showZ(Dimension<? extends ThreeD> dm){
        for (int i = 0; i < dm.dms.length; i++) {
            System.out.println("Z is " +dm.dms[i].z);
        }
    }

    public static void main(String[] args) {
       OneD o1 = new OneD(4);
       OneD o2 = new OneD(5);
       OneD o3 = new OneD(6);
       OneD o4 = new OneD(7);

       OneD[] od = {o1,o2,o3,o4};


        TwoD t1 = new TwoD(4,3);
        TwoD t2 = new TwoD(5,4);
        TwoD t3 = new TwoD(6,6);
        TwoD t4 = new TwoD(7,6);

        TwoD[] td = {t1,t2,t3,t4};

        ThreeD th1 = new ThreeD(4,3,7);
        ThreeD th2 = new ThreeD(5,3,2);
        ThreeD th3 = new ThreeD(6,4,2);
        ThreeD th4 = new ThreeD(7,2,4);

        ThreeD[] thd = {th1,th2,th3,th4};

        FourD f1 = new FourD(4,3,2,6);
        FourD f2 = new FourD(5,4,6,8);
        FourD f3 = new FourD(6,3,4,9);
        FourD f4 = new FourD(7,1,6,5);

        FourD[] fd = {f1,f2,f3,f4};

        Dimension<OneD> OD = new Dimension<>(od);
        Dimension<TwoD> TD = new Dimension<>(td);
        Dimension<ThreeD> THD = new Dimension<>(thd);
        Dimension<FourD> FD = new Dimension<>(fd);

        showX(OD);
        showX(TD);
        showX(THD);
        showX(FD);

       // showY(OD);
        showY(TD);
        showY(THD);
        showY(FD);

       // showZ(OD);
       // showZ(TD);
        showZ(THD);
        showZ(FD);




    }
}
