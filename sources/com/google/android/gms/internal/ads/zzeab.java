package com.google.android.gms.internal.ads;

import androidx.appcompat.app.s;
import androidx.compose.material.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzeab extends zzeaf {
    private final long zza;
    private final int zzb;

    public /* synthetic */ zzeab(long j, int i, byte[] bArr) {
        this.zza = j;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeaf) {
            zzeaf zzeafVar = (zzeaf) obj;
            if (this.zza == zzeafVar.zza() && this.zzb == zzeafVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.zza;
        return this.zzb ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 34 + String.valueOf(i).length() + 1);
        c.y(sb, "OnDeviceStorageKey{id=", j, ", eventType=");
        return s.n(i, "}", sb);
    }

    @Override // com.google.android.gms.internal.ads.zzeaf
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzeaf
    public final int zzb() {
        return this.zzb;
    }
}
