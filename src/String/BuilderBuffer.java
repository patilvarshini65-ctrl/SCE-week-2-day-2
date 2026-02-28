package String;

public class BuilderBuffer {
    static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("Placement");
        for (int i = 0; i < 10000000; i++) {
            sbf.append("Trainig");
        }
        System.out.println("Time taken by String buffer:" + (System.currentTimeMillis() - startTime) + "ms");
        startTime = System.currentTimeMillis();
        StringBuilder sb1 = new StringBuilder("Placement");
        for (int i = 0; i < 10000000; i++) {
            sb1.append("Training");
        }
        System.out.println("Time taken by string builder:" + (System.currentTimeMillis() - startTime) + "ms");
    }
}



