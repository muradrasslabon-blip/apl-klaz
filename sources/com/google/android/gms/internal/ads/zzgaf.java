package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgaf extends zzidl implements zzifd {
    public /* synthetic */ zzgaf(byte[] bArr) {
        super(zzgah.zzb);
    }

    public final zzgaf zza(String str) {
        str.getClass();
        zzbg();
        ((zzgah) this.zza).zze().remove(str);
        return this;
    }

    public final Map zzb() {
        return Collections.unmodifiableMap(((zzgah) this.zza).zzb());
    }

    public final zzgaf zzc(String str, zzgad zzgadVar) {
        str.getClass();
        zzgadVar.getClass();
        zzbg();
        ((zzgah) this.zza).zze().put(str, zzgadVar);
        return this;
    }

    private zzgaf() {
        throw null;
    }
}
