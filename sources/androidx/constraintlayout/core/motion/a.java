package androidx.constraintlayout.core.motion;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.Address;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public String a;
    public int b;
    public int c;
    public float d;

    public static String a(int i) {
        return "#".concat(("00000000" + Integer.toHexString(i)).substring(r2.length() - 8));
    }

    public final String toString() {
        String strV = s.v(new StringBuilder(), this.a, ':');
        switch (this.b) {
            case 900:
                StringBuilder sbF = b0.f(strV);
                sbF.append(this.c);
                return sbF.toString();
            case 901:
                StringBuilder sbF2 = b0.f(strV);
                sbF2.append(this.d);
                return sbF2.toString();
            case 902:
                return strV.concat(a(this.c));
            case 903:
                return strV.concat(Address.ADDRESS_NULL_PLACEHOLDER);
            default:
                return strV.concat("????");
        }
    }
}
