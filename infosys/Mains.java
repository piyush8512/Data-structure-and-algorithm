import java.io.*;

public class Mains {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);

        st.nextToken(); int n = (int) st.nval;
        st.nextToken(); long a = (long) st.nval;
        st.nextToken(); long b = (long) st.nval;
        st.nextToken(); long s = (long) st.nval;

        long total = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            total += (long) st.nval;
        }

        long cost;
        if (b >= a * s) {
            // bulk pack is not cheaper per litre
            cost = total * a;
        } else {
            long fullPacks = total / s;
            long remainder = total % s;
            cost = fullPacks * b + Math.min(remainder * a, b);
        }

        System.out.println(cost);
    }
}

