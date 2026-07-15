package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhlr extends zzhdc {
    private final zzhne zza;

    public zzhlr(zzhne zzhneVar, zzhdx zzhdxVar) {
        zze(zzhneVar, zzhdxVar);
        this.zza = zzhneVar;
    }

    private static void zze(zzhne zzhneVar, zzhdx zzhdxVar) {
        int i = zzhlp.zzb[zzhneVar.zzc().ordinal()];
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final zzhdt zza() {
        zzhne zzhneVar = this.zza;
        return new zzhlq(zzhneVar.zzg(), zzhneVar.zzd(), null);
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final Integer zzb() {
        return this.zza.zze();
    }

    public final zzhne zzc(zzhdx zzhdxVar) {
        zzhne zzhneVar = this.zza;
        zze(zzhneVar, zzhdxVar);
        return zzhneVar;
    }

    public final zziam zzd() throws GeneralSecurityException {
        zzhne zzhneVar = this.zza;
        if (zzhneVar.zzd().equals(zzhtb.RAW)) {
            return zziam.zza(new byte[0]);
        }
        if (zzhneVar.zzd().equals(zzhtb.TINK)) {
            return zzhmk.zzb(zzhneVar.zze().intValue());
        }
        if (zzhneVar.zzd().equals(zzhtb.LEGACY) || zzhneVar.zzd().equals(zzhtb.CRUNCHY)) {
            return zzhmk.zza(zzhneVar.zze().intValue());
        }
        c.m("Unknown output prefix type");
        return null;
    }
}
