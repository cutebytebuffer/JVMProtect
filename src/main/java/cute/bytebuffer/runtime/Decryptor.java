package cute.bytebuffer.runtime;

public class Decryptor {

    public static String decrypt(String s, int key) {
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) {
            c[i] ^= key;
        }
        return new String(c);
    }

}
