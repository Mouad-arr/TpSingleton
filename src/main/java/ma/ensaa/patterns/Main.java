package ma.ensaa.patterns;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Set<String> hashcodes = ConcurrentHashMap.newKeySet();

        int n = 1000;
        List<Thread> threads = new ArrayList<>();

        long startTime = System.currentTimeMillis();
        for(int i=0;i<n;i++){
            threads.add(
                Thread.ofVirtual()
                .name("Thread-"+i)
                .start(()->{
                        //SingletonNaif singletonNaif = SingletonNaif.getInstance();
                        //String hashcode = singletonNaif.toString();
                        // SingletonEager singletonEager = SingletonEager.getInstance();
                        // String hashcode = singletonEager.toString();
                        //SingletonSynchronized singletonSynchronized = SingletonSynchronized.getInstance();
                        //String hashcode = singletonSynchronized.toString();
                        //SingletonDCL singletonDCL = SingletonDCL.getInstance();
                        //String hashcode = singletonDCL.toString();
                        SingletonBillPugh singletonBillPugh = SingletonBillPugh.getInstance();
                        String hashcode = singletonBillPugh.toString();
                        hashcodes.add(hashcode);
                    })
            );
        }
        for (Thread t : threads) {
            t.join();
        }
        System.out.println("Time taken :"+ (System.currentTimeMillis()-startTime) + " ms");
        System.out.println("Number of unique instances : "+hashcodes.size());
    }
}
