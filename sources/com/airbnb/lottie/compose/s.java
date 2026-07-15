package com.airbnb.lottie.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public final int a;

    public /* synthetic */ s(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.a == ((s) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.m(this.a, "RawRes(resId=", ")");
    }
}
