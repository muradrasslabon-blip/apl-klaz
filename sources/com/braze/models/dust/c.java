package com.braze.models.dust;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g {
    public final Long a;
    public final String b;
    public final f c = f.TIME_TO_LIVE;

    public c(Long l, String str) {
        this.a = l;
        this.b = str;
    }

    @Override // com.braze.models.dust.g
    public final f a() {
        return this.c;
    }
}
