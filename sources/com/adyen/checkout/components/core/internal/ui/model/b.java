package com.adyen.checkout.components.core.internal.ui.model;

import androidx.transition.l0;
import com.adyen.checkout.components.core.AnalyticsConfiguration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final d a;
    public final String b;

    public b(AnalyticsConfiguration analyticsConfiguration, String str) {
        d dVar;
        str.getClass();
        com.adyen.checkout.components.core.e eVar = analyticsConfiguration != null ? analyticsConfiguration.a : null;
        int i = eVar == null ? -1 : c.a[eVar.ordinal()];
        if (i == -1 || i == 1) {
            dVar = d.ALL;
        } else {
            if (i != 2) {
                l0.r();
                throw null;
            }
            dVar = d.INITIAL;
        }
        dVar.getClass();
        this.a = dVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && kotlin.jvm.internal.n.d(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AnalyticsParams(level=" + this.a + ", clientKey=" + this.b + ")";
    }
}
