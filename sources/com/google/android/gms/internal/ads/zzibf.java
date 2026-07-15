package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzibf extends zzibh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibf(zzibg zzibgVar) {
        super(zzibgVar.zza);
        Objects.requireNonNull(zzibgVar);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return zza().zzf;
    }
}
