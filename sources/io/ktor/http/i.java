package io.ktor.http;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements b0 {
    public static final i c = new i();

    @Override // io.ktor.util.n
    public final Set a() {
        return kotlin.collections.i0.a;
    }

    @Override // io.ktor.util.n
    public final boolean b() {
        return true;
    }

    @Override // io.ktor.util.n
    public final List e(String str) {
        str.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b0) && ((b0) obj).isEmpty();
    }

    @Override // io.ktor.util.n
    public final boolean isEmpty() {
        return true;
    }

    @Override // io.ktor.util.n
    public final Set names() {
        return kotlin.collections.i0.a;
    }

    public final String toString() {
        return "Parameters " + kotlin.collections.i0.a;
    }
}
