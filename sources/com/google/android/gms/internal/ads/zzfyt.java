package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.adyen.checkout.components.core.Address;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.exoplayer2.metadata.icy.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfyt extends zzfyz {
    private final String zzb;
    private final int zzc;
    private final int zzd;

    public /* synthetic */ zzfyt(String str, boolean z, int i, zzfyr zzfyrVar, int i2, byte[] bArr) {
        this.zzb = str;
        this.zzc = i;
        this.zzd = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfyz) {
            zzfyz zzfyzVar = (zzfyz) obj;
            if (this.zzb.equals(zzfyzVar.zza())) {
                zzfyzVar.zzb();
                int i = this.zzc;
                int iZzd = zzfyzVar.zzd();
                if (i == 0) {
                    throw null;
                }
                if (i == iZzd) {
                    zzfyzVar.zzc();
                    int i2 = this.zzd;
                    int iZze = zzfyzVar.zze();
                    if (i2 == 0) {
                        throw null;
                    }
                    if (iZze == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() ^ 1000003;
        int i = this.zzc;
        if (i == 0) {
            throw null;
        }
        int i2 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i;
        if (this.zzd != 0) {
            return (i2 * (-721379959)) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i = this.zzc;
        String str = Address.ADDRESS_NULL_PLACEHOLDER;
        String str2 = i != 1 ? i != 2 ? i != 3 ? i != 4 ? Address.ADDRESS_NULL_PLACEHOLDER : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        if (this.zzd == 1) {
            str = "READ_AND_WRITE";
        }
        String str3 = this.zzb;
        StringBuilder sb = new StringBuilder(str.length() + b.e(i.a(73, str3), 52, str2) + 1);
        c.A(sb, "FileComplianceOptions{fileOwner=", str3, ", hasDifferentDmaOwner=false, fileChecks=", str2);
        return c.k(sb, ", multipleProductIdGroupsResolver=null, filePurpose=", str, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzfyz
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfyz
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfyz
    public final zzfyr zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfyz
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfyz
    public final int zze() {
        return this.zzd;
    }
}
