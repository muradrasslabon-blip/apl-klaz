package com.google.android.gms.internal.ads;

import androidx.compose.material.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhlq extends zzhdt {
    private final String zza;
    private final zzhtb zzb;

    public /* synthetic */ zzhlq(String str, zzhtb zzhtbVar, byte[] bArr) {
        this.zza = str;
        this.zzb = zzhtbVar;
    }

    public final String toString() {
        String str = this.zza;
        int iOrdinal = this.zzb.ordinal();
        return c.i("(typeUrl=", str, ", outputPrefixType=", iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzb != zzhtb.RAW;
    }
}
