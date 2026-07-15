package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {
    public static final b1 b = new b1(false);
    public final boolean a;

    public b1(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && b1.class == obj.getClass() && this.a == ((b1) obj).a;
    }

    public final int hashCode() {
        return !this.a ? 1 : 0;
    }
}
