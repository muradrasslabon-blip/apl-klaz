package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.l;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbjd extends l {
    public static final /* synthetic */ int zza = 0;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private Context zzc;
    private zzdyz zzd;
    private CustomTabsSession zze;
    private CustomTabsClient zzf;

    private final void zzf(Context context) {
        String strB;
        if (this.zzf != null || context == null || (strB = CustomTabsClient.b(context, null)) == null || strB.equals(context.getPackageName())) {
            return;
        }
        CustomTabsClient.a(context, strB, this);
    }

    @Override // androidx.browser.customtabs.l
    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        this.zzf = customTabsClient;
        customTabsClient.d();
        this.zze = customTabsClient.c(new zzbja(this), null);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zzf = null;
        this.zze = null;
    }

    public final void zza(Context context, zzdyz zzdyzVar) {
        if (this.zzb.getAndSet(true)) {
            return;
        }
        this.zzc = context;
        this.zzd = zzdyzVar;
        zzf(context);
    }

    public final CustomTabsSession zzb() {
        if (this.zze == null) {
            zzcff.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbjc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzd();
                }
            });
        }
        return this.zze;
    }

    public final void zzc(final int i) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zzfz)).booleanValue() || this.zzd == null) {
            return;
        }
        zzcff.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbjb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zze(i);
            }
        });
    }

    public final /* synthetic */ void zzd() {
        zzf(this.zzc);
    }

    public final /* synthetic */ void zze(int i) {
        zzdyz zzdyzVar = this.zzd;
        if (zzdyzVar != null) {
            zzdyy zzdyyVarZza = zzdyzVar.zza();
            zzdyyVarZza.zzc("action", "cct_nav");
            zzdyyVarZza.zzc("cct_navs", String.valueOf(i));
            zzdyyVarZza.zzd();
        }
    }
}
