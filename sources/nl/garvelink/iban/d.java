package nl.garvelink.iban;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final BigInteger a = new BigInteger("97");

    public static int a(String str, int i, int i2, char[] cArr, int i3) {
        for (int i4 = i; i4 < i2; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= '0' && cCharAt <= '9') {
                cArr[i3] = cCharAt;
                i3++;
            } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                int i5 = cCharAt - '7';
                int i6 = i3 + 1;
                cArr[i3] = (char) ((i5 / 10) + 48);
                i3 += 2;
                cArr[i6] = (char) ((i5 % 10) + 48);
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                int i7 = cCharAt - 'W';
                int i8 = i3 + 1;
                cArr[i3] = (char) ((i7 / 10) + 48);
                i3 += 2;
                cArr[i8] = (char) ((i7 % 10) + 48);
            } else if (cCharAt != ' ') {
                throw new IBANParseException(str.subSequence(i, i2), "Invalid character '" + cCharAt + "'.");
            }
        }
        return i3;
    }
}
