package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.exoplayer2.extractor.mp3.c;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class IndoorLevel {
    private final com.google.android.gms.internal.maps.zzad zza;

    public IndoorLevel(com.google.android.gms.internal.maps.zzad zzadVar) {
        this.zza = (com.google.android.gms.internal.maps.zzad) Preconditions.checkNotNull(zzadVar);
    }

    public void activate() {
        try {
            this.zza.zzg();
        } catch (RemoteException e) {
            c.l(e);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IndoorLevel)) {
            return false;
        }
        try {
            return this.zza.zzh(((IndoorLevel) obj).zza);
        } catch (RemoteException e) {
            c.l(e);
            return false;
        }
    }

    public String getName() {
        try {
            return this.zza.zze();
        } catch (RemoteException e) {
            c.l(e);
            return null;
        }
    }

    public String getShortName() {
        try {
            return this.zza.zzf();
        } catch (RemoteException e) {
            c.l(e);
            return null;
        }
    }

    public int hashCode() {
        try {
            return this.zza.zzd();
        } catch (RemoteException e) {
            c.l(e);
            return 0;
        }
    }
}
