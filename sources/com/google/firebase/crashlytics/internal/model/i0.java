package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public u1 g;
    public l2 h;
    public k2 i;
    public v1 j;
    public List k;
    public int l;
    public byte m;

    public final j0 a() {
        String str;
        String str2;
        u1 u1Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (u1Var = this.g) != null) {
            return new j0(str, str2, this.c, this.d, this.e, this.f, u1Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        com.braze.l1.a(com.google.android.exoplayer2.metadata.icy.b.m("Missing required properties:", sb));
        return null;
    }
}
