package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfmx {
    private final zzfmb zza;
    private final zzfmu zzb;
    private final zzflx zzc;
    private zzfnd zze;
    private int zzf = 1;
    private final ArrayDeque zzd = new ArrayDeque();

    public zzfmx(zzfmb zzfmbVar, zzflx zzflxVar, zzfmu zzfmuVar) {
        this.zza = zzfmbVar;
        this.zzc = zzflxVar;
        this.zzb = zzfmuVar;
        zzflxVar.zza(new zzflw() { // from class: com.google.android.gms.internal.ads.zzfmw
            @Override // com.google.android.gms.internal.ads.zzflw
            public final /* synthetic */ void zza() {
                this.zza.zzc();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        r3 = new com.google.android.gms.internal.ads.zzfnd(r4.zza, r4.zzb, r0);
        r4.zze = r3;
        r3.zza(new com.google.android.gms.internal.ads.zzfms(r4, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void zzd() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.zzbhv r0 = com.google.android.gms.internal.ads.zzbie.zzhk     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzbic r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r0 = r1.zzd(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L2e
            com.google.android.gms.internal.ads.zzcer r0 = com.google.android.gms.ads.internal.zzt.zzh()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.ads.internal.util.zzg r0 = r0.zzo()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzcem r0 = r0.zzi()     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r0.zzi()     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2e
            java.util.ArrayDeque r0 = r4.zzd     // Catch: java.lang.Throwable -> L2c
            r0.clear()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r4)
            return
        L2c:
            r0 = move-exception
            goto L6d
        L2e:
            boolean r0 = r4.zzi()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L6b
        L34:
            java.util.ArrayDeque r0 = r4.zzd     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r1 != 0) goto L6b
            java.lang.Object r0 = r0.pollFirst()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfmv r0 = (com.google.android.gms.internal.ads.zzfmv) r0     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L56
            com.google.android.gms.internal.ads.zzfml r1 = r0.zzb()     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L34
            com.google.android.gms.internal.ads.zzfmb r1 = r4.zza     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfml r2 = r0.zzb()     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r1.zzc(r2)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L34
        L56:
            com.google.android.gms.internal.ads.zzfmb r1 = r4.zza     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfmu r2 = r4.zzb     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfnd r3 = new com.google.android.gms.internal.ads.zzfnd     // Catch: java.lang.Throwable -> L2c
            r3.<init>(r1, r2, r0)     // Catch: java.lang.Throwable -> L2c
            r4.zze = r3     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfms r1 = new com.google.android.gms.internal.ads.zzfms     // Catch: java.lang.Throwable -> L2c
            r1.<init>(r4, r0)     // Catch: java.lang.Throwable -> L2c
            r3.zza(r1)     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r4)
            return
        L6b:
            monitor-exit(r4)
            return
        L6d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfmx.zzd():void");
    }

    private final synchronized boolean zzi() {
        return this.zze == null;
    }

    public final synchronized void zza(zzfmv zzfmvVar) {
        this.zzd.add(zzfmvVar);
    }

    public final synchronized ListenableFuture zzb(zzfmv zzfmvVar) {
        this.zzf = 2;
        if (zzi()) {
            return null;
        }
        return this.zze.zzb(zzfmvVar);
    }

    public final /* synthetic */ void zzc() {
        synchronized (this) {
            this.zzf = 1;
            zzd();
        }
    }

    public final /* synthetic */ ArrayDeque zze() {
        return this.zzd;
    }

    public final /* synthetic */ void zzf(zzfnd zzfndVar) {
        this.zze = null;
    }

    public final /* synthetic */ int zzg() {
        return this.zzf;
    }
}
