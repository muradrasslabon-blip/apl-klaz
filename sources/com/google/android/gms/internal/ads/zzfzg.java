package com.google.android.gms.internal.ads;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfzg implements Closeable {
    public static zzfzs zza() {
        return new zzfzs();
    }

    public static zzfzs zzb(zzgto<Integer> zzgtoVar, zzgto<Integer> zzgtoVar2, zzfzi zzfziVar) {
        return new zzfzs(zzgtoVar, zzgtoVar2, zzfziVar);
    }

    public static zzfzs zzc(final int i, zzfzi zzfziVar) {
        return new zzfzs(new zzgto() { // from class: com.google.android.gms.internal.ads.zzfzf
            @Override // com.google.android.gms.internal.ads.zzgto
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i);
            }
        }, zzfze.zza, zzfziVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer zzf() {
        return -1;
    }
}
