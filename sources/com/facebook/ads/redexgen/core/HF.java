package com.facebook.ads.redexgen.core;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class HF {
    public static String[] A00 = {"o6dy0jxWVFoVpdfIHLQ5kJFOMlq1Sn1Q", "79oj", "9g10QGOLUMPWkkbPiEKlPZ6GdmncXBXa", "6fmIgIVXmOYY3cUB7ZYAXnWSgE20TitB", "v6a7Yb3DANDL70kkwlzLnkI1heNzynkm", "eDdjZQkAYxVEYJ3d9Q78IvgSo191T7ve", "sHmXnPOOobIrXpWrquJBTDw1maWJKk3u", "k0vF7vRBeJQaOBXZ"};

    public static int A00(C01394v c01394v, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return c01394v.A0I() + 1;
            case 7:
                int iA0M = c01394v.A0M();
                String[] strArr = A00;
                if (strArr[6].charAt(23) != strArr[4].charAt(23)) {
                    throw new RuntimeException();
                }
                A00[7] = "hcXiJWofr5Txci555yuma5X";
                return iA0M + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return UserVerificationMethods.USER_VERIFY_HANDPRINT << (i - 8);
            default:
                return -1;
        }
    }

    public static long A01(InterfaceC1683ms interfaceC1683ms, HJ hj) throws IOException {
        interfaceC1683ms.AIl();
        boolean z = true;
        interfaceC1683ms.A47(1);
        byte[] bArr = new byte[1];
        interfaceC1683ms.AGt(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        interfaceC1683ms.A47(2);
        int i = z ? 7 : 6;
        C01394v c01394v = new C01394v(i);
        c01394v.A0e(HB.A00(interfaceC1683ms, c01394v.A0l(), 0, i));
        interfaceC1683ms.AIl();
        HE he = new HE();
        boolean isBlockSizeVariable = A08(c01394v, hj, z, he);
        if (isBlockSizeVariable) {
            return he.A00;
        }
        throw C3K.A01(null, null);
    }

    public static boolean A02(int i, HJ hj) {
        if (i == 0) {
            return true;
        }
        int i2 = hj.A01;
        if (A00[7].length() == 8) {
            throw new RuntimeException();
        }
        A00[0] = "dnyA5Em4Vekc9hKZNMMqKWCBR5ivXppC";
        return i == i2;
    }

    public static boolean A03(int i, HJ hj) {
        if (i <= 7) {
            return i == hj.A02 - 1;
        }
        if (A00[3].charAt(10) != 'Y') {
            throw new RuntimeException();
        }
        A00[3] = "e0AkGTV6jhYRPjlSs9AVJSXBXenCNngQ";
        return i <= 10 && hj.A02 == 2;
    }

    public static boolean A04(C01394v c01394v, int i) {
        int iA0I = c01394v.A0I();
        int crc = c01394v.A09();
        return iA0I == C5C.A0J(c01394v.A0l(), i, crc + (-1), 0);
    }

    public static boolean A05(C01394v c01394v, HJ hj, int i) {
        int iA00 = A00(c01394v, i);
        if (iA00 != -1) {
            int blockSizeSamples = hj.A03;
            if (iA00 <= blockSizeSamples) {
                return true;
            }
        }
        return false;
    }

    public static boolean A06(C01394v c01394v, HJ hj, int i) {
        int sampleRate = hj.A07;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == hj.A08;
        }
        if (i == 12) {
            return c01394v.A0I() * 1000 == sampleRate;
        }
        if (i > 14) {
            return false;
        }
        int expectedSampleRate = c01394v.A0M();
        if (i == 14) {
            expectedSampleRate *= 10;
        }
        return expectedSampleRate == sampleRate;
    }

    public static boolean A07(C01394v c01394v, HJ hj, int i, HE he) {
        int iA09 = c01394v.A09();
        long jA0Q = c01394v.A0Q();
        long frameHeaderBytes = jA0Q >>> 16;
        if (frameHeaderBytes != i) {
            return false;
        }
        int blockSizeKey = (int) ((jA0Q >> 8) & 15);
        long frameHeaderBytes2 = jA0Q >> 1;
        int frameStartPosition = (int) (frameHeaderBytes2 & 7);
        return A03((int) ((jA0Q >> 4) & 15), hj) && A02(frameStartPosition, hj) && !(((jA0Q & 1) > 1L ? 1 : ((jA0Q & 1) == 1L ? 0 : -1)) == 0) && A08(c01394v, hj, (((jA0Q >>> 16) & 1) > 1L ? 1 : (((jA0Q >>> 16) & 1) == 1L ? 0 : -1)) == 0, he) && A05(c01394v, hj, (int) ((jA0Q >> 12) & 15)) && A06(c01394v, hj, blockSizeKey) && A04(c01394v, iA09);
    }

    public static boolean A08(C01394v c01394v, HJ hj, boolean z, HE he) {
        long utf8Value;
        try {
            long jA0S = c01394v.A0S();
            if (z) {
                utf8Value = jA0S;
            } else {
                long utf8Value2 = hj.A03;
                utf8Value = utf8Value2 * jA0S;
            }
            he.A00 = utf8Value;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean A09(InterfaceC1683ms interfaceC1683ms, HJ hj, int i, HE he) throws IOException {
        long jA8i = interfaceC1683ms.A8i();
        byte[] bArr = new byte[2];
        interfaceC1683ms.AGt(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            interfaceC1683ms.AIl();
            interfaceC1683ms.A47((int) (jA8i - interfaceC1683ms.A8n()));
            return false;
        }
        C01394v c01394v = new C01394v(16);
        System.arraycopy(bArr, 0, c01394v.A0l(), 0, 2);
        byte[] frameStartBytes = c01394v.A0l();
        c01394v.A0e(HB.A00(interfaceC1683ms, frameStartBytes, 2, 14));
        interfaceC1683ms.AIl();
        interfaceC1683ms.A47((int) (jA8i - interfaceC1683ms.A8n()));
        return A07(c01394v, hj, i, he);
    }
}
