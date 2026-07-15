package com.google.firebase.sessions;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final k e;
    public final String f;
    public final String g;

    public q0(String str, String str2, int i, long j, k kVar, String str3, String str4) {
        androidx.room.coroutines.f.x(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = kVar;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return kotlin.jvm.internal.n.d(this.a, q0Var.a) && kotlin.jvm.internal.n.d(this.b, q0Var.b) && this.c == q0Var.c && this.d == q0Var.d && this.e.equals(q0Var.e) && this.f.equals(q0Var.f) && kotlin.jvm.internal.n.d(this.g, q0Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + g1.c((this.e.hashCode() + g1.a(androidx.appcompat.app.s.c(this.c, g1.c(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", eventTimestampUs=");
        sb.append(this.d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f);
        sb.append(", firebaseAuthenticationToken=");
        return androidx.appcompat.app.s.v(sb, this.g, ')');
    }
}
