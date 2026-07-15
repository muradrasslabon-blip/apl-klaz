package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbgx implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzbgp zza;
    final /* synthetic */ zzcfk zzb;
    final /* synthetic */ zzbgz zzc;

    public zzbgx(zzbgz zzbgzVar, zzbgp zzbgpVar, zzcfk zzcfkVar) {
        this.zza = zzbgpVar;
        this.zzb = zzcfkVar;
        Objects.requireNonNull(zzbgzVar);
        this.zzc = zzbgzVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzbgz zzbgzVar = this.zzc;
        synchronized (zzbgzVar.zzf()) {
            try {
                if (zzbgzVar.zzd()) {
                    return;
                }
                zzbgzVar.zze(true);
                final zzbgo zzbgoVarZzc = zzbgzVar.zzc();
                if (zzbgoVarZzc == null) {
                    return;
                }
                zzhbs zzhbsVar = zzcff.zza;
                final zzbgp zzbgpVar = this.zza;
                final zzcfk zzcfkVar = this.zzb;
                final ListenableFuture listenableFutureSubmit = zzhbsVar.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbgw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcfk zzcfkVar2 = zzcfkVar;
                        zzbgo zzbgoVar = zzbgoVarZzc;
                        zzbgx zzbgxVar = this.zza;
                        try {
                            zzbgr zzbgrVarZzq = zzbgoVar.zzq();
                            boolean zZzp = zzbgoVar.zzp();
                            zzbgp zzbgpVar2 = zzbgpVar;
                            zzbgm zzbgmVarZzf = zZzp ? zzbgrVarZzq.zzf(zzbgpVar2) : zzbgrVarZzq.zze(zzbgpVar2);
                            if (!zzbgmVarZzf.zza()) {
                                zzcfkVar2.zzd(new RuntimeException("No entry contents."));
                                zzbgxVar.zzc.zzb();
                                return;
                            }
                            zzbgu zzbguVar = new zzbgu(zzbgxVar, zzbgmVarZzf.zzb(), 1);
                            int i = zzbguVar.read();
                            if (i == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            zzbguVar.unread(i);
                            zzcfkVar2.zzc(zzbhb.zza(zzbguVar, zzbgmVarZzf.zzd(), zzbgmVarZzf.zzg(), zzbgmVarZzf.zzf(), zzbgmVarZzf.zze()));
                        } catch (RemoteException e) {
                            e = e;
                            Throwable th = e;
                            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", th);
                            zzcfkVar2.zzd(th);
                            zzbgxVar.zzc.zzb();
                        } catch (IOException e2) {
                            e = e2;
                            Throwable th2 = e;
                            int i22 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", th2);
                            zzcfkVar2.zzd(th2);
                            zzbgxVar.zzc.zzb();
                        }
                    }
                });
                zzcfkVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbgv
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        if (zzcfkVar.isCancelled()) {
                            listenableFutureSubmit.cancel(true);
                        }
                    }
                }, zzcff.zzh);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
