package okhttp3.internal.http2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final okio.h d;
    public static final okio.h e;
    public static final okio.h f;
    public static final okio.h g;
    public static final okio.h h;
    public static final okio.h i;
    public final okio.h a;
    public final okio.h b;
    public final int c;

    static {
        okio.h hVar = okio.h.d;
        d = io.ktor.http.cio.internals.c.c(":");
        e = io.ktor.http.cio.internals.c.c(":status");
        f = io.ktor.http.cio.internals.c.c(":method");
        g = io.ktor.http.cio.internals.c.c(":path");
        h = io.ktor.http.cio.internals.c.c(":scheme");
        i = io.ktor.http.cio.internals.c.c(":authority");
    }

    public d(okio.h hVar, okio.h hVar2) {
        hVar.getClass();
        hVar2.getClass();
        this.a = hVar;
        this.b = hVar2;
        this.c = hVar2.d() + hVar.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.a, dVar.a) && kotlin.jvm.internal.n.d(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.r() + ": " + this.b.r();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2) {
        this(io.ktor.http.cio.internals.c.c(str), io.ktor.http.cio.internals.c.c(str2));
        okio.h hVar = okio.h.d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(okio.h hVar, String str) {
        this(hVar, io.ktor.http.cio.internals.c.c(str));
        hVar.getClass();
        str.getClass();
        okio.h hVar2 = okio.h.d;
    }
}
