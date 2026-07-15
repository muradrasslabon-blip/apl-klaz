package nl.garvelink.iban;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Serializable {
    public static final Pattern d = Pattern.compile(" ");
    public final String a;
    public final boolean b;
    public transient String c;

    public c(String str) {
        if (str == null) {
            throw new IBANParseException("Input is null");
        }
        int i = 5;
        if (str.length() < 5) {
            throw new IBANParseException(str, "Length is too short to be an IBAN");
        }
        if (str.charAt(2) < '0' || str.charAt(2) > '9' || str.charAt(3) < '0' || str.charAt(3) > '9') {
            throw new IBANParseException(str, "Characters at index 2 and 3 not both numeric.");
        }
        boolean z = false;
        String strSubstring = str.substring(0, 2);
        int i2 = a.a;
        String string = strSubstring.toString();
        String[] strArr = b.a;
        int iBinarySearch = Arrays.binarySearch(strArr, string);
        int[] iArr = b.b;
        int i3 = iBinarySearch > -1 ? iArr[iBinarySearch] & 255 : -1;
        if (i3 < 0) {
            throw new UnknownCountryCodeException(str, "Unknown country code in input");
        }
        if (i3 != str.length()) {
            throw new WrongLengthException(str, "Input failed length validation: found " + str.length() + ", but expect " + i3 + " for country code.");
        }
        BigInteger bigInteger = d.a;
        int length = str.length();
        for (int i4 = 0; i > 0 && i4 < length; i4++) {
            if (str.charAt(i4) != ' ') {
                i--;
            }
        }
        if (i != 0) {
            throw new IBANParseException(str, "The input must be non-null and contain at least five non-space characters.");
        }
        char[] cArr = new char[str.length() * 2];
        if (new BigInteger(new String(cArr, 0, d.a(str, 0, 4, cArr, d.a(str, 4, str.length(), cArr, 0)))).remainder(d.a).intValue() != 1) {
            throw new WrongChecksumException(str, "Input failed checksum validation.");
        }
        this.a = str;
        int iBinarySearch2 = Arrays.binarySearch(strArr, strSubstring.toString());
        if (iBinarySearch2 > -1) {
            int i5 = iArr[iBinarySearch2];
        }
        int iBinarySearch3 = Arrays.binarySearch(strArr, strSubstring.toString());
        if (iBinarySearch3 > -1 && (iArr[iBinarySearch3] & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            z = true;
        }
        this.b = z;
    }

    public static boolean a(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public static c b(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            throw new IBANParseException(str, "Input is null or empty string.");
        }
        if (a(str.charAt(0)) && a(str.charAt(str.length() - 1))) {
            return new c(d.matcher(str).replaceAll(""));
        }
        throw new IBANParseException(str, "Input begins or ends in an invalid character.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.a.equals(((c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String str2 = this.a;
        int length = str2.length();
        int i = length - 4;
        StringBuilder sb = new StringBuilder(((length - 1) / 4) + length);
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 4;
            sb.append((CharSequence) str2, i2, i3);
            sb.append(' ');
            i2 = i3;
        }
        sb.append((CharSequence) str2, i2, length);
        String string = sb.toString();
        this.c = string;
        return string;
    }
}
