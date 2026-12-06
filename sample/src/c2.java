/*
 * Decompiled with CFR 0.2.0 (FabricMC d28b102d).
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class c2
extends JPanel
implements ActionListener {
    private static final int a5 = 20;
    private static final int a6 = 30;
    private static final int a7 = 30;
    private static final int a8 = 600;
    private static final int a9 = 600;
    private static final int aa = 110;
    private final Deque<c1> ab = new ArrayDeque<c1>();
    private final Random ac = new Random();
    private final Timer ad;
    private int ae = 0x41BD8C9D ^ (0xAFBB6229 ^ a16);
    private int af = 0xB1702AE7 ^ (0x5F76C452 ^ a16);
    private int a10 = 0xE134C8CF ^ (0xF32267B ^ a16);
    private int a11 = 0x50EB6611 ^ (0xBEED88A4 ^ a16);
    private c1 a12;
    private int a13 = 0x80AE0478 ^ (0x6EA8EACD ^ a16);
    private boolean a14 = 0xF062A243 ^ (0x1E644CF6 ^ a16);
    private boolean a15 = 0x201941AA ^ (0xCE1FAF1F ^ a16);
    private static /* synthetic */ int a16;
    private static /* synthetic */ int a17;

    public c2() {
        this.setPreferredSize(new Dimension(0x93DDFDA5 ^ (0x7DDB1148 ^ a16), 0xC3909F9C ^ (0x2D967371 ^ a16)));
        this.setBackground(new Color(0x33573B3D ^ (0xDD51D59A ^ a16), 0x630BD964 ^ (0x8D0D37C3 ^ a16), 0xD2CE7741 ^ (0x3CC899EC ^ a16)));
        this.setFocusable((0x28512A1 ^ (0xEC83FC15 ^ a16)) != 0);
        this.addKeyListener(new c0(this));
        this.ad = new Timer(0x7239B0E5 ^ (0x9C3F5E3E ^ a16), this);
        this.a1c();
    }

    private void a1c() {
        int n = a17;
        if ((n * (n + 1) & 1) != 0) {
            throw null;
        }
        this.ab.clear();
        int n2 = 0xA5FC2EDD ^ (0x4BFAC067 ^ a16);
        int n3 = 0x15B0CC2A ^ (0xFBB62290 ^ a16);
        this.ab.addFirst(new c1(n2, n3));
        this.ab.addFirst(new c1(n2 + (0x45776A0D ^ (0xAB7184B9 ^ a16)), n3));
        this.ab.addFirst(new c1(n2 + (0xB52A0855 ^ (0x5B2CE6E2 ^ a16)), n3));
        this.ae = 0xE4EEA7BF ^ (0xAE8490B ^ a16);
        this.af = 0x54A54581 ^ (0xBAA3AB34 ^ a16);
        this.a10 = 0x8459E3E9 ^ (0x6A5F0D5D ^ a16);
        this.a11 = 0xF41C8133 ^ (0x1A1A6F86 ^ a16);
        this.a13 = 0x27D33F1A ^ (0xC9D5D1AF ^ a16);
        this.a1d();
        this.a14 = 0x9797DD6C ^ (0x799133D8 ^ a16);
        this.a15 = 0xC74A78B4 ^ (0x294C9601 ^ a16);
    }

    private void a1d() {
        c1 c12;
        int n = a17;
        if ((n * (n + 1) & 1) != 0) {
            throw null;
        }
        do {
            c12 = new c1(this.ac.nextInt(0x37011681 ^ (0xD907F82A ^ a16)), this.ac.nextInt(0x66C5B4F8 ^ (0x88C35A53 ^ a16)));
        } while (this.a1e(c12));
        this.a12 = c12;
    }

    private boolean a1e(c1 c12) {
        block2: {
            int n = a17;
            if ((n * (n + 1) & 1) != 0) {
                throw null;
            }
            Iterator<c1> iterator = this.ab.iterator();
            while (true) {
                if (!iterator.hasNext()) break block2;
                c1 c13 = iterator.next();
                if (c13.a3 != c12.a3) continue;
                if (c13.a4 == c12.a4) break;
            }
            return (0xD67852C8 ^ (0x387EBC7C ^ a16)) != 0;
        }
        return (0x63CF010 ^ (0xE83A1EA5 ^ a16)) != 0;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        block5: {
            block4: {
                int n = a17;
                if ((n * (n + 1) & 1) != 0) {
                    throw null;
                }
                if (!this.a14) break block4;
                if (this.a15) break block5;
            }
            return;
        }
        this.a1f();
        this.repaint();
    }

    /*
     * Unable to fully structure code
     */
    private void a1f() {
        block11: {
            block13: {
                block12: {
                    v0 = c2.a17;
                    if ((v0 * (v0 + 1) & 1) != 0) {
                        throw null;
                    }
                    this.ae = this.a10;
                    this.af = this.a11;
                    var1_1 = this.ab.peekFirst();
                    var2_2 = new c1(var1_1.a3 + this.ae, var1_1.a4 + this.af);
                    if (var2_2.a3 < 0 || var2_2.a3 >= (2045996645 ^ (-1745518386 ^ c2.a16))) break block12;
                    if (var2_2.a4 < 0) break block12;
                    if (var2_2.a4 < (-1447687076 ^ (1202774775 ^ c2.a16))) break block13;
                }
                this.a14 = 426421141 ^ (-143899360 ^ c2.a16);
                this.ad.stop();
                return;
            }
            if (var2_2.a3 != this.a12.a3) ** GOTO lbl-1000
            if (var2_2.a4 == this.a12.a4) {
                v1 = 1226918397 ^ (-1490573495 ^ c2.a16);
            } else lbl-1000:
            // 2 sources

            {
                v1 = -1192892473 ^ (1457719666 ^ c2.a16);
            }
            var3_3 = v1;
            var4_4 = this.ab.peekLast();
            var5_5 = this.ab.iterator();
            while (true) {
                if (!var5_5.hasNext()) break block11;
                var6_6 = var5_5.next();
                if (var6_6.a3 != var2_2.a3) continue;
                if (var6_6.a4 != var2_2.a4) continue;
                if (var3_3 != 0) ** GOTO lbl-1000
                if (var6_6 == var4_4) {
                    v2 = -392657617 ^ (111045531 ^ c2.a16);
                } else lbl-1000:
                // 2 sources

                {
                    v2 = 1482630001 ^ (-1235628604 ^ c2.a16);
                }
                var7_7 = v2;
                if (var7_7 == 0) break;
            }
            this.a14 = -2011971240 ^ (1712664557 ^ c2.a16);
            this.ad.stop();
            return;
        }
        this.ab.addFirst(var2_2);
        if (var3_3 != 0) {
            this.a13 += -69829470 ^ (365990422 ^ c2.a16);
            this.a1d();
        } else {
            this.ab.removeLast();
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        int n = a17;
        if ((n * (n + 1) & 1) != 0) {
            throw null;
        }
        super.paintComponent(graphics);
        graphics.setColor(new Color(0x2B8D1A6C ^ (0xC58BF43F ^ a16), 0x9B41B88D ^ (0x75475668 ^ a16), 0xCB045674 ^ (0x2502B891 ^ a16)));
        graphics.fillRoundRect(this.a12.a3 * (0x3AB8F41B ^ (0xD4BE1ABA ^ a16)) + (0x6A7F9254 ^ (0x84797CE3 ^ a16)), this.a12.a4 * (0xDA3231AD ^ (0x3434DF0C ^ a16)) + (0xDF6AF82 ^ (0xE3F04135 ^ a16)), 0x7DAD4DFB ^ (0x93ABA35E ^ a16), 0xAD61EB22 ^ (0x43670587 ^ a16), 0x1D24890D ^ (0xF32267B0 ^ a16), 0x4CDB2764 ^ (0xA2DDC9D9 ^ a16));
        int n2 = 0xBC9FC2B6 ^ (0x52992C02 ^ a16);
        Iterator<c1> iterator = this.ab.iterator();
        while (iterator.hasNext()) {
            Color color;
            c1 c12 = iterator.next();
            if (n2 != 0) {
                Color color2;
                color = color2;
                color2 = new Color(0xEC5260E6 ^ (0x2548E2B ^ a16), 0x5C091E3D ^ (0xB20FF054 ^ a16), 0x8FCDBCB0 ^ (0x61CB527D ^ a16));
            } else {
                color = new Color(0xFF805A43 ^ (0x1186B4A6 ^ a16), 0x2F44F8D0 ^ (0xC14216CF ^ a16), 0x9EFB9617 ^ (0x70FD78F8 ^ a16));
            }
            graphics.setColor(color);
            graphics.fillRoundRect(c12.a3 * (0xCEBE3580 ^ (0x20B8DB21 ^ a16)) + (0x3E72D3FE ^ (0xD0743D4A ^ a16)), c12.a4 * (0x6E2971D2 ^ (0x802F9F73 ^ a16)) + (0xC1EDEF28 ^ (0x2FEB019C ^ a16)), 0x31A08D62 ^ (0xDFA663C5 ^ a16), 0x61672B49 ^ (0x8F61C5EE ^ a16), 0xD11BC6A4 ^ (0x3F1D2817 ^ a16), 0xDE64F3 ^ (0xEED88A40 ^ a16));
            n2 = 0x709502DC ^ (0x9E93EC69 ^ a16);
        }
        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font(c4.a23("\uad0c\uad3e\uad31\uad2c\uad0c\uad3a\uad2d\uad36\uad39", 0xA0490D78 ^ (0x4E4F4E92 ^ a16)), 0x100C5E0F ^ (0xFE0AB0BB ^ a16), 0x43C0FC5F ^ (0xADC612E4 ^ a16)));
        graphics.drawString("Score: " + this.a13, 0xB3879BB0 ^ (0x5D81750D ^ a16), 0xE33A3991 ^ (0xD3CD736 ^ a16));
        if (!this.a15 && this.a14) {
            this.a20(graphics, c4.a23("\uf0e8\uf0ca\uf0dd\uf0cb\uf0cb\uf098\uf0d9\uf0d6\uf098\uf0d9\uf0ca\uf0ca\uf0d7\uf0cf\uf098\uf0d3\uf0dd\uf0c1\uf098\uf0cc\uf0d7\uf098\uf0cb\uf0cc\uf0d9\uf0ca\uf0cc", 0x52FE2752 ^ (0xBCF8395F ^ a16)));
        } else if (!this.a14) {
            this.a20(graphics, "Game Over - Score " + this.a13 + " - Press R");
        }
    }

    private void a20(Graphics graphics, String string) {
        int n = a17;
        if ((n * (n + 1) & 1) != 0) {
            throw null;
        }
        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font(c4.a23("\u14fb\u14c9\u14c6\u14db\u14fb\u14cd\u14da\u14c1\u14ce", 0x82B56195 ^ (0x6CB39B88 ^ a16)), 0xF2681305 ^ (0x1C6EFDB1 ^ a16), 0x222CB17D ^ (0xCC2A5FDA ^ a16)));
        int n2 = graphics.getFontMetrics().stringWidth(string);
        graphics.drawString(string, ((0x95E32EEE ^ (0x7BE5C203 ^ a16)) - n2) / (0xC5A7CA9B ^ (0x2BA1242C ^ a16)), 0x355A69CC ^ (0xDB5C8655 ^ a16));
    }

    private void a21(int n, int n2) {
        int n3 = a17;
        if ((n3 * (n3 + 1) & 1) != 0) {
            throw null;
        }
        if (n == -this.ae) {
            if (n2 == -this.af) {
                return;
            }
        }
        this.a10 = n;
        this.a11 = n2;
        if (!this.a15) {
            this.a15 = 0x651106CA ^ (0x8B17E87E ^ a16);
            this.ad.start();
        }
    }

    static {
        a17 = 536751235;
        a16 = -301535563;
    }
}

