package ebk.data.services.ad_features;

import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ad.m4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public String a;
    public ArrayList b;
    public long c;

    public final boolean a(ArrayList arrayList) {
        if (arrayList.isEmpty() || !com.microsoft.clarity.models.display.common.b.J(this.a) || this.b == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Ad ad = (Ad) it.next();
            if (ad != null) {
                String str = ad.b;
                if (com.microsoft.clarity.models.display.common.b.J(str)) {
                    m4 m4Var = m4.NO_AD;
                    m4 m4Var2 = ad.a;
                    if (m4Var != m4Var2 && m4.POST_AD != m4Var2 && com.microsoft.clarity.models.display.common.b.J(this.a) && n.d(str, String.valueOf(this.a)) && this.c != 0 && System.currentTimeMillis() - this.c < 120000) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }
}
