package j$.util;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public class Base64 {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class Decoder {
        public static final int[] a;
        public static final int[] b;
        public static final Decoder c;

        static {
            int[] iArr = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
            a = iArr;
            Arrays.fill(iArr, -1);
            for (int i = 0; i < 64; i++) {
                a[Encoder.b[i]] = i;
            }
            a[61] = -2;
            int[] iArr2 = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
            b = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i2 = 0; i2 < 64; i2++) {
                b[Encoder.c[i2]] = i2;
            }
            b[61] = -2;
            c = new Decoder();
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
        
            if (r9 != 18) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0109, code lost:
        
            if (r9 != 6) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x010b, code lost:
        
            r5[r10] = (byte) (r11 >> 16);
            r10 = r10 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0116, code lost:
        
            if (r9 != 0) goto L60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0118, code lost:
        
            r0 = r10 + 1;
            r5[r10] = (byte) (r11 >> 16);
            r10 = r10 + 2;
            r5[r0] = (byte) (r11 >> 8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0129, code lost:
        
            if (r9 == 12) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x012b, code lost:
        
            if (r8 < r6) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x012d, code lost:
        
            if (r10 == r1) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0133, code lost:
        
            return java.util.Arrays.copyOf(r5, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x0134, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0135, code lost:
        
            j$.time.g.j("Input byte array has incorrect ending byte at ", r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x013b, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0143, code lost:
        
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public byte[] decode(java.lang.String r20) {
            /*
                Method dump skipped, instruction units count: 332
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: j$.util.Base64.Decoder.decode(java.lang.String):byte[]");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class Encoder {
        public static final char[] b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        public static final char[] c = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
        public static final Encoder d = new Encoder(false);
        public static final Encoder e = new Encoder(true);
        public final boolean a;

        public Encoder(boolean z) {
            this.a = z;
        }

        public String encodeToString(byte[] bArr) {
            byte[] bArr2 = bArr;
            int length = ((bArr2.length + 2) / 3) * 4;
            byte[] bArrCopyOf = new byte[length];
            int length2 = bArr2.length;
            char[] cArr = b;
            char[] cArr2 = c;
            boolean z = this.a;
            char[] cArr3 = z ? cArr2 : cArr;
            int i = (length2 / 3) * 3;
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int iMin = Math.min(i2 + i, i);
                char[] cArr4 = z ? cArr2 : cArr;
                int i4 = i2;
                int i5 = i3;
                while (i4 < iMin) {
                    int i6 = i4 + 2;
                    int i7 = ((bArr[i4 + 1] & 255) << 8) | ((bArr2[i4] & 255) << 16);
                    i4 += 3;
                    int i8 = i7 | (bArr[i6] & 255);
                    bArrCopyOf[i5] = (byte) cArr4[(i8 >>> 18) & 63];
                    bArrCopyOf[i5 + 1] = (byte) cArr4[(i8 >>> 12) & 63];
                    int i9 = i5 + 3;
                    bArrCopyOf[i5 + 2] = (byte) cArr4[(i8 >>> 6) & 63];
                    i5 += 4;
                    bArrCopyOf[i9] = (byte) cArr4[i8 & 63];
                    bArr2 = bArr;
                }
                int i10 = ((iMin - i2) / 3) * 4;
                i3 += i10;
                if (i10 == -1 && iMin < length2) {
                    throw null;
                }
                bArr2 = bArr;
                i2 = iMin;
            }
            if (i2 < length2) {
                int i11 = i2 + 1;
                int i12 = bArr[i2] & 255;
                int i13 = i3 + 1;
                bArrCopyOf[i3] = (byte) cArr3[i12 >> 2];
                if (i11 == length2) {
                    bArrCopyOf[i13] = (byte) cArr3[(i12 << 4) & 63];
                    int i14 = i3 + 3;
                    bArrCopyOf[i3 + 2] = 61;
                    i3 += 4;
                    bArrCopyOf[i14] = 61;
                } else {
                    int i15 = bArr[i11] & 255;
                    bArrCopyOf[i13] = (byte) cArr3[((i12 << 4) & 63) | (i15 >> 4)];
                    int i16 = i3 + 3;
                    bArrCopyOf[i3 + 2] = (byte) cArr3[(i15 << 2) & 63];
                    i3 += 4;
                    bArrCopyOf[i16] = 61;
                }
            }
            if (i3 != length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
            }
            return new String(bArrCopyOf, 0, 0, bArrCopyOf.length);
        }
    }

    public static Encoder getEncoder() {
        return Encoder.d;
    }

    public static Decoder getUrlDecoder() {
        return Decoder.c;
    }

    public static Encoder getUrlEncoder() {
        return Encoder.e;
    }
}
