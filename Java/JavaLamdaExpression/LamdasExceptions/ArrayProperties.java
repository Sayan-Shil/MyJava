package JavaCore.LamdaExpression.LamdasExceptions;

public interface ArrayProperties {
    int test(int[] n) throws NoElementInArrayException;
}

class NoElementInArrayException extends Exception {
    NoElementInArrayException(){
        super("Oops !! No Elements in the Array !! Please try to add elements and retry !!");
    }
}



class Array {


    public static void main(String[] args) throws NoElementInArrayException {
        int[] num = new int[]{1,2,3,4,5,6,7,8};
        int[] nul = {};
        ArrayProperties sum = n -> {
            if(n.length==0) throw new NoElementInArrayException();
            int result = 0;
            for (int i = 0; i < n.length; i++) {
                result+= n[i];
            }
            return result;
        };

        System.out.println(sum.test(nul));


    }
}
