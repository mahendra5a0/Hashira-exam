import org.json.JSONObject;
import java.util.*;
import java.io.*;
import java.math.BigInteger;

public class PolynomialConstantFinder {

    public static void main(String[] args) throws Exception {
        // Read JSON from stdin
        StringBuilder sb = new StringBuilder();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s;
        while ((s = br.readLine()) != null) sb.append(s);

        JSONObject json = new JSONObject(sb.toString());

        int n = json.getJSONObject("keys").getInt("n");
        int k = json.getJSONObject("keys").getInt("k");

        // Collect the first k roots in sorted key order
        List<BigInteger> roots = new ArrayList<>();
        for (int i = 1; i <= n && roots.size() < k; i++) {
            String key = String.valueOf(i);
            if (json.has(key)) {
                JSONObject obj = json.getJSONObject(key);
                int base = obj.getInt("base");
                String value = obj.getString("value");
                BigInteger root = new BigInteger(value, base);
                roots.add(root);
            }
        }

        // Compute the product of k roots and apply sign for the constant term
        BigInteger c = BigInteger.ONE;
        for (BigInteger root : roots) {
            c = c.multiply(root);
        }
        if ((k - 1) % 2 == 1) c = c.negate();

        System.out.println(c.toString());
    }
}
