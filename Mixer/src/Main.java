import java.io.*;
import java.util.*;

public class Main {
    static final long MOD1 = 1_000_000_007L;
    static final long MOD2 = 1_000_000_009L;

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(reader.readLine());

        if (!st.hasMoreTokens()) return;

        int n = Integer.parseInt(st.nextToken());
        int p = Integer.parseInt(st.nextToken());

        long mod1Base = power(10, p, MOD1);
        long mod2Base = power(10, p, MOD2);

        String[] rawData = new String[n];
        String line = reader.readLine();
        while (line != null && line.trim().isEmpty()) line = reader.readLine();
        if (line == null) return;

        st = new StringTokenizer(line);

        for (int i = 0; i < n; i++) {
            String s = st.nextToken();
            if (s.length() > p) {
                s = s.substring(s.length() - p);
            }
            rawData[i] = s;
        }

        Map<String, Integer> valToId = new HashMap<>();
        List<String> uniqueList = new ArrayList<>();
        int[] ids = new int[n];

        for (int i = 0; i < n; i++) {
            long h1 = getHash(rawData[i], MOD1);
            long h2 = getHash(rawData[i], MOD2);
            String key = h1 + "_" + h2;

            if (!valToId.containsKey(key)) {
                valToId.put(key, uniqueList.size());
                uniqueList.add(rawData[i]);
            }
            ids[i] = valToId.get(key);
        }

        int uCount = uniqueList.size();

        long[] hashes1 = new long[uCount];
        long[] hashes2 = new long[uCount];

        for (int i = 0; i < uCount; i++) {
            hashes1[i] = getHash(uniqueList.get(i), MOD1);
            hashes2[i] = getHash(uniqueList.get(i), MOD2);
        }

        int[][] suffixCounts = new int[uCount][n + 1];
        for (int u = 0; u < uCount; u++) {
            for (int i = n - 1; i >= 0; i--) {
                suffixCounts[u][i] = suffixCounts[u][i + 1] + (ids[i] == u ? 1 : 0);
            }
        }

        Map<Long, Integer> hashToIdMap = new HashMap<>();
        for (int i = 0; i < uCount; i++) {
            long combined = (hashes1[i] << 32) | hashes2[i];
            hashToIdMap.put(combined, i);
        }

        long validTriplets = 0;

        long t1_h1 = 0, t1_h2 = 0;
        long t2_h1 = mod1Base, t2_h2 = mod2Base;
        long t3_h1 = (2 * mod1Base) % MOD1, t3_h2 = (2 * mod2Base) % MOD2;

        for (int i = 0; i < n; i++) {
            int u = ids[i];
            long u_h1 = hashes1[u];
            long u_h2 = hashes2[u];

            for (int j = i; j < n; j++) {
                int v = ids[j];
                long v_h1 = hashes1[v];
                long v_h2 = hashes2[v];

                long currentSumH1 = (u_h1 + v_h1) % MOD1;
                long currentSumH2 = (u_h2 + v_h2) % MOD2;

                long n1_h1 = (t1_h1 - currentSumH1 + MOD1) % MOD1;
                long n1_h2 = (t1_h2 - currentSumH2 + MOD2) % MOD2;
                Integer id1 = hashToIdMap.get((n1_h1 << 32) | n1_h2);
                if (id1 != null) validTriplets += suffixCounts[id1][j];

                long n2_h1 = (t2_h1 - currentSumH1 + MOD1) % MOD1;
                long n2_h2 = (t2_h2 - currentSumH2 + MOD2) % MOD2;
                Integer id2 = hashToIdMap.get((n2_h1 << 32) | n2_h2);
                if (id2 != null) validTriplets += suffixCounts[id2][j];

                long n3_h1 = (t3_h1 - currentSumH1 + MOD1) % MOD1;
                long n3_h2 = (t3_h2 - currentSumH2 + MOD2) % MOD2;
                Integer id3 = hashToIdMap.get((n3_h1 << 32) | n3_h2);
                if (id3 != null) validTriplets += suffixCounts[id3][j];
            }
        }

        System.out.println(validTriplets);
    }

    private static long power(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }

    private static long getHash(String s, long mod) {
        long h = 0;
        for (int i = 0; i < s.length(); i++) {
            h = (h * 10 + (s.charAt(i) - '0')) % mod;
        }
        return h;
    }
}