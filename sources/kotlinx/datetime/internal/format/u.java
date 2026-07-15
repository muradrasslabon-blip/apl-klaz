package kotlinx.datetime.internal.format;

import kotlinx.datetime.format.w0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends a {
    public final r a;
    public final int b;
    public final int c;
    public final String d;
    public final Integer e;
    public final w0 f;
    public final int g;

    public u(r rVar, int i, int i2, w0 w0Var, int i3) {
        int i4;
        String str = rVar.b;
        Integer num = (i3 & 16) != 0 ? null : 0;
        w0Var = (i3 & 32) != 0 ? null : w0Var;
        str.getClass();
        this.a = rVar;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = num;
        this.f = w0Var;
        if (i2 < 10) {
            i4 = 1;
        } else if (i2 < 100) {
            i4 = 2;
        } else {
            if (i2 >= 1000) {
                com.google.gson.internal.b.n(androidx.appcompat.app.s.m(i2, "Max value ", " is too large"));
                throw null;
            }
            i4 = 3;
        }
        this.g = i4;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final r a() {
        return this.a;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final Object b() {
        return this.e;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final String c() {
        return this.d;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final w0 d() {
        return this.f;
    }
}
