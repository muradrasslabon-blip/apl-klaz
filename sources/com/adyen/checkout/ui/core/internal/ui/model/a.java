package com.adyen.checkout.ui.core.internal.ui.model;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public a(String str, String str2, boolean z) {
        this.a = str;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public static a a(a aVar, boolean z) {
        String str = aVar.b;
        String str2 = aVar.c;
        aVar.getClass();
        return new a(str, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b.equals(aVar.b) && this.c.equals(aVar.c) && this.d == aVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + g1.c(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return s.y(g1.w("AddressListItem(name=", this.b, ", code=", this.c, ", selected="), this.d, ")");
    }
}
