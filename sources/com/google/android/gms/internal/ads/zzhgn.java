package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhgn extends zzhek {
    private final zzhgp zza;
    private final zziam zzb;
    private final Integer zzc;

    private zzhgn(zzhgp zzhgpVar, zziam zziamVar, Integer num) {
        this.zza = zzhgpVar;
        this.zzb = zziamVar;
        this.zzc = num;
    }

    public static zzhgn zzd(zzhgp zzhgpVar, Integer num) throws GeneralSecurityException {
        zziam zziamVarZza;
        if (zzhgpVar.zzd() == zzhgo.zza) {
            if (num == null) {
                c.m("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            zziamVarZza = zziam.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (zzhgpVar.zzd() != zzhgo.zzb) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(zzhgpVar.zzd().toString()));
            }
            if (num != null) {
                c.m("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            zziamVarZza = zziam.zza(new byte[0]);
        }
        return new zzhgn(zzhgpVar, zziamVarZza, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhek, com.google.android.gms.internal.ads.zzhdc
    public final /* synthetic */ zzhdt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final Integer zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    public final zziam zzc() {
        return this.zzb;
    }

    public final zzhgp zze() {
        return this.zza;
    }
}
