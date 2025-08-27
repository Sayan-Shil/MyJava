package JavaCore.Generics.BoundedWildCard.Dimension;

public class Dimension<T extends OneD> {
    public T[] dms;

   public Dimension(T[] dms){
        this.dms = dms;
    }

}
