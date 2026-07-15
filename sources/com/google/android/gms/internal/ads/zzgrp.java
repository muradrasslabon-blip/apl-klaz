package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgrp implements ServiceConnection {
    final /* synthetic */ zzgrv zza;

    public /* synthetic */ zzgrp(zzgrv zzgrvVar, byte[] bArr) {
        Objects.requireNonNull(zzgrvVar);
        this.zza = zzgrvVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        zzgrv zzgrvVar = this.zza;
        zzgrvVar.zzi().zza("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        zzgrvVar.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgro
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                IInterface iInterfaceZzm;
                zzgpz zzgpzVarZzb = zzgpy.zzb(iBinder);
                zzgrp zzgrpVar = this.zza;
                zzgrv zzgrvVar2 = zzgrpVar.zza;
                zzgrvVar2.zzn(zzgpzVarZzb);
                zzgrvVar2.zzi().zza("linkToDeath", new Object[0]);
                try {
                    iInterfaceZzm = zzgrvVar2.zzm();
                } catch (RemoteException e) {
                    zzgrpVar.zza.zzi().zzd(e, "linkToDeath failed", new Object[0]);
                }
                if (iInterfaceZzm == null) {
                    throw null;
                }
                iInterfaceZzm.asBinder().linkToDeath(zzgrvVar2.zzl(), 0);
                zzgrv zzgrvVar3 = zzgrpVar.zza;
                zzgrvVar3.zzk(false);
                synchronized (zzgrvVar3.zzj()) {
                    try {
                        Iterator it = zzgrvVar3.zzj().iterator();
                        while (it.hasNext()) {
                            ((Runnable) it.next()).run();
                        }
                        zzgrvVar3.zzj().clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzgrv zzgrvVar = this.zza;
        zzgrvVar.zzi().zza("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        zzgrvVar.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgrn
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgrv zzgrvVar2 = this.zza.zza;
                zzgrvVar2.zzi().zza("unlinkToDeath", new Object[0]);
                IInterface iInterfaceZzm = zzgrvVar2.zzm();
                iInterfaceZzm.getClass();
                iInterfaceZzm.asBinder().unlinkToDeath(zzgrvVar2.zzl(), 0);
                zzgrvVar2.zzn(null);
                zzgrvVar2.zzk(false);
            }
        });
    }
}
