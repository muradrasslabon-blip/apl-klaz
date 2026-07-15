package com.adyen.checkout.components.core.internal.ui.model;

import androidx.appcompat.app.s;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final List a;
    public final Integer b;
    public final List c;

    public k(List list, Integer num, List list2) {
        this.a = list;
        this.b = num;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.n.d(this.a, kVar.a) && kotlin.jvm.internal.n.d(this.b, kVar.b) && kotlin.jvm.internal.n.d(this.c, kVar.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List list2 = this.c;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInstallmentOptionsParams(plans=");
        sb.append(this.a);
        sb.append(", preselectedValue=");
        sb.append(this.b);
        sb.append(", values=");
        return s.w(sb, this.c, ")");
    }
}
