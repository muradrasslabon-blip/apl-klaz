package ebk.data.entities.models.ad;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h4 {
    public static i4 a(String str) {
        String upperCase;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        } else {
            upperCase = null;
        }
        return kotlin.jvm.internal.n.d(upperCase, "BANK11") ? i4.BANK11 : kotlin.jvm.internal.n.d(upperCase, "SMAVA") ? i4.SMAVA : i4.UNKNOWN;
    }
}
