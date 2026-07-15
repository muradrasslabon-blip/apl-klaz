package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.Address;
import com.braze.l1;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
class zzgbt {
    static final String zza = new UUID(0, 0).toString();
    final zzgbs zzb;
    final zzgbr zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;

    public zzgbt(Context context, String str, String str2, String str3) {
        this.zzb = zzgbs.zza(context);
        this.zzc = zzgbr.zza(context);
        this.zzd = str;
        this.zze = str.concat("_3p");
        this.zzf = str2;
        this.zzg = str2.concat("_3p");
        this.zzh = str3;
    }

    private final String zzh(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            return UUID.nameUUIDFromBytes(c.k(new StringBuilder(str2.length() + str.length() + str3.length()), str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        String str4 = this.zzh;
        String str5 = str2 == null ? Address.ADDRESS_NULL_PLACEHOLDER : "not null";
        int length = str5.length();
        String str6 = str3 == null ? Address.ADDRESS_NULL_PLACEHOLDER : "not null";
        StringBuilder sb = new StringBuilder(str6.length() + length + 120);
        c.A(sb, str4, ": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ", str5, ", hashKey is ");
        q0.c(str6, sb);
        return null;
    }

    public final zzgbq zza(String str, String str2, long j, boolean z) throws IOException {
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(zza)) {
                    String strZze = zze(true);
                    String strZzc = this.zzb.zzc("paid_3p_hash_key", null);
                    if (strZze != null && strZzc != null && !strZze.equals(zzh(str, str2, strZzc))) {
                        return zzb(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new zzgbq();
        }
        boolean z2 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            l1.a(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        long jZzd = zzd(z2);
        if (jZzd != -1) {
            if (jCurrentTimeMillis < jZzd) {
                this.zzb.zzb(z2 ? this.zzg : this.zzf, Long.valueOf(jCurrentTimeMillis));
            } else if (jCurrentTimeMillis >= jZzd + j) {
                return zzb(str, str2);
            }
        }
        String strZze2 = zze(z2);
        return (strZze2 != null || z) ? new zzgbq(strZze2, zzd(z2)) : zzb(str, str2);
    }

    public final zzgbq zzb(String str, String str2) throws IOException {
        if (str == null) {
            return zzf(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.zzb.zzb("paid_3p_hash_key", string);
        return zzf(zzh(str, str2, string), true);
    }

    public final void zzc(boolean z) throws IOException {
        String str = z ? this.zzg : this.zzf;
        zzgbs zzgbsVar = this.zzb;
        zzgbsVar.zzf(str);
        zzgbsVar.zzf(z ? this.zze : this.zzd);
    }

    public final long zzd(boolean z) {
        return this.zzb.zzd(z ? this.zzg : this.zzf, -1L);
    }

    public final String zze(boolean z) {
        return this.zzb.zzc(z ? this.zze : this.zzd, null);
    }

    public final zzgbq zzf(String str, boolean z) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            l1.a(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        zzgbs zzgbsVar = this.zzb;
        zzgbsVar.zzb(z ? this.zzg : this.zzf, Long.valueOf(jCurrentTimeMillis));
        zzgbsVar.zzb(z ? this.zze : this.zzd, str);
        return new zzgbq(str, jCurrentTimeMillis);
    }

    public final boolean zzg(boolean z) {
        return this.zzb.zzg(this.zzd);
    }
}
