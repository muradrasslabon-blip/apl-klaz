package com.google.android.gms.internal.ads;

import com.braze.models.r;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhmy {
    private final Map zza;
    private final Map zzb;

    public /* synthetic */ zzhmy(zzhnb zzhnbVar, byte[] bArr) {
        this.zza = new HashMap(zzhnbVar.zzd());
        this.zzb = new HashMap(zzhnbVar.zze());
    }

    public final zzhmy zza(zzhmx zzhmxVar) throws GeneralSecurityException {
        byte[] bArr = null;
        if (zzhmxVar == null) {
            r.c("primitive constructor must be non-null");
            return null;
        }
        zzhmz zzhmzVar = new zzhmz(zzhmxVar.zzb(), zzhmxVar.zzc(), bArr);
        Map map = this.zza;
        if (!map.containsKey(zzhmzVar)) {
            map.put(zzhmzVar, zzhmxVar);
            return this;
        }
        zzhmx zzhmxVar2 = (zzhmx) map.get(zzhmzVar);
        if (zzhmxVar2.equals(zzhmxVar) && zzhmxVar.equals(zzhmxVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zzhmzVar.toString()));
    }

    public final zzhmy zzb(zzhnd zzhndVar) throws GeneralSecurityException {
        Map map = this.zzb;
        Class clsZza = zzhndVar.zza();
        if (!map.containsKey(clsZza)) {
            map.put(clsZza, zzhndVar);
            return this;
        }
        zzhnd zzhndVar2 = (zzhnd) map.get(clsZza);
        if (zzhndVar2.equals(zzhndVar) && zzhndVar.equals(zzhndVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsZza.toString()));
    }

    public final zzhnb zzc() {
        return new zzhnb(this, null);
    }

    public final /* synthetic */ Map zzd() {
        return this.zza;
    }

    public final /* synthetic */ Map zze() {
        return this.zzb;
    }

    private zzhmy() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public /* synthetic */ zzhmy(byte[] bArr) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }
}
