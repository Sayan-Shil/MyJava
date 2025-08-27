package JavaCore.Generics.WildCard;

import java.util.List;

public class WildCard {

   static List<?> makeListWithWildCard(List<? extends Number> inputList) {
        return inputList;
    }

   static <T extends Number> List<T> makeListWithT(List<T> inputList) {
        return inputList;
    }


    public static void main(String[] args) {

        List<?> list = makeListWithT(List.of(1,2,3,4,5,6));
        List<?> list2 = makeListWithWildCard(List.of(1,2,3,4,5,6));

        list2 = list;
        list = list2;

    }
}
