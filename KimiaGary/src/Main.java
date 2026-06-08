import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader(System.in);
        int n = in.nextInt();

        int[] stack = new int[n + 1];
        int top = 0;
        int count = 0;

        stack[top++] = 0;

        for (int i = 0; i < n; i++) {
            int current = in.nextInt();

            while (top > 0 && stack[top - 1] > current) {
                top--;
            }

            if (top == 0 || stack[top - 1] < current) {
                count++;
                stack[top++] = current;
            }
        }

        System.out.print(count);
        System.out.println();
    }
}

class FastReader {
    private InputStream inputStream;
    private byte[] buffer = new byte[65536];
    private int bufferPointer = 0;
    private int bytesRead = 0;

    public FastReader(InputStream is) {
        inputStream = is;
    }

    private int readByte() throws IOException {
        if (bufferPointer == bytesRead) {
            bufferPointer = 0;
            bytesRead = inputStream.read(buffer);
            if (bytesRead == -1) return -1;
        }
        return buffer[bufferPointer++];
    }

    public int nextInt() throws IOException {
        int c = readByte();
        while (c >= 0 && c <= 32) {
            c = readByte();
        }
        if (c == -1) return -1;
        int result = 0;
        while (c > 32) {
            result = result * 10 + (c - '0');
            c = readByte();
        }
        return result;
    }
}