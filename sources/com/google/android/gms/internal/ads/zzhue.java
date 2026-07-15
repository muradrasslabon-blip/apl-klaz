package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhue {
    private zzhuh zza = null;
    private zzhuf zzb = null;
    private zzhug zzc = null;
    private zzhui zzd = zzhui.zzd;

    private zzhue() {
    }

    public final zzhue zza(zzhuh zzhuhVar) {
        this.zza = zzhuhVar;
        return this;
    }

    public final zzhue zzb(zzhuf zzhufVar) {
        this.zzb = zzhufVar;
        return this;
    }

    public final zzhue zzc(zzhug zzhugVar) {
        this.zzc = zzhugVar;
        return this;
    }

    public final zzhue zzd(zzhui zzhuiVar) {
        this.zzd = zzhuiVar;
        return this;
    }

    public final zzhuj zze() throws GeneralSecurityException {
        zzhuh zzhuhVar = this.zza;
        if (zzhuhVar == null) {
            c.m("signature encoding is not set");
            return null;
        }
        zzhuf zzhufVar = this.zzb;
        if (zzhufVar == null) {
            c.m("EC curve type is not set");
            return null;
        }
        zzhug zzhugVar = this.zzc;
        if (zzhugVar == null) {
            c.m("hash type is not set");
            return null;
        }
        zzhui zzhuiVar = this.zzd;
        if (zzhuiVar == null) {
            c.m("variant is not set");
            return null;
        }
        if (zzhufVar == zzhuf.zza && zzhugVar != zzhug.zza) {
            c.m("NIST_P256 requires SHA256");
            return null;
        }
        if (zzhufVar == zzhuf.zzb && zzhugVar != zzhug.zzb && zzhugVar != zzhug.zzc) {
            c.m("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (zzhufVar != zzhuf.zzc || zzhugVar == zzhug.zzc) {
            return new zzhuj(zzhuhVar, zzhufVar, zzhugVar, zzhuiVar, null);
        }
        c.m("NIST_P521 requires SHA512");
        return null;
    }

    public /* synthetic */ zzhue(byte[] bArr) {
    }
}
