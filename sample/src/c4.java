/*
 * Decompiled with CFR 0.2.0 (FabricMC d28b102d).
 */
public class c4 {
    private static /* synthetic */ int a1a;
    private static /* synthetic */ int a1b;

    public static String a23(String string, int n) {
        int n2 = a1b;
        if ((n2 * (n2 + 1) & 1) != 0) {
            throw null;
        }
        char[] cArray = string.toCharArray();
        int n3 = 0xDF5BFFC2 ^ (0x874A795B ^ a1a);
        while (true) {
            if (n3 >= cArray.length) break;
            int n4 = n3++;
            cArray[n4] = (char)(cArray[n4] ^ n);
        }
        return new String(cArray);
    }

    static {
        a1b = 155489405;
        a1a = 1477543577;
    }
}

