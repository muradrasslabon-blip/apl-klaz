package com.braze.managers;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public boolean a;
    public Long b;
    public String c;
    public long d;
    public long e;
    public long f;

    public d1(boolean z, Long l, String str, long j, long j2, long j3) {
        this.a = z;
        this.b = l;
        this.c = str;
        this.d = j;
        this.e = j2;
        this.f = j3;
    }

    public final String a() {
        return this.c;
    }

    public final Long b() {
        return this.b;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.e;
    }

    public final long e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.a == d1Var.a && kotlin.jvm.internal.n.d(this.b, d1Var.b) && kotlin.jvm.internal.n.d(this.c, d1Var.c) && this.d == d1Var.d && this.e == d1Var.e && this.f == d1Var.f;
    }

    public final boolean f() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.c;
        return Long.hashCode(this.f) + androidx.camera.camera2.pipe.g1.a(androidx.camera.camera2.pipe.g1.a((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        boolean z = this.a;
        Long l = this.b;
        String str = this.c;
        long j = this.d;
        long j2 = this.e;
        long j3 = this.f;
        StringBuilder sb = new StringBuilder("Config(isEnabled=");
        sb.append(z);
        sb.append(", sdkDebuggerExpirationTime=");
        sb.append(l);
        sb.append(", sdkDebuggerAuthCode=");
        sb.append(str);
        sb.append(", sdkDebuggerFlushIntervalBytes=");
        sb.append(j);
        androidx.compose.material.c.y(sb, ", sdkDebuggerFlushIntervalSeconds=", j2, ", sdkDebuggerMaxPayloadBytes=");
        return androidx.camera.camera2.adapter.b0.b(j3, ")", sb);
    }

    public /* synthetic */ d1() {
        this(false, null, null, 0L, 0L, 0L);
    }
}
