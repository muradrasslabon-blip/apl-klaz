package io.ktor.client.plugins;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 {
    public Long a;
    public Long b;
    public Long c;

    static {
        kotlin.jvm.internal.k0.a(t0.class);
        try {
            kotlin.jvm.internal.k0.c(t0.class);
        } catch (Throwable unused) {
        }
        if (kotlin.text.x.K("TimeoutConfiguration")) {
            com.google.gson.internal.b.n("Name can't be blank");
        }
    }

    public t0() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public static void a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        com.google.gson.internal.b.n("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t0.class != obj.getClass()) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return kotlin.jvm.internal.n.d(this.a, t0Var.a) && kotlin.jvm.internal.n.d(this.b, t0Var.b) && kotlin.jvm.internal.n.d(this.c, t0Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? Long.hashCode(l.longValue()) : 0) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? Long.hashCode(l3.longValue()) : 0);
    }
}
