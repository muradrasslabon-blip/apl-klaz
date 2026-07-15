package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfal implements zzfby {
    private final ApplicationInfo zza;
    private final PackageInfo zzb;
    private final Context zzc;

    public zzfal(ApplicationInfo applicationInfo, PackageInfo packageInfo, Context context) {
        this.zza = applicationInfo;
        this.zzb = packageInfo;
        this.zzc = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    @Override // com.google.android.gms.internal.ads.zzfby
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.common.util.concurrent.ListenableFuture zza() {
        /*
            r8 = this;
            android.content.pm.ApplicationInfo r0 = r8.zza
            java.lang.String r2 = r0.packageName
            android.content.pm.PackageInfo r0 = r8.zzb
            r1 = 0
            if (r0 != 0) goto Lb
            r3 = r1
            goto L11
        Lb:
            int r3 = r0.versionCode
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L11:
            if (r0 != 0) goto L15
            r4 = r1
            goto L18
        L15:
            java.lang.String r0 = r0.versionName
            r4 = r0
        L18:
            android.content.Context r0 = r8.zzc     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            com.google.android.gms.internal.ads.zzfzw r5 = com.google.android.gms.ads.internal.util.zzs.zza     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            com.google.android.gms.common.wrappers.PackageManagerWrapper r0 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            java.lang.CharSequence r0 = r0.getApplicationLabel(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            r5 = r0
            goto L2b
        L2a:
            r5 = r1
        L2b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r6 = 30
            if (r0 < r6) goto L81
            com.google.android.gms.internal.ads.zzbhv r0 = com.google.android.gms.internal.ads.zzbie.zzoj
            com.google.android.gms.internal.ads.zzbic r6 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r6.zzd(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L81
            android.content.Context r8 = r8.zzc     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7e
            android.content.pm.PackageManager r8 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7e
            android.content.pm.InstallSourceInfo r8 = r8.getInstallSourceInfo(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7e
            if (r8 == 0) goto L81
            java.lang.String r6 = r8.getInstallingPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7e
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            if (r0 == 0) goto L63
            java.lang.String r0 = "No installing package name found"
            com.google.android.gms.ads.internal.util.zze.zza(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L60
            r6 = r1
            goto L63
        L60:
            r0 = move-exception
            r8 = r0
            goto L7c
        L63:
            java.lang.String r8 = r8.getInitiatingPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7a
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L74
            if (r0 == 0) goto L76
            java.lang.String r0 = "No initiating package name found"
            com.google.android.gms.ads.internal.util.zze.zza(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L74
        L72:
            r7 = r1
            goto L8f
        L74:
            r0 = move-exception
            goto L78
        L76:
            r7 = r8
            goto L8f
        L78:
            r1 = r8
            goto L85
        L7a:
            r0 = move-exception
            goto L85
        L7c:
            r0 = r8
            goto L85
        L7e:
            r0 = move-exception
            r8 = r0
            goto L84
        L81:
            r6 = r1
            r7 = r6
            goto L8f
        L84:
            r6 = r1
        L85:
            java.lang.String r8 = "PackageInfoSignalSource.getInstallSourceInfo"
            com.google.android.gms.internal.ads.zzcer r7 = com.google.android.gms.ads.internal.zzt.zzh()
            r7.zzg(r0, r8)
            goto L72
        L8f:
            com.google.android.gms.internal.ads.zzfam r1 = new com.google.android.gms.internal.ads.zzfam
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.google.common.util.concurrent.ListenableFuture r8 = com.google.android.gms.internal.ads.zzhbi.zza(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfal.zza():com.google.common.util.concurrent.ListenableFuture");
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final int zzb() {
        return 29;
    }
}
