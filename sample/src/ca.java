public class ca {
   // $FF: synthetic field
   private static int a2e;
   // $FF: synthetic field
   private static int a2f;
   // $FF: synthetic field
   private static int condMask = -494663617;

   public ca() {
      int var10000 = -1917287672;
   }

   public static String a52(String var0, int var1) {
      int var10000 = 1047075435;
      var10000 = a2f;
      int var10001 = -1315990774;
      int var10002 = -1881807237;
      var10000 *= var10000 + 1;
      var10001 = -1857710697;
      var10002 = -582519064;
      var10000 &= 1;
      var10001 = condMask;
      if ((var10000 ^ var10001 * (var10001 + 1) & 1) != 0) {
         var10000 = -1844965096;
         throw null;
      } else {
         char[] var7 = var0.toCharArray();
         var10001 = -1714054079;
         char[] var2 = var7;
         int var8 = -1293542644;
         var10001 = 84448488;
         var10001 = -1462116127 ^ a2e;
         var10002 = 2095547529;
         var8 = 2053329071 ^ var10001;
         var10001 = 273573348;
         int var3 = var8;

         while(true) {
            var10001 = var2.length;
            var10002 = 27581872;
            if (var3 >= var10001) {
               return new String(var2);
            }

            var8 = 32647231;
            int var10004 = -1692956604;
            var2[var3] = (char)(var2[var3] ^ var1);
            ++var3;
         }
      }
   }

   static {
      int var10000 = -1116512914;
      a2f = -1434803263;
      a2e = -759517106;
      var10000 = -1376233373;
   }
}
