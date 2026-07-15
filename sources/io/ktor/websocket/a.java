package io.ktor.websocket;

import java.math.BigInteger;
import java.util.regex.Matcher;
import kotlin.jvm.internal.k0;
import kotlin.text.k;
import okhttp3.internal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public final /* synthetic */ int a = 2;

    public static final k a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new k(matcher, charSequence);
        }
        return null;
    }

    public static int[] b(BigInteger bigInteger, int i) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i) {
            f.m();
            return null;
        }
        int i2 = (i + 31) >> 5;
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public int hashCode() {
        switch (this.a) {
            case 2:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                String strF = k0.a(getClass()).f();
                strF.getClass();
                return strF;
            default:
                return super.toString();
        }
    }
}
