package com.microsoft.clarity.helpers;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 {
    public final String a;
    public int b;
    public double c;
    public double d;
    public double e;
    public double f;
    public double g;

    public e0(String str) {
        this.a = str;
    }

    public final void a(double d) {
        if (this.b == 0) {
            this.e = d;
            this.d = d;
        } else {
            this.e = Math.min(d, this.e);
            this.d = Math.max(d, this.d);
        }
        int i = this.b + 1;
        this.b = i;
        this.c += d;
        double d2 = this.f;
        double d3 = d - d2;
        double d4 = (d3 / ((double) i)) + d2;
        this.f = d4;
        this.g = (d3 * (d - d4)) + this.g;
    }
}
