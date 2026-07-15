package com.adyen.checkout.ui.core.internal.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final boolean a;
    public final int b;
    public final Integer c;

    public e(int i, Integer num, boolean z) {
        this.a = z;
        this.b = i;
        this.c = num;
    }

    public final Integer a(boolean z) {
        return z ? this.c : Integer.valueOf(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && kotlin.jvm.internal.n.d(this.c, eVar.c);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.app.s.c(this.b, Boolean.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddressFieldSpec(isRequired=");
        sb.append(this.a);
        sb.append(", styleResId=");
        sb.append(this.b);
        sb.append(", optionalStyleResId=");
        return com.adyen.checkout.components.core.internal.data.model.i.i(sb, this.c, ")");
    }
}
