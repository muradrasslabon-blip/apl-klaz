package com.braze.models.dust;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g {
    public final long a;
    public final String b;
    public final f c = f.DISCONNECT_AND_RETRY;

    public b(long j, String str) {
        this.a = j;
        this.b = str;
    }

    @Override // com.braze.models.dust.g
    public final f a() {
        return this.c;
    }
}
