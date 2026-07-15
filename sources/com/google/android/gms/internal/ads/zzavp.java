package com.google.android.gms.internal.ads;

import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzavp implements Supplier {
    private final /* synthetic */ int zzc;
    public static final /* synthetic */ zzavp zzb = new zzavp(1);
    static final /* synthetic */ zzavp zza = new zzavp(0);

    private /* synthetic */ zzavp(int i) {
        this.zzc = i;
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return this.zzc != 0 ? zzawf.zza(null) : new zzavs();
    }
}
