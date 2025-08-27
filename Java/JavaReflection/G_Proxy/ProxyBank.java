package JavaReflection.G_Proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

class LoggingHandler implements InvocationHandler{
    private Object target;

    LoggingHandler(Object target){
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("LOG: Method " + method.getName()+ " called with "+args[0]);
        return method.invoke(target,args);
    }
}
public class ProxyBank {
    public static void main(String[] args) {
        Bank KolkataBank = new CanadaBank();
        Bank proxyBank = (Bank) Proxy.newProxyInstance(
                Bank.class.getClassLoader(),
                new Class[]{Bank.class},
                new LoggingHandler(KolkataBank)
        );
        proxyBank.deposit(50000);
    }

}
