package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.amazon.device.ads.DtbConstants;
import com.google.android.exoplayer2.metadata.icy.b;
import com.google.common.collect.e0;
import com.google.common.collect.i0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrz {
    private final String zza;
    private String zzb = "files";
    private String zzc = "common";
    private final Account zzd = zzsa.zza;
    private String zze = "";
    private final e0 zzf = i0.k();

    public /* synthetic */ zzrz(Context context, byte[] bArr) {
        zzsq.zza(context != null, "Context cannot be null", new Object[0]);
        this.zza = context.getPackageName();
    }

    public final zzrz zza() {
        zzsa.zzb("directboot-files");
        this.zzb = "directboot-files";
        return this;
    }

    public final zzrz zzb(String str) {
        zzsa.zzc(str);
        this.zzc = str;
        return this;
    }

    public final zzrz zzc(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        int i = zzsa.zzb;
        this.zze = str;
        return this;
    }

    public final Uri zzd() {
        String strK;
        String str = this.zzb;
        String str2 = this.zzc;
        Account account = zzrv.zza;
        Account account2 = this.zzd;
        zzsq.zza(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        zzsq.zza(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        zzsq.zza(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (zzrv.zza.equals(account2)) {
            strK = "shared";
        } else {
            String str3 = account2.type;
            String str4 = account2.name;
            strK = c.k(new StringBuilder(i.a(1, str3) + String.valueOf(str4).length()), str3, ":", str4);
        }
        String str5 = this.zze;
        StringBuilder sb = new StringBuilder(b.e(b.e(String.valueOf(str).length() + 2, 1, String.valueOf(str2)), 1, strK) + String.valueOf(str5).length());
        c.A(sb, "/", str, "/", str2);
        return new Uri.Builder().scheme(DtbConstants.NATIVE_OS_NAME).authority(this.zza).path(c.l(sb, "/", strK, "/", str5)).encodedFragment(zzsp.zzb(this.zzf.d())).build();
    }
}
