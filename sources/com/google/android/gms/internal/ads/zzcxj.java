package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcxj implements zzcxk {
    private final Map zza;

    public zzcxj(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzcxk
    public final zzelg zza(int i, String str) {
        return (zzelg) this.zza.get(str);
    }
}
