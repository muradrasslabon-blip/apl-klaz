package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 {
    public long a;
    public String b;
    public d2 c;
    public e2 d;
    public f2 e;
    public i2 f;
    public byte g;

    public final p0 a() {
        String str;
        d2 d2Var;
        e2 e2Var;
        if (this.g == 1 && (str = this.b) != null && (d2Var = this.c) != null && (e2Var = this.d) != null) {
            return new p0(this.a, str, d2Var, e2Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.g) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        com.braze.l1.a(com.google.android.exoplayer2.metadata.icy.b.m("Missing required properties:", sb));
        return null;
    }
}
