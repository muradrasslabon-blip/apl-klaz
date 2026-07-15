package io.ktor.http;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y {
    public static final y d = new y("HTTP", 3, 0);
    public static final y e = new y("HTTP", 2, 0);
    public static final y f = new y("HTTP", 1, 1);
    public static final y g = new y("HTTP", 1, 0);
    public static final y h = new y("SPDY", 3, 0);
    public static final y i = new y("QUIC", 1, 0);
    public final String a;
    public final int b;
    public final int c;

    public y(String str, int i2, int i3) {
        this.a = str;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.a.equals(yVar.a) && this.b == yVar.b && this.c == yVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.appcompat.app.s.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + '/' + this.b + '.' + this.c;
    }
}
