package com.google.firebase.sessions;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k0 {
    public static final j0 Companion = new j0();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ k0(long j, String str, int i, int i2, String str2) {
        if (15 != (i & 15)) {
            kotlinx.serialization.internal.z0.j(i, 15, i0.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.n.d(this.a, k0Var.a) && kotlin.jvm.internal.n.d(this.b, k0Var.b) && this.c == k0Var.c && this.d == k0Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + androidx.appcompat.app.s.c(this.c, g1.c(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionDetails(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", sessionStartTimestampUs=");
        return androidx.camera.camera2.adapter.b0.e(sb, this.d, ')');
    }

    public k0(long j, String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
