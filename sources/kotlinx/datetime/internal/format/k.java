package kotlinx.datetime.internal.format;

import kotlinx.datetime.format.w0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends a {
    public final r a;
    public final String b;
    public final Object c;

    public k(r rVar, kotlinx.datetime.internal.a aVar, int i) {
        String str = rVar.b;
        aVar = (i & 4) != 0 ? null : aVar;
        str.getClass();
        this.a = rVar;
        this.b = str;
        this.c = aVar;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final r a() {
        return this.a;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final Object b() {
        return this.c;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final String c() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.a
    public final w0 d() {
        return null;
    }
}
