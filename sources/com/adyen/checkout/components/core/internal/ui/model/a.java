package com.adyen.checkout.components.core.internal.ui.model;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";

    public final boolean a() {
        return this.a.length() == 0 && this.b.length() == 0 && this.c.length() == 0 && this.d.length() == 0 && this.e.length() == 0 && this.f.length() == 0 && this.g.length() == 0;
    }

    public final void b(a aVar) {
        aVar.getClass();
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.n.d(this.a, aVar.a) && this.b.equals(aVar.b) && kotlin.jvm.internal.n.d(this.c, aVar.c) && this.d.equals(aVar.d) && this.e.equals(aVar.e) && this.f.equals(aVar.f) && this.g.equals(aVar.g) && this.h.equals(aVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        String str6 = this.f;
        String str7 = this.g;
        String str8 = this.h;
        StringBuilder sbW = g1.w("AddressInputModel(postalCode=", str, ", street=", str2, ", stateOrProvince=");
        androidx.compose.material.c.A(sbW, str3, ", houseNumberOrName=", str4, ", apartmentSuite=");
        androidx.compose.material.c.A(sbW, str5, ", city=", str6, ", country=");
        return androidx.compose.material.c.l(sbW, str7, ", countryDisplayName=", str8, ")");
    }
}
