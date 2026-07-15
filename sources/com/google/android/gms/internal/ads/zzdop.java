package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdop extends zzblo {
    private final zzdph zza;
    private IObjectWrapper zzb;

    public zzdop(zzdph zzdphVar) {
        this.zza = zzdphVar;
    }

    private static float zzb(IObjectWrapper iObjectWrapper) {
        Drawable drawable;
        return (iObjectWrapper == null || (drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapper)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) ? BitmapDescriptorFactory.HUE_RED : drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final float zze() {
        zzcms zzcmsVarZzN;
        int i;
        int i2;
        zzdph zzdphVar = this.zza;
        if (zzdphVar.zzab() != BitmapDescriptorFactory.HUE_RED) {
            return zzdphVar.zzab();
        }
        if (zzdphVar.zzy() != null) {
            try {
                return zzdphVar.zzy().zzm();
            } catch (RemoteException e) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Remote exception getting video controller aspect ratio.", e);
                return BitmapDescriptorFactory.HUE_RED;
            }
        }
        IObjectWrapper iObjectWrapper = this.zzb;
        if (iObjectWrapper != null) {
            return zzb(iObjectWrapper);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zznN)).booleanValue() && zzdphVar.zzU() != null && (zzcmsVarZzN = zzdphVar.zzU().zzN()) != null && (i = zzcmsVarZzN.zzb) >= 0 && (i2 = zzcmsVarZzN.zza) > 0) {
            return i / i2;
        }
        zzbls zzblsVarZzD = zzdphVar.zzD();
        if (zzblsVarZzD == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float fZze = (zzblsVarZzD.zze() == -1 || zzblsVarZzD.zzf() == -1) ? 0.0f : zzblsVarZzD.zze() / zzblsVarZzD.zzf();
        return fZze == BitmapDescriptorFactory.HUE_RED ? zzb(zzblsVarZzD.zzb()) : fZze;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zzf(IObjectWrapper iObjectWrapper) {
        this.zzb = iObjectWrapper;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final IObjectWrapper zzg() {
        IObjectWrapper iObjectWrapper = this.zzb;
        if (iObjectWrapper != null) {
            return iObjectWrapper;
        }
        zzbls zzblsVarZzD = this.zza.zzD();
        if (zzblsVarZzD == null) {
            return null;
        }
        return zzblsVarZzD.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final float zzh() {
        zzdph zzdphVar = this.zza;
        return zzdphVar.zzy() != null ? zzdphVar.zzy().zzj() : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final float zzi() {
        zzdph zzdphVar = this.zza;
        return zzdphVar.zzy() != null ? zzdphVar.zzy().zzk() : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final com.google.android.gms.ads.internal.client.zzea zzj() {
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final boolean zzk() {
        return this.zza.zzy() != null;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final boolean zzl() {
        return this.zza.zzV();
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zzm(zzbmx zzbmxVar) {
        zzdph zzdphVar = this.zza;
        if (zzdphVar.zzy() instanceof zzclo) {
            ((zzclo) zzdphVar.zzy()).zzv(zzbmxVar);
        }
    }
}
