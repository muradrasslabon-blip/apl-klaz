package com.google.firebase.crashlytics.internal.model;

import com.confiant.android.sdk.x3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final x3 f;

    public l1(String str, String str2, String str3, String str4, int i, x3 x3Var) {
        if (str == null) {
            com.braze.models.r.c("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            com.braze.models.r.c("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            com.braze.models.r.c("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            com.braze.models.r.c("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = x3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l1) {
            l1 l1Var = (l1) obj;
            return this.a.equals(l1Var.a) && this.b.equals(l1Var.b) && this.c.equals(l1Var.c) && this.d.equals(l1Var.d) && this.e == l1Var.e && this.f == l1Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + "}";
    }
}
