package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class a1 {
    public static final z0 Companion = new z0();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ a1(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            kotlinx.serialization.internal.z0.j(i, 1, y0.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && this.a == ((a1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return androidx.camera.camera2.adapter.b0.e(new StringBuilder("Time(ms="), this.a, ')');
    }

    public a1(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
