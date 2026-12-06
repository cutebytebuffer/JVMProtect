/*
 * Decompiled with CFR 0.2.0 (FabricMC d28b102d).
 */
import java.awt.EventQueue;
import javax.swing.JFrame;

public class c3 {
    private static /* synthetic */ int a18;
    private static /* synthetic */ int a19;

    public static void main(String[] stringArray) {
        int n = a19;
        if ((n * (n + 1) & 1) != 0) {
            throw null;
        }
        EventQueue.invokeLater(() -> {
            int n = a19;
            if ((n * (n + 1) & 1) != 0) {
                throw null;
            }
            JFrame jFrame = new JFrame(c4.a23("\u6902\u693f\u6930\u693a\u6934", 0x9038E14A ^ (0x4770E9FD ^ a18)));
            jFrame.setDefaultCloseOperation(0x59A9B21F ^ (0x8EE1D3FA ^ a18));
            jFrame.add(new c2());
            jFrame.pack();
            jFrame.setLocationRelativeTo(null);
            jFrame.setResizable((0x11ADC11 ^ (0xD652BDF7 ^ a18)) != 0);
            jFrame.setVisible((0xCA8BC613 ^ (0x1DC3A7F4 ^ a18)) != 0);
        });
    }

    static {
        a19 = 5270014;
        a18 = -683122202;
    }
}

