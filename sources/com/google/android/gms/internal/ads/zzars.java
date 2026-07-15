package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.braze.l1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzars extends zzarq {
    private int zza = 0;
    private final Context zzb;
    private final String zzc;
    private zzbdx zzd;
    private ServiceConnection zze;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzars(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.zza = r0
            android.content.Context r0 = r4.getApplicationContext()
            r3.zzb = r0
            int r0 = androidx.core.os.a.a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L25
            r2 = 33
            if (r0 < r2) goto L45
            java.lang.String r0 = android.os.Build.VERSION.CODENAME
            r0.getClass()
            java.lang.String r0 = "UpsideDownCake"
            boolean r0 = androidx.core.os.a.a(r0)
            if (r0 == 0) goto L45
        L25:
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(r1)
            r1 = 8
            if (r0 < r1) goto L45
            boolean r0 = android.os.Process.isSdkSandbox()
            if (r0 == 0) goto L40
            java.lang.Class<android.app.sdksandbox.sdkprovider.SdkSandboxController> r0 = android.app.sdksandbox.sdkprovider.SdkSandboxController.class
            java.lang.Object r4 = r4.getSystemService(r0)
            android.app.sdksandbox.sdkprovider.SdkSandboxController r4 = (android.app.sdksandbox.sdkprovider.SdkSandboxController) r4
            java.lang.String r4 = r4.getClientPackageName()
            goto L49
        L40:
            java.lang.String r4 = r4.getPackageName()
            goto L49
        L45:
            java.lang.String r4 = r4.getPackageName()
        L49:
            r3.zzc = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzars.<init>(android.content.Context):void");
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final boolean zza() {
        return (this.zza != 2 || this.zzd == null || this.zze == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final void zzb(zzart zzartVar) {
        ServiceInfo serviceInfo;
        if (zza()) {
            zzarv.zza("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            zzartVar.zza(0);
            return;
        }
        int i = this.zza;
        if (i == 1) {
            zzarv.zzb("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            zzartVar.zza(3);
            return;
        }
        if (i == 3) {
            zzarv.zzb("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            zzartVar.zza(3);
            return;
        }
        zzarv.zza("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.zzb;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.zza = 0;
            zzarv.zza("InstallReferrerClient", "Install Referrer service unavailable on device.");
            zzartVar.zza(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", UserVerificationMethods.USER_VERIFY_PATTERN).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    zzarr zzarrVar = new zzarr(this, zzartVar, null);
                    this.zze = zzarrVar;
                    try {
                        if (this.zzb.bindService(intent2, zzarrVar, 1)) {
                            zzarv.zza("InstallReferrerClient", "Service was bonded successfully.");
                            return;
                        }
                        zzarv.zzb("InstallReferrerClient", "Connection to service is blocked.");
                        this.zza = 0;
                        zzartVar.zza(1);
                        return;
                    } catch (SecurityException unused) {
                        zzarv.zzb("InstallReferrerClient", "No permission to connect to service.");
                        this.zza = 0;
                        zzartVar.zza(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        zzarv.zzb("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.zza = 0;
        zzartVar.zza(2);
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final void zzc() {
        this.zza = 3;
        if (this.zze != null) {
            zzarv.zza("InstallReferrerClient", "Unbinding from service.");
            this.zzb.unbindService(this.zze);
            this.zze = null;
        }
        this.zzd = null;
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final zzaru zzd() throws RemoteException {
        if (!zza()) {
            l1.a("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.zzc);
        try {
            return new zzaru(this.zzd.zze(bundle));
        } catch (RemoteException e) {
            zzarv.zzb("InstallReferrerClient", "RemoteException getting install referrer information");
            this.zza = 0;
            throw e;
        }
    }

    public final /* synthetic */ void zze(int i) {
        this.zza = i;
    }

    public final /* synthetic */ void zzf(zzbdx zzbdxVar) {
        this.zzd = zzbdxVar;
    }
}
