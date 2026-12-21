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

public class c3 extends JPanel implements ActionListener {
   private static final int a7 = 20;
   private static final int a8 = 30;
   private static final int a9 = 30;
   private static final int aa = 600;
   private static final int ab = 600;
   private static final int ac = 110;
   private final Deque ad;
   private final Random ae;
   private final Timer af;
   private int a10;
   private int a11;
   private int a12;
   private int a13;
   private .c2 a14;
   private int a15;
   private boolean a16;
   private boolean a17;
   // $FF: synthetic field
   private static int a18;
   // $FF: synthetic field
   private static int a19;
   // $FF: synthetic field
   private static int condMask = 1232553897;

   public c3() {
      int var10000 = -1937808516;
      int var10003 = -1797341989;
      this(new Random());
   }

   c3(Random var1) {
      int var10000 = -1915943426;
      int var10001 = -1287032759;
      this.ad = new ArrayDeque();
      var10001 = -1035184555;
      int var10002 = 914918995;
      var10001 = -970946367 ^ 46659559 ^ a18;
      var10002 = -1661750875;
      this.a10 = var10001;
      var10001 = -1424578518;
      int var10003 = -1423889187;
      this.a11 = -1050111767 ^ 93319118 ^ a18;
      var10002 = -1217348596;
      var10003 = 375846976;
      var10002 = 139978677 ^ a18;
      var10003 = -203399875;
      this.a12 = -860841837 ^ var10002;
      var10001 = -190293653;
      var10003 = -1836876642;
      var10002 = 186638236 ^ a18;
      var10003 = 463681243;
      this.a13 = -805789509 ^ var10002;
      var10001 = 2069821950;
      var10003 = -1360119103;
      int var10004 = -490978878;
      var10002 = 233297795 ^ a18;
      var10003 = -377530225;
      var10001 = -922703708 ^ var10002;
      var10002 = 615914981;
      this.a15 = var10001;
      var10003 = 1755169641;
      this.a16 = (boolean)(-733433779 ^ 279957354 ^ a18);
      var10004 = -98930806;
      var10002 = 326616913 ^ a18;
      var10003 = -342330514;
      this.a17 = (boolean)(-678381450 ^ var10002);
      this.ae = var1;
      var10004 = -1357628590;
      var10004 = 373276472 ^ a18;
      int var10005 = -1256976766;
      var10003 = -757546425 ^ var10004;
      int var10006 = -85419336;
      int var10007 = -1393906578;
      var10004 = -572470688 ^ 419936031 ^ a18;
      var10005 = 2070340785;
      this.setPreferredSize(new Dimension(var10003, var10004));
      var10003 = -550973389 ^ 466595590 ^ a18;
      var10005 = -1740188485;
      var10007 = 736777885;
      var10005 = 513255149 ^ a18;
      var10006 = -1888760519;
      var10004 = -630138408 ^ var10005;
      var10006 = 1822099798;
      var10006 = 559914708 ^ a18;
      var10007 = 441623071;
      this.setBackground(new Color(var10003, var10004, -440868373 ^ var10006));
      var10000 = -773070043;
      var10002 = 606574267 ^ a18;
      var10003 = -1058348151;
      this.setFocusable((boolean)(-524228195 ^ var10002));
      var10002 = -899160552;
      this.addKeyListener(new .c1(this));
      var10000 = 998353678;
      var10003 = -1168272981;
      var10003 = -502730261 ^ 653233826 ^ a18;
      var10005 = 1515117133;
      this.af = new Timer(var10003, this);
      var10001 = -1799743000;
      this.a33();
   }

   private void a33() {
      int var10000 = 1588306066;
      var10000 = a19;
      var10000 *= var10000 + 1;
      int var10002 = -1477562563;
      var10000 &= 1;
      int var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         var10000 = 791403202;
         throw null;
      } else {
         var10000 = -1639901976;
         var10001 = 699893385 ^ a18;
         var10002 = 453465708;
         int var1 = -313460306 ^ var10001;
         var10001 = 57080102;
         var10001 = 746552944 ^ a18;
         var10002 = -2118864732;
         int var2 = -392691369 ^ var10001;
         var10001 = -1184647460;
         var10001 = 793212503 ^ a18;
         var10002 = 1137733213;
         int var3 = -341833357 ^ var10001;

         while(true) {
            var10001 = 93075439;
            switch (var3) {
               case 0:
                  var10000 = -383396130;
                  int var95 = 86274672;
                  this.a10 = -1992793502 ^ 1306467652 ^ a18;
                  var10000 = -1960002829;
                  var10002 = -728261001;
                  var95 = 1401400448;
                  var3 = -1807717887 ^ 1353127211 ^ a18;
                  var10000 = 1889704645;
                  break;
               case 1:
                  var10000 = 1441427938;
                  Deque var30 = this.ad;
                  var10001 = -161767348;
                  int var97 = -1935125933 ^ 1213148534 ^ a18;
                  int var10005 = 1788489761;
                  int var94 = var1 + var97;
                  var97 = 371912108;
                  var10005 = -1153864940;
                  .c2 var63 = new .c2(var94, var2);
                  var10002 = -1616779871;
                  var30.addFirst(var63);
                  var10002 = 580391396;
                  var3 = -1880073606 ^ 1259808093 ^ a18;
                  break;
               case 2:
                  var10000 = 1565060173;
                  Deque var27 = this.ad;
                  var10001 = -1171900539;
                  int var93 = 467897063;
                  .c2 var58 = new .c2(var1, var2);
                  var10002 = -1202179163;
                  var27.addFirst(var58);
                  int var59 = -38911998;
                  var10002 = 19346407;
                  var59 = 1073169857 ^ a18;
                  var10002 = -379288397;
                  int var28 = -82822420 ^ var59;
                  var59 = 1908112000;
                  var3 = var28;
                  break;
               case 3:
                  this.ad.clear();
                  var10000 = 345874268;
                  int var92 = -1603186591;
                  var10000 = -152563425 ^ 839872062 ^ a18;
                  var10001 = 1873335320;
                  var3 = var10000;
                  var10000 = -2111540287;
                  break;
               case 4:
                  this.a16 = (boolean)(-1466844393 ^ 1819722801 ^ a18);
                  var10002 = -961362546;
                  int var91 = -1034259507;
                  var10001 = 1866382360 ^ a18;
                  var10002 = -825702732;
                  var10000 = -1411792076 ^ var10001;
                  var10001 = 2033578270;
                  var3 = var10000;
                  var10000 = 1288436783;
                  break;
               case 5:
                  var10000 = -1685026330;
                  var2 = -25154853 ^ 979850739 ^ a18;
                  var10001 = -762790612;
                  var10002 = -1151917277;
                  var3 = -104320257 ^ 1026510298 ^ a18;
                  var10000 = -610408473;
                  break;
               case 6:
                  var10002 = 133961269;
                  var10001 = 886531621 ^ a18;
                  var10002 = -1095304853;
                  var1 = -265283315 ^ var10001;
                  var10001 = 933191180 ^ a18;
                  var10002 = 531634701;
                  var10000 = -210230994 ^ var10001;
                  var10001 = -1430199983;
                  var3 = var10000;
                  var10000 = 2087992441;
                  break;
               case 7:
                  return;
               case 8:
                  this.a34();
                  var10001 = 1773063242 ^ a18;
                  var10002 = -1418675148;
                  var3 = -1387678871 ^ var10001;
                  break;
               case 9:
                  var10000 = -714271904;
                  this.a13 = -1704356983 ^ 1586425006 ^ a18;
                  var10000 = -1722463171;
                  var10001 = 1633084565 ^ a18;
                  var10002 = 388871452;
                  var3 = -1515086916 ^ var10001;
                  break;
               case 10:
                  int var90 = var1 + (-2041036146 ^ 1119829416 ^ a18);
                  int var10004 = -669168883;
                  this.ad.addFirst(new .c2(var90, var2));
                  var10001 = 968514704;
                  var3 = -2124395863 ^ 1166488975 ^ a18;
                  var10000 = 655564882;
                  break;
               case 11:
                  var10002 = -1804783954;
                  var10001 = -1226715944 ^ 1913041919 ^ a18;
                  var10002 = 2115312238;
                  this.a17 = (boolean)var10001;
                  var10000 = 470269800;
                  var3 = -1339435834 ^ 1959701478 ^ a18;
                  break;
               case 12:
                  var10000 = -1343480392;
                  this.a12 = -1676049466 ^ 1493105888 ^ a18;
                  var10001 = 1642668912;
                  var10000 = -1625191447 ^ 1539765447 ^ a18;
                  var10001 = 704971459;
                  var3 = var10000;
                  break;
               case 13:
                  var10000 = -859099205;
                  var10002 = -1607103839;
                  int var88 = -659502708;
                  var10001 = -1752665547 ^ 1399786770 ^ a18;
                  var10002 = -1186847069;
                  this.a11 = var10001;
                  var10001 = -836706543;
                  var10002 = 1425779363;
                  var88 = 558519742;
                  var3 = -1831830574 ^ 1446446329 ^ a18;
                  var10000 = 487292733;
                  break;
               case 14:
                  var10000 = 1203267717;
                  var10002 = 1679744124 ^ a18;
                  int var10003 = 1573593302;
                  this.a15 = -1594252453 ^ var10002;
                  var10002 = -1826196891;
                  var3 = -1576948916 ^ 1726403683 ^ a18;
                  break;
               default:
                  var10000 = 762931512;
                  throw null;
            }
         }
      }
   }

   private void a34() {
      int var10000 = a19;
      var10000 *= var10000 + 1;
      int var10002 = -880103503;
      var10000 &= 1;
      int var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         var10000 = -1935302876;
         throw null;
      } else {
         var10001 = -1019247454;
         .c2 var1 = null;

         label24:
         while(true) {
            var10000 = -2132930346;
            var10000 = -1284383510 ^ 2006361037 ^ a18;
            var10001 = 1339304633;
            int var2 = var10000;

            while(true) {
               var10000 = 1077552673;
               switch (var2) {
                  case 0:
                     var10000 = 62329936;
                     var10001 = 289485136;
                     int var29 = 701423306;
                     int var10006 = 927546158;
                     var10002 = this.ae.nextInt(-1095113587 ^ 2053020596 ^ a18);
                     int var10005 = 832775238;
                     var29 = this.ae.nextInt(-1178473310 ^ 2099680155 ^ a18);
                     int var10004 = -2055608003;
                     .c2 var13 = new .c2(var10002, var29);
                     var10001 = -443958971;
                     var1 = var13;
                     var10001 = 2146339714 ^ a18;
                     var10002 = 1668528562;
                     var2 = -1156975450 ^ var10001;
                     break;
                  case 1:
                     return;
                  case 2:
                     var10000 = -1115276180;
                     this.a14 = var1;
                     var10002 = -191342070;
                     int var10003 = -193161611;
                     var10001 = -2055308464 ^ a18;
                     var10002 = -1081694940;
                     var10000 = 1100547190 ^ var10001;
                     var10001 = -1629991958;
                     var2 = var10000;
                     var10000 = -220061025;
                     break;
                  case 3:
                     var10000 = this.a35(var1);
                     var10001 = condMask;
                     if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
                        continue label24;
                     }

                     var10001 = -1810727632;
                     var2 = 1179778124 ^ -2101968023 ^ a18;
                     break;
                  default:
                     var10000 = 1229997028;
                     throw null;
               }
            }
         }
      }
   }

   private boolean a35(.c2 var1) {
      int var10000 = -1072106383;
      var10000 = a19;
      var10000 = var10000 * (var10000 + 1) & 1;
      int var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         var10000 = -1703329529;
         var10001 = 1316962277;
         throw null;
      } else {
         var10001 = -181286797;
         Iterator var2 = null;
         .c2 var3 = null;
         int var10003 = 1371264763;
         int var4 = 1285622800 ^ -2008648905 ^ a18;

         while(true) {
            switch (var4) {
               case 0:
                  var10001 = 383214644;
                  var2 = this.ad.iterator();
               case 6:
                  var10000 = -354293598;
                  var10003 = 754323264;
                  var4 = 1340675133 ^ -1961989346 ^ a18;
                  continue;
               case 1:
                  var10000 = 308507667;
                  var10001 = -182334029;
                  int var46 = 124989404;
                  var10000 = var3.a6 - var1.a6;
                  var10001 = condMask;
                  if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                     var10001 = -1775351110 ^ a18;
                     var46 = 479835766;
                     var4 = 1388918175 ^ var10001;
                     continue;
                  }
                  break;
               case 2:
                  var10003 = 22226826;
                  var10001 = -1728691551 ^ a18;
                  int var45 = -204670414;
                  return (boolean)(1544633735 ^ var10001);
               case 3:
                  var10001 = 2009783775;
                  int var43 = 593314349;
                  var10000 = var3.a5 - var1.a5;
                  var10001 = condMask;
                  if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                     var43 = 1009593620;
                     var10003 = 216837726;
                     var10000 = 1468083701 ^ -1822010669 ^ a18;
                     var10001 = 640206572;
                     var4 = var10000;
                     continue;
                  }
                  break;
               case 4:
                  var10001 = 1864413959;
                  var10000 = var2.hasNext();
                  var10001 = condMask;
                  if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
                     var10000 = 52514423;
                     var10001 = -1765266397;
                     var10003 = 1892272734;
                     var10000 = 1227955237 ^ -1915329787 ^ a18;
                     var10001 = 1492002961;
                     var4 = var10000;
                     var10000 = -1708553764;
                  } else {
                     var10001 = 694095372;
                     var10000 = 1516326221 ^ -1635372433 ^ a18;
                     var10001 = 2099736429;
                     var4 = var10000;
                  }
                  continue;
               case 5:
                  var10000 = 2046698221;
                  var10003 = 1079446594;
                  return (boolean)(1705596273 ^ -1588712874 ^ a18);
               case 7:
                  var10000 = -392883330;
                  var3 = (.c2)var2.next();
                  int var10002 = -1921746912;
                  var10001 = -1868670228 ^ a18;
                  var10002 = 574648383;
                  var10000 = 1417225672 ^ var10001;
                  var10001 = 1290393570;
                  var4 = var10000;
                  var10000 = 1823418794;
                  continue;
               default:
                  throw null;
            }

            var10000 = 634537983;
            var10001 = 1844950408;
            var4 = 1599686057 ^ -1682031992 ^ a18;
         }
      }
   }

   public void actionPerformed(ActionEvent var1) {
      int var10000 = a19;
      int var10001 = var10000 + 1;
      int var10002 = 2085721257;
      var10000 *= var10001;
      var10001 = -1164109958;
      var10000 &= 1;
      var10001 = -447494990;
      var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         throw null;
      } else {
         var10000 = 1626430746 ^ -1542053315 ^ a18;
         var10001 = -550845839;
         int var2 = var10000;

         while(true) {
            var10001 = -282916655;
            switch (var2) {
               case 0:
                  var10001 = 1597344193;
                  var10001 = condMask;
                  if ((this.a16 ^ var10001 * (var10001 + 1) & 1) != 0) {
                     var10002 = 1516690225;
                     int var10003 = -396324336;
                     var10001 = -1495393756 ^ a18;
                     var10002 = -1374214957;
                     var10000 = 1647928576 ^ var10001;
                     var10001 = 1336006972;
                     var2 = var10000;
                     var10000 = 1935665112;
                     continue;
                  }
                  break;
               case 1:
                  var10000 = 1980985226;
                  var10001 = -499938695;
                  this.repaint();
                  var10000 = -1619263085;
                  var2 = 1964672738 ^ -1308755520 ^ a18;
                  continue;
               case 2:
                  return;
               case 3:
                  var10001 = condMask;
                  if ((this.a17 ^ var10001 * (var10001 + 1) & 1) != 0) {
                     var10001 = -1504445242;
                     var10001 = -1402074638 ^ a18;
                     var10002 = 791510491;
                     var2 = 1753839313 ^ var10001;
                     continue;
                  }
                  break;
               case 4:
                  var10001 = 258348262;
                  this.a36();
                  var10001 = 1214580478;
                  var10002 = -998479934;
                  var2 = 1808891647 ^ -1355415079 ^ a18;
                  var10000 = -1260035513;
                  continue;
               case 5:
                  return;
               default:
                  throw null;
            }

            var10002 = 1065809019;
            var2 = 1833004334 ^ -1448734197 ^ a18;
         }
      }
   }

   private void a36() {
      int var10000 = a19;
      var10000 *= var10000 + 1;
      int var10001 = -1289470134;
      int var10002 = -494160773;
      var10000 &= 1;
      var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         var10000 = 1183631850;
         throw null;
      } else {
         var10000 = -904082825;
         .c2 var1 = null;
         .c2 var2 = null;
         var10000 = 1399703699;
         int var3 = 1881312896 ^ -1262095961 ^ a18;
         .c2 var4 = null;
         var10000 = 1952997319;
         Iterator var5 = null;
         .c2 var6 = null;
         var10001 = -1215436402 ^ a18;
         var10002 = -249305444;
         int var7 = 1936365225 ^ var10001;
         var10002 = 1308976748;
         var10000 = 2125635138 ^ -1168776843 ^ a18;
         var10001 = 1953282577;
         int var8 = var10000;

         while(true) {
            label144:
            while(true) {
               label137:
               while(true) {
                  label135:
                  while(true) {
                     label131:
                     while(true) {
                        label127:
                        while(true) {
                           label125:
                           while(true) {
                              switch (var8) {
                                 case 0:
                                    var10000 = 1890261763;
                                    var10000 = var6.a6 - var2.a6;
                                    var10001 = condMask;
                                    if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                                       var10000 = -1447339325;
                                       var10001 = 3658441;
                                       int var193 = -1375483138;
                                       var10000 = -968724002 ^ 44371691 ^ a18;
                                       var10001 = 453896442;
                                       var8 = var10000;
                                       continue;
                                    }
                                    break;
                                 case 1:
                                    return;
                                 case 2:
                                    var10002 = 622282882;
                                    var10000 = -837056122 ^ 184350368 ^ a18;
                                    var10001 = -585052893;
                                    break label125;
                                 case 3:
                                    var10000 = -1803216024;
                                    var10001 = -1616466381;
                                    var10002 = -672248200;
                                    var10000 = 734673085 ^ -282245222 ^ a18;
                                    break label135;
                                 case 4:
                                    return;
                                 case 5:
                                    var10000 = 1132666417;
                                    return;
                                 case 6:
                                    var10000 = -522832496;
                                    var10002 = -179843591;
                                    int var191 = -947386672;
                                    if (var2.a6 < (398124973 ^ -748840812 ^ a18)) {
                                       var10000 = -1461278324;
                                       var10002 = -111713894;
                                       var8 = 631377703 ^ -515543017 ^ a18;
                                       continue;
                                    }
                                    break label144;
                                 case 7:
                                    var10001 = -2079857603;
                                    var10000 = var6.a5 - var2.a5;
                                    var10001 = condMask;
                                    if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                                       var10001 = -1440060223;
                                       var8 = 993683491 ^ -2287868 ^ a18;
                                       var10000 = 978828794;
                                       continue;
                                    }
                                    break;
                                 case 8:
                                    var10002 = -1057148396;
                                    this.a11 = this.a13;
                                    var10000 = 2063773252 ^ -1075457725 ^ a18;
                                    var10001 = -2087347071;
                                    var8 = var10000;
                                    continue;
                                 case 9:
                                    var10000 = 1581855184;
                                    this.ad.addFirst(var2);
                                    var10000 = -500442469 ^ 650945958 ^ a18;
                                    var10001 = -128524517;
                                    var8 = var10000;
                                    var10000 = 1960796068;
                                    continue;
                                 case 10:
                                    var5 = this.ad.iterator();
                                    break label131;
                                 case 11:
                                    this.a34();
                                    var10001 = 256642809;
                                    var10001 = 837584194 ^ a18;
                                    var10002 = 1272503782;
                                    var10000 = -183764358 ^ var10001;
                                    var10001 = -167054576;
                                    var8 = var10000;
                                    continue;
                                 case 12:
                                    var10001 = 201834816;
                                    var10002 = -1424585033;
                                    if (var6 == var4) {
                                       var10000 = -174800262;
                                       var10001 = 663593147;
                                       var10001 = 137690809 ^ a18;
                                       var10002 = 720062137;
                                       var8 = -858553956 ^ var10001;
                                       continue;
                                    }
                                    break label127;
                                 case 13:
                                    var10000 = -728605089;
                                    var10001 = -603737852 ^ 417648163 ^ a18;
                                    var10002 = -425297159;
                                    this.a16 = (boolean)var10001;
                                    var10000 = 1831764193;
                                    var10000 = -548685554 ^ 464307722 ^ a18;
                                    var10001 = -258191560;
                                    var8 = var10000;
                                    continue;
                                 case 14:
                                    var10001 = -1231962261;
                                    var10002 = -76521776;
                                    if (var2.a5 < (266522598 ^ -888819489 ^ a18)) {
                                       var10001 = 1226397161;
                                       var10002 = 838979536;
                                       var10001 = -842159930 ^ a18;
                                       var10002 = 1740949505;
                                       var10000 = 153802751 ^ var10001;
                                       var10001 = -983202224;
                                       var8 = var10000;
                                       continue;
                                    }
                                    break label144;
                                 case 15:
                                    int var190 = -880633355;
                                    int var10005 = -649196642;
                                    var10001 = this.a15 + (-390337966 ^ 744265076 ^ a18);
                                    var10002 = -343030799;
                                    this.a15 = var10001;
                                    var10000 = 327626086;
                                    var10001 = -743124211;
                                    var10002 = 292674509;
                                    var8 = -339479945 ^ 790924635 ^ a18;
                                    continue;
                                 case 16:
                                    var10000 = 438349565;
                                    this.a10 = this.a12;
                                    var10002 = -615204987;
                                    var8 = 2046469747 ^ -1122117284 ^ a18;
                                    var10000 = -106440261;
                                    continue;
                                 case 17:
                                    var10000 = -2086023476;
                                    var10001 = -2093601062;
                                    var10002 = -1733470684;
                                    int var194 = -939190858;
                                    this.a16 = (boolean)(470480709 ^ -655521694 ^ a18);
                                    var10001 = -1537340648;
                                    int var189 = 1937716314;
                                    var10001 = -608862135 ^ a18;
                                    var10002 = 2042213163;
                                    var10000 = 525533051 ^ var10001;
                                    var10001 = 911060043;
                                    var8 = var10000;
                                    continue;
                                 case 18:
                                    var10001 = condMask;
                                    if ((var3 ^ var10001 * (var10001 + 1) & 1) == 0) {
                                       var10002 = 258501304;
                                       int var188 = 1300882755;
                                       var10000 = -1047889415 ^ 91031250 ^ a18;
                                       var10001 = -655494195;
                                       var8 = var10000;
                                       var10000 = -635090975;
                                       continue;
                                    }
                                    break label127;
                                 case 19:
                                    var10001 = 1953901178;
                                    this.ad.removeLast();
                                 case 31:
                                    var10001 = 1114770635;
                                    var10001 = 930903312 ^ a18;
                                    var10002 = 792735426;
                                    var8 = -207943118 ^ var10001;
                                    continue;
                                 case 20:
                                    var10000 = 1825749374;
                                    var10001 = -350426458;
                                    if (var2.a5 >= 0) {
                                       var10001 = 769482887;
                                       var10002 = -580393111;
                                       int var187 = -1342008542;
                                       var10000 = 215664593 ^ -935479048 ^ a18;
                                       var10001 = -1031801838;
                                       var8 = var10000;
                                       continue;
                                    }
                                    break label144;
                                 case 21:
                                    this.af.stop();
                                    var10001 = -562202576 ^ a18;
                                    var10002 = 1703589575;
                                    var8 = 446301971 ^ var10001;
                                    continue;
                                 case 22:
                                    var10001 = condMask;
                                    if ((var7 ^ var10001 * (var10001 + 1) & 1) == 0) {
                                       int var186 = 435910177;
                                       var8 = -755259114 ^ 370988604 ^ a18;
                                       var10000 = -644887812;
                                       continue;
                                    }
                                    break;
                                 case 23:
                                    var10002 = -1163030530;
                                    var10002 = 1545882182;
                                    var10000 = var2.a5 - this.a14.a5;
                                    var10001 = condMask;
                                    if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                                       var10000 = -1325104531;
                                       var8 = 552212672 ^ -468883458 ^ a18;
                                       continue;
                                    }
                                    break label137;
                                 case 24:
                                    break label131;
                                 case 25:
                                    var10000 = 1400947625;
                                    var10001 = -1435382270;
                                    var10002 = -2053020333;
                                    var10000 = var2.a6 - this.a14.a6;
                                    var10001 = condMask;
                                    if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                                       var8 = 573710566 ^ -422223899 ^ a18;
                                       continue;
                                    }
                                    break label137;
                                 case 26:
                                    var10001 = condMask;
                                    if ((var3 ^ var10001 * (var10001 + 1) & 1) != 0) {
                                       var10001 = 697605517 ^ a18;
                                       var10002 = 1178063442;
                                       var8 = -311172443 ^ var10001;
                                    } else {
                                       var10002 = 909551026;
                                       int var184 = 632003199;
                                       var8 = -262995427 ^ 884243753 ^ a18;
                                    }
                                    continue;
                                 case 27:
                                    var10000 = var5.hasNext();
                                    var10001 = 1734971444;
                                    var10001 = condMask;
                                    if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
                                       var10001 = 1821348368;
                                       var10001 = -95606986 ^ a18;
                                       var10002 = 914314530;
                                       var8 = 1051351088 ^ var10001;
                                       var10000 = 1001415944;
                                    } else {
                                       var10001 = 244960052;
                                       var10001 = 604286399 ^ a18;
                                       var10002 = -1482743728;
                                       var8 = -521940335 ^ var10001;
                                       var10000 = -1108068534;
                                    }
                                    continue;
                                 case 28:
                                    var10002 = -2124636266;
                                    var10000 = -731145911 ^ 277669486 ^ a18;
                                    break label125;
                                 case 29:
                                    var10002 = 1394257777;
                                    int var183 = -1898613158;
                                    int var10004 = 712275156;
                                    var2 = new .c2(var1.a5 + this.a10, var1.a6 + this.a11);
                                    var10000 = 985530839;
                                    var10000 = 26394146 ^ -982138607 ^ a18;
                                    var10001 = 1473514541;
                                    var8 = var10000;
                                    continue;
                                 case 30:
                                    var10001 = 420205704;
                                    var10001 = -96836049;
                                    if (var2.a6 >= 0) {
                                       var10002 = -1075133988;
                                       var8 = 343072652 ^ -795500371 ^ a18;
                                       continue;
                                    }
                                    break label144;
                                 case 32:
                                    Object var22 = this.ad.peekFirst();
                                    var10001 = 1651492684;
                                    .c2 var23 = (.c2)var22;
                                    var10001 = -1376551260;
                                    var1 = var23;
                                    int var24 = 1787160418;
                                    var10001 = -1692337987;
                                    var24 = 105559568 ^ -1028798166 ^ a18;
                                    var10001 = -727848573;
                                    var8 = var24;
                                    var24 = -1710399549;
                                    continue;
                                 case 33:
                                    .c2 var21 = (.c2)var5.next();
                                    var10001 = 954260502;
                                    var6 = var21;
                                    var10002 = 115999769;
                                    var8 = 972185661 ^ -48947427 ^ a18;
                                    continue;
                                 case 34:
                                    Object var20 = this.ad.peekLast();
                                    var10001 = 1585716455;
                                    var4 = (.c2)var20;
                                    var8 = 811223109 ^ -188926104 ^ a18;
                                    continue;
                                 case 35:
                                    var10000 = 2019899462;
                                    this.af.stop();
                                    var10000 = -761978474;
                                    var10001 = -468363494;
                                    var10000 = -627850537 ^ 510967281 ^ a18;
                                    var10001 = -2015687863;
                                    var8 = var10000;
                                    var10000 = -945087311;
                                    continue;
                                 case 36:
                                    int var10003 = -678111704;
                                    var10000 = 762980586 ^ -375564340 ^ a18;
                                    break label135;
                                 default:
                                    var10001 = -1241740581;
                                    throw null;
                              }

                              var10000 = 1891993129;
                              var10002 = -795670774;
                              var8 = -438580505 ^ 557626840 ^ a18;
                              var10000 = -201851371;
                           }

                           var7 = var10000;
                           var10001 = 1819085076;
                           var10001 = 324329045 ^ a18;
                           var10002 = 316560464;
                           var8 = -676093596 ^ var10001;
                        }

                        var8 = -920415812 ^ 231009927 ^ a18;
                     }

                     var10001 = -1335244313;
                     var10000 = 862081139 ^ -142266545 ^ a18;
                     var10001 = 30810614;
                     var8 = var10000;
                     var10000 = 2062107817;
                  }

                  var3 = var10000;
                  var10001 = -235585663 ^ a18;
                  var10002 = -527134617;
                  var8 = 890388612 ^ var10001;
               }

               int var185 = 461019165;
               var10000 = 679620759 ^ -328904781 ^ a18;
               var10001 = -1698380917;
               var8 = var10000;
            }

            var10002 = -1515264714;
            int var192 = -2002448490;
            var10000 = 314765133 ^ -702181253 ^ a18;
            var10001 = -2146017356;
            var8 = var10000;
         }
      }
   }

   protected void paintComponent(Graphics var1) {
      int var10000 = a19;
      int var10001 = 1253512051;
      var10001 = var10000 + 1;
      int var10002 = -1864151002;
      var10000 = var10000 * var10001 & 1;
      var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         throw null;
      } else {
         var10001 = 977562871 ^ a18;
         var10002 = -1081094454;
         var10000 = -22866992 ^ var10001;
         var10001 = 54041764;
         int var2 = var10000;
         var10001 = 441166641;
         Iterator var3 = null;
         .c2 var4 = null;
         var10000 = 893664845;
         int var10003 = -1497916705;
         int var5 = -102032385 ^ 1024222430 ^ a18;

         while(true) {
            label110:
            while(true) {
               label94:
               while(true) {
                  switch (var5) {
                     case 0:
                        int var154 = -9163515;
                        this.a37(var1, ca.a52("⭺⭘⭏⭙⭙⬊⭋⭄⬊⭋⭘⭘⭅⭝⬊⭁⭏⭓⬊⭞⭅⬊⭙⭞⭋⭘⭞", 28675096 ^ -984426475 ^ a18));
                        var10002 = -2056447401;
                        var10003 = 1640201132;
                        var5 = 217952476 ^ -937766916 ^ a18;
                        continue;
                     case 1:
                        var10000 = var3.hasNext();
                        var10001 = condMask;
                        if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
                           var10000 = 1126169644;
                           var10002 = -2045750076;
                           var5 = -1409504201 ^ 1864094492 ^ a18;
                        } else {
                           var10001 = -127639478;
                           var10002 = 736180762;
                           var10003 = 1235796023;
                           var5 = 1650216452 ^ -1497681624 ^ a18;
                        }
                        continue;
                     case 2:
                        var10001 = 1877953766;
                        var10002 = -1116096470;
                        var10002 = condMask;
                        Color var64;
                        if ((var2 ^ var10002 * (var10002 + 1) & 1) != 0) {
                           var10002 = -779333845;
                           int var165 = -1347223939;
                           var10003 = -1337147979 ^ 1957413610 ^ a18;
                           int var178 = -212833319;
                           int var149 = 2004073169 ^ a18;
                           var165 = 1571247630;
                           int var136 = -1282095830 ^ var149;
                           var165 = 2050732728 ^ a18;
                           var178 = -1620745742;
                           var149 = -1092825625 ^ var165;
                           var165 = 757230202;
                           var64 = new Color(var10003, var136, var149);
                        } else {
                           int var169 = 1425416604;
                           int var137 = 2097392287 ^ a18;
                           int var151 = -828398345;
                           var10003 = -1176185368 ^ var137;
                           var169 = 2002645886;
                           int var180 = -1078723872;
                           var151 = 2144051846 ^ a18;
                           var169 = 206919822;
                           var137 = -1154687733 ^ var151;
                           int var181 = -18732891;
                           var151 = 1182065936 ^ -2104255891 ^ a18;
                           var169 = 956131575;
                           var64 = new Color(var10003, var137, var151);
                        }

                        var1.setColor(var64);
                        var5 = 1102900578 ^ -2057596332 ^ a18;
                        var10000 = 290666527;
                        continue;
                     case 3:
                        break label110;
                     case 4:
                        var10000 = -1882185202;
                        var3 = this.ad.iterator();
                        break label110;
                     case 5:
                        var10001 = condMask;
                        if ((this.a17 ^ var10001 * (var10001 + 1) & 1) == 0) {
                           var10002 = -1177999861;
                           var10003 = 17393009;
                           var10001 = -1077745593 ^ a18;
                           var10002 = -1393238048;
                           var10000 = 2066061170 ^ var10001;
                           var10001 = 983420948;
                           var5 = var10000;
                           continue;
                        }
                        break label94;
                     case 6:
                        var10002 = 1606046636;
                        super.paintComponent(var1);
                        var10001 = -1066415190;
                        var5 = -80534547 ^ 1070881989 ^ a18;
                        var10000 = 991335854;
                        continue;
                     case 7:
                        break;
                     case 8:
                        var2 = 1707884157 ^ -1591000742 ^ a18;
                        var10000 = 1982613539;
                        var10001 = 2012155820;
                        var10002 = 115772641;
                        var5 = 1729381989 ^ -1544341183 ^ a18;
                        continue;
                     case 9:
                        var10000 = 278150249;
                        var10001 = 811341506;
                        var10001 = condMask;
                        if ((this.a16 ^ var10001 * (var10001 + 1) & 1) == 0) {
                           var10002 = 1960308947;
                           var10001 = -844447798 ^ a18;
                           var10002 = 1367537833;
                           var10000 = 156090621 ^ var10001;
                           var10001 = -425258625;
                           var5 = var10000;
                           continue;
                        }
                        break;
                     case 10:
                        int var129 = -1859024379;
                        var10002 = -1990505605 ^ 1304179784 ^ a18;
                        var10003 = 1487864835;
                        var10001 = this.a14.a5 * var10002;
                        var10003 = 1350839343 ^ a18;
                        var129 = 847166133;
                        var10001 += -1805430006 ^ var10003;
                        var10002 = 1342275828;
                        var10003 = 997400147;
                        int var162 = 875335174;
                        var10002 = this.a14.a6 * (-1750377691 ^ 1397498902 ^ a18);
                        var129 = -1162461833;
                        var10003 = -1829542696 ^ 1444158461 ^ a18;
                        var129 = -111398761;
                        var10002 += var10003;
                        var10003 = -1797083722;
                        var129 = 1709334450;
                        var162 = -935321100;
                        var10003 = -1673827117 ^ 1490818020 ^ a18;
                        var129 = -637401110;
                        int var147 = 1537477579 ^ a18;
                        var162 = -1441812662;
                        var129 = -1622969092 ^ var147;
                        var147 = -1702134627 ^ 1584137138 ^ a18;
                        int var177 = -963957512;
                        int var182 = -1677670803;
                        var1.fillRoundRect(var10001, var10002, var10003, var129, var147, -1512799050 ^ 1630796697 ^ a18);
                        var10003 = 1482185945;
                        var5 = -1491301196 ^ 1677456256 ^ a18;
                        var10000 = -463745197;
                        continue;
                     case 11:
                        var1.setColor(Color.WHITE);
                        var10003 = -157415823;
                        var5 = 1835292197 ^ -1451022065 ^ a18;
                        continue;
                     case 12:
                        var4 = (.c2)var3.next();
                        var10000 = 1252444101;
                        var10002 = -749844823;
                        var10000 = -1257982938 ^ 1910754051 ^ a18;
                        var10001 = -1229608184;
                        var5 = var10000;
                        continue;
                     case 13:
                        String var105 = ca.a52("뙓뙡뙮뙳뙓뙥뙲뙩뙦", 1756162513 ^ -1404362506 ^ a18);
                        int var145 = 1206227543;
                        var145 = -1357702947 ^ a18;
                        int var160 = 216186953;
                        int var128 = 1811179515 ^ var145;
                        var160 = -318425672;
                        int var176 = -1156773387;
                        var1.setFont(new Font(var105, var128, 1966895085 ^ -1311043388 ^ a18));
                        var10001 = 1617728623;
                        var5 = 1883535256 ^ -1264383829 ^ a18;
                        var10000 = -347094895;
                        continue;
                     case 14:
                        return;
                     case 15:
                        var10000 = 293467110;
                        var10001 = -83580311;
                        int var126 = 1493268418;
                        int var144 = 984187564;
                        var10003 = -2038748307 ^ 1117541548 ^ a18;
                        int var173 = -1298339458;
                        var126 = -2122107932 ^ 1164201107 ^ a18;
                        var173 = -705517410;
                        int var159 = 1210860666 ^ a18;
                        var173 = -2067428319;
                        var1.setColor(new Color(var10003, var126, -1932838131 ^ var159));
                        var10001 = 1906580367;
                        var10003 = -689875131;
                        var10001 = 1257520225 ^ a18;
                        var10002 = 2070994188;
                        var5 = -1911340212 ^ var10001;
                        var10000 = 1803370866;
                        continue;
                     case 16:
                        var10000 = -1733335252;
                        var10001 = -504114140;
                        var10003 = 1424208190;
                        this.a37(var1, "Game Over - Score " + this.a15 + " - Press R");
                        break;
                     case 17:
                        var10001 = 1643739667;
                        var10002 = -737495595;
                        var10002 = 1539214322;
                        int var121 = -1927881643;
                        var10002 = 1287976200 ^ -2010936773 ^ a18;
                        var10003 = -516041545;
                        var10001 = var4.a5 * var10002;
                        var10002 = -2085159449;
                        var10001 += 1309474052 ^ -1964277214 ^ a18;
                        var10003 = -692786880;
                        var121 = -1322160839;
                        int var139 = 1088695306;
                        var10003 = 1230243130 ^ -1917617655 ^ a18;
                        var121 = -865801363;
                        var10002 = var4.a6 * var10003;
                        var139 = -799990339;
                        int var155 = -1529741036;
                        var10002 += 1419513558 ^ -1870958096 ^ a18;
                        var139 = -2077466890;
                        var155 = 1094879407;
                        var10003 = 1470371554 ^ -1824298537 ^ a18;
                        var121 = -1344752390;
                        var155 = 1758728268;
                        var121 = 1391206027 ^ -1777638978 ^ a18;
                        var139 = 711008470;
                        int var10008 = 1657456180;
                        var155 = -1730979419 ^ a18;
                        int var10007 = -469249914;
                        var139 = 1546921604 ^ var155;
                        int var10009 = 172232153;
                        var1.fillRoundRect(var10001, var10002, var10003, var121, var139, 1601973933 ^ -1684319860 ^ a18);
                        var10000 = 1019629472;
                        var10002 = -629119689;
                        var5 = 1518614108 ^ -1637660301 ^ a18;
                        var10000 = -1494987763;
                        continue;
                     case 18:
                        var10001 = condMask;
                        if ((this.a16 ^ var10001 * (var10001 + 1) & 1) != 0) {
                           var10000 = -663508939;
                           var5 = 107847433 ^ -1031086034 ^ a18;
                           continue;
                        }
                        break label94;
                     case 19:
                        var10001 = 2016227191;
                        var10000 = -1574661055 ^ 1724115815 ^ a18;
                        var10001 = 1989650455;
                        var2 = var10000;
                        var10003 = -1141606274;
                        var5 = -1385390995 ^ 1770775374 ^ a18;
                        continue;
                     case 20:
                        String var37 = "Score: " + this.a15;
                        var10002 = -1729186020;
                        var10002 = 1938587581 ^ -1217724270 ^ a18;
                        int var10004 = -285642737;
                        int var10006 = -760085516;
                        var10004 = -1171064711 ^ a18;
                        int var10005 = -643619119;
                        var1.drawString(var37, var10002, 2127923020 ^ var10004);
                        var5 = 2015203138 ^ -1124405152 ^ a18;
                        continue;
                     default:
                        var10001 = -2127839934;
                        throw null;
                  }

                  var10002 = 1743075690;
                  var5 = 345360536 ^ -797788239 ^ a18;
                  var10000 = -1308982356;
               }

               var10001 = 43386295;
               var5 = 235256013 ^ -891107357 ^ a18;
            }

            var10000 = -1352245546;
            var10003 = 1924143210;
            var10000 = -1464556525 ^ 1817434933 ^ a18;
            var10001 = 734090661;
            var5 = var10000;
         }
      }
   }

   private void a37(Graphics var1, String var2) {
      int var10000 = a19;
      int var10001 = 632035418;
      int var10003 = -347305615;
      var10001 = var10000 + 1;
      int var10002 = 2004798854;
      var10000 = var10000 * var10001 & 1;
      var10001 = 735992076;
      var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         var10000 = 1835048280;
         throw null;
      } else {
         var10000 = 400412863 ^ -751128680 ^ a18;
         var10001 = -2078154876;
         int var3 = var10000;
         var10001 = -704469121 ^ a18;
         var10002 = -2084055726;
         int var4 = 317053020 ^ var10001;

         while(true) {
            switch (var4) {
               case 0:
                  var10000 = 925096051;
                  return;
               case 1:
                  var10001 = 1560866160;
                  int var41 = 2099108876;
                  int var10007 = 827450035;
                  int var10005 = -611150003 ^ a18;
                  int var46 = -1422818861;
                  String var38 = ca.a52("䐋䐹䐶䐫䐋䐽䐪䐱䐾", 527805490 ^ var10005);
                  var41 = 448655378 ^ -564490444 ^ a18;
                  var10005 = 498384823;
                  var46 = -517830885 ^ a18;
                  var10007 = 892301842;
                  var10005 = 633731118 ^ var46;
                  var46 = -155511101;
                  Font var22 = new Font(var38, var41, var10005);
                  var10002 = 388828287;
                  var1.setFont(var22);
                  var10000 = -672650848;
                  var10002 = -507331683;
                  var4 = 655163430 ^ -471171326 ^ a18;
                  break;
               case 2:
                  var10002 = -1967254072;
                  var10003 = -1378799053;
                  var10003 = -377852208 ^ a18;
                  int var10004 = -1231403180;
                  var10002 = 765268911 ^ var10003;
                  var10003 = 1861211225;
                  var10002 -= var3;
                  int var10006 = 491262427;
                  var10002 /= 681908626 ^ -331192649 ^ a18;
                  var10003 = -1714877214;
                  var10004 = -975381113;
                  var10006 = -1200575247;
                  var10003 = 736960661 ^ -284533090 ^ a18;
                  var10004 = -678573146;
                  var1.drawString(var2, var10002, var10003);
                  var4 = 892676514 ^ -237873531 ^ a18;
                  var10000 = -1304784387;
                  break;
               case 3:
                  var10001 = 1595557533;
                  var3 = var1.getFontMetrics().stringWidth(var2);
                  var10001 = -1902559777;
                  var10002 = 110741729;
                  var4 = 575998412 ^ -424511767 ^ a18;
                  var10000 = 409092550;
                  break;
               case 4:
                  var10001 = 1896000261;
                  var1.setColor(Color.WHITE);
                  var10003 = -2014411295;
                  var4 = 472768576 ^ -657809562 ^ a18;
                  var10000 = -880199556;
                  break;
               default:
                  var10001 = 392275513;
                  throw null;
            }
         }
      }
   }

   private void a38(int var1, int var2) {
      int var10000 = -1612858931;
      var10000 = a19;
      var10000 = var10000 * (var10000 + 1) & 1;
      int var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         throw null;
      } else {
         int var10002 = 765812700;
         int var10003 = 365544802;
         int var3 = 813510991 ^ -191213972 ^ a18;

         while(true) {
            label38:
            while(true) {
               var10000 = -1931358515;
               var10001 = -2098377164;
               switch (var3) {
                  case 0:
                     var10002 = -1587338768;
                     var10000 = var2 - -this.a11;
                     var10001 = condMask;
                     if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                        var10000 = 1303479827;
                        var3 = 1053638938 ^ -97894854 ^ a18;
                        var10000 = 903173899;
                        continue;
                     }
                     break label38;
                  case 1:
                     var10000 = 75715326;
                     var10002 = 1958630848;
                     int var10004 = 1702492869;
                     this.a17 = (boolean)(-856331621 ^ 135402941 ^ a18);
                     var10001 = 1451797086;
                     var10003 = -1059702194;
                     var3 = -834833786 ^ 182062500 ^ a18;
                     continue;
                  case 2:
                     var10001 = 1245154905;
                     var10001 = 1544304739;
                     var10001 = condMask;
                     if ((this.a17 ^ var10001 * (var10001 + 1) & 1) == 0) {
                        var10001 = 1414093968;
                        var10002 = 366992086;
                        var10000 = -1045601552 ^ 88743382 ^ a18;
                        var10001 = -282001100;
                        var3 = var10000;
                        continue;
                     }
                     break;
                  case 3:
                     this.a13 = var2;
                     var3 = -966436150 ^ 42083823 ^ a18;
                     continue;
                  case 4:
                     var10002 = 975552364;
                     var10000 = var1 - -this.a10;
                     var10001 = condMask;
                     if ((var10000 ^ var10001 * (var10001 + 1) & 1) == 0) {
                        var10001 = -2099832489;
                        var3 = 864369012 ^ -144554413 ^ a18;
                        continue;
                     }
                     break label38;
                  case 5:
                     var10001 = 1866772757;
                     this.af.start();
                     break;
                  case 6:
                     return;
                  case 7:
                     return;
                  case 8:
                     var10000 = -1264081776;
                     this.a12 = var1;
                     var10000 = -1545502927;
                     var10001 = -4575736 ^ a18;
                     var10002 = -1556520369;
                     var10000 = 995971372 ^ var10001;
                     var10001 = 1946865249;
                     var3 = var10000;
                     var10000 = 346948740;
                     continue;
                  default:
                     var10000 = 1095485313;
                     var10001 = 472629101;
                     throw null;
               }

               var3 = -918193494 ^ 228722059 ^ a18;
            }

            var10001 = -1264555548;
            var3 = 940919054 ^ -51235295 ^ a18;
         }
      }
   }

   static {
      int var10000 = 1767424280;
      a19 = -1225168375;
      var10000 = -495546726;
      a18 = -991461593;
      var10000 = -1689566978;
   }
}
