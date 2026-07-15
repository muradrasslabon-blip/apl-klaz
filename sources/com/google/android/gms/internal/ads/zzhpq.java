package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhpq extends zzhpt {
    private final zzhpr zza;
    private final zziao zzb;

    private zzhpq(zzhpr zzhprVar, zziao zziaoVar) {
        this.zza = zzhprVar;
        this.zzb = zziaoVar;
    }

    public static zzhpq zzc(zzhpr zzhprVar, zziao zziaoVar) throws GeneralSecurityException {
        if (zzhprVar.zzc() == zziaoVar.zzd()) {
            return new zzhpq(zzhprVar, zziaoVar);
        }
        c.m("Key size mismatch");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhpt, com.google.android.gms.internal.ads.zzhdc
    public final /* synthetic */ zzhdt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final Integer zzb() {
        return null;
    }

    public final zziao zzd() {
        return this.zzb;
    }
}
