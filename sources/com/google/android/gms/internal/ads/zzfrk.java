package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Clock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfrk {
    private final zzeor zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final Context zze;
    private final zzfkf zzf;
    private final zzfkg zzg;
    private final Clock zzh;
    private final zzbai zzi;

    public zzfrk(zzeor zzeorVar, VersionInfoParcel versionInfoParcel, String str, String str2, Context context, zzfkf zzfkfVar, zzfkg zzfkgVar, Clock clock, zzbai zzbaiVar) {
        this.zza = zzeorVar;
        this.zzb = versionInfoParcel.afmaVersion;
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = zzfkfVar;
        this.zzg = zzfkgVar;
        this.zzh = clock;
        this.zzi = zzbaiVar;
    }

    public static String zzd(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzg(String str) {
        return TextUtils.isEmpty(str) ? "" : com.google.android.gms.ads.internal.util.client.zzl.zzj() ? "fakeForAdDebugLog" : str;
    }

    public final List zza(zzfke zzfkeVar, zzfjt zzfjtVar, List list) {
        return zzb(zzfkeVar, zzfjtVar, false, "", "", list, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List zzb(com.google.android.gms.internal.ads.zzfke r17, com.google.android.gms.internal.ads.zzfjt r18, boolean r19, java.lang.String r20, java.lang.String r21, java.util.List r22, com.google.android.gms.internal.ads.zzdbb r23, com.google.android.gms.internal.ads.zzces r24) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfrk.zzb(com.google.android.gms.internal.ads.zzfke, com.google.android.gms.internal.ads.zzfjt, boolean, java.lang.String, java.lang.String, java.util.List, com.google.android.gms.internal.ads.zzdbb, com.google.android.gms.internal.ads.zzces):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060 A[LOOP:0: B:13:0x005a->B:15:0x0060, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List zzc(com.google.android.gms.internal.ads.zzfjt r11, java.util.List r12, com.google.android.gms.internal.ads.zzcbd r13) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.common.util.Clock r1 = r10.zzh
            long r1 = r1.currentTimeMillis()
            java.lang.String r3 = r13.zzb()     // Catch: android.os.RemoteException -> Lab
            int r13 = r13.zzc()     // Catch: android.os.RemoteException -> Lab
            java.lang.String r13 = java.lang.Integer.toString(r13)     // Catch: android.os.RemoteException -> Lab
            com.google.android.gms.internal.ads.zzbhv r4 = com.google.android.gms.internal.ads.zzbie.zzeu
            com.google.android.gms.internal.ads.zzbic r5 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r4 = r5.zzd(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L39
            com.google.android.gms.internal.ads.zzfkg r4 = r10.zzg
            if (r4 != 0) goto L32
            com.google.android.gms.internal.ads.zzgsu r4 = com.google.android.gms.internal.ads.zzgsu.zzc()
            goto L3c
        L32:
            com.google.android.gms.internal.ads.zzfkf r4 = r4.zza
        L34:
            com.google.android.gms.internal.ads.zzgsu r4 = com.google.android.gms.internal.ads.zzgsu.zzd(r4)
            goto L3c
        L39:
            com.google.android.gms.internal.ads.zzfkf r4 = r10.zzf
            goto L34
        L3c:
            com.google.android.gms.internal.ads.zzfrj r5 = com.google.android.gms.internal.ads.zzfrj.zza
            com.google.android.gms.internal.ads.zzgsu r5 = r4.zzb(r5)
            java.lang.String r6 = ""
            java.lang.Object r5 = r5.zza(r6)
            java.lang.String r5 = (java.lang.String) r5
            com.google.android.gms.internal.ads.zzfri r7 = com.google.android.gms.internal.ads.zzfri.zza
            com.google.android.gms.internal.ads.zzgsu r4 = r4.zzb(r7)
            java.lang.Object r4 = r4.zza(r6)
            java.lang.String r4 = (java.lang.String) r4
            java.util.Iterator r12 = r12.iterator()
        L5a:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto Laa
            java.lang.Object r6 = r12.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = android.net.Uri.encode(r5)
            java.lang.String r8 = "@gw_rwd_userid@"
            java.lang.String r6 = zzd(r6, r8, r7)
            java.lang.String r7 = android.net.Uri.encode(r4)
            java.lang.String r8 = "@gw_rwd_custom_data@"
            java.lang.String r6 = zzd(r6, r8, r7)
            java.lang.String r7 = java.lang.Long.toString(r1)
            java.lang.String r8 = "@gw_tmstmp@"
            java.lang.String r6 = zzd(r6, r8, r7)
            java.lang.String r7 = android.net.Uri.encode(r3)
            java.lang.String r8 = "@gw_rwd_itm@"
            java.lang.String r6 = zzd(r6, r8, r7)
            java.lang.String r7 = "@gw_rwd_amt@"
            java.lang.String r6 = zzd(r6, r7, r13)
            java.lang.String r7 = r10.zzb
            java.lang.String r8 = "@gw_sdkver@"
            java.lang.String r6 = zzd(r6, r8, r7)
            android.content.Context r7 = r10.zze
            boolean r8 = r11.zzW
            java.util.Map r9 = r11.zzaw
            java.lang.String r6 = com.google.android.gms.internal.ads.zzcdp.zza(r6, r7, r8, r9)
            r0.add(r6)
            goto L5a
        Laa:
            return r0
        Lab:
            r10 = move-exception
            int r11 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r11 = "Unable to determine award type and amount."
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r11, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfrk.zzc(com.google.android.gms.internal.ads.zzfjt, java.util.List, com.google.android.gms.internal.ads.zzcbd):java.util.List");
    }
}
