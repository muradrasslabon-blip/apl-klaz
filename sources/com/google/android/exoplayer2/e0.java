package com.google.android.exoplayer2;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {
    public final String a;
    public final d0 b;
    public final c0 c;
    public final g0 d;
    public final b0 e;

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        g0 g0Var = g0.s;
    }

    public e0(String str, b0 b0Var, d0 d0Var, c0 c0Var, g0 g0Var) {
        this.a = str;
        this.b = d0Var;
        this.c = c0Var;
        this.d = g0Var;
        this.e = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return com.google.android.exoplayer2.util.v.a(this.a, e0Var.a) && this.e.equals(e0Var.e) && com.google.android.exoplayer2.util.v.a(this.b, e0Var.b) && this.c.equals(e0Var.c) && com.google.android.exoplayer2.util.v.a(this.d, e0Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        d0 d0Var = this.b;
        return this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (d0Var != null ? d0Var.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
