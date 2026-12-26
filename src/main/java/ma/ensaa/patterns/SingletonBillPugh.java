package ma.ensaa.patterns;

public class SingletonBillPugh {
    private SingletonBillPugh() {}

    private static class SingletonHelper{
        private static final SingletonBillPugh instance = new SingletonBillPugh();

    }
    public static SingletonBillPugh getInstance(){
        return SingletonHelper.instance;
    }
}
