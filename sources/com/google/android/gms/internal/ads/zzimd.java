package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzimd {
    final LinkedHashMap zza;

    public zzimd(int i) {
        this.zza = zzimf.zzc(i);
    }

    public final zzimd zza(Object obj, zzimr zzimrVar) {
        zzimq.zza(obj, "key");
        zzimq.zza(zzimrVar, "provider");
        this.zza.put(obj, zzimrVar);
        return this;
    }
}
