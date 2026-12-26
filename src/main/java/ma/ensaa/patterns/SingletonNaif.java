package ma.ensaa.patterns;

public class SingletonNaif {
    private static SingletonNaif instance;

    private SingletonNaif() {}

    public static SingletonNaif getInstance() {
        if (instance == null) {
            instance = new SingletonNaif();
        }
        return instance;
    }
}
