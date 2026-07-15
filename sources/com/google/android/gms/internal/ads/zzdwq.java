package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.ads.mediationtestsuite.dataobjects.AdUnit;
import com.google.android.exoplayer2.extractor.mp3.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdwq {
    private final zzfli zza;
    private final zzdwn zzb;

    public zzdwq(zzfli zzfliVar, zzdwn zzdwnVar) {
        this.zza = zzfliVar;
        this.zzb = zzdwnVar;
    }

    public final zzflk zza(String str, JSONObject jSONObject) {
        zzbut zzbutVarZzb;
        try {
            if (AdUnit.GOOGLE_ADAPTER_CLASS.equals(str)) {
                zzbutVarZzb = new zzbvr(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zzbutVarZzb = new zzbvr(new zzbxi());
            } else {
                zzbuq zzbuqVarZzd = zzd();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || AdUnit.CUSTOM_EVENT_ADAPTER_CLASS.equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        zzbutVarZzb = zzbuqVarZzd.zzc(string) ? zzbuqVarZzd.zzb("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter") : zzbuqVarZzd.zzd(string) ? zzbuqVarZzd.zzb(string) : zzbuqVarZzd.zzb(AdUnit.CUSTOM_EVENT_ADAPTER_CLASS);
                    } catch (JSONException e) {
                        int i = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Invalid custom event.", e);
                        zzbutVarZzb = zzbuqVarZzd.zzb(str);
                    }
                } else {
                    zzbutVarZzb = zzbuqVarZzd.zzb(str);
                }
            }
            zzflk zzflkVar = new zzflk(zzbutVarZzb);
            this.zzb.zza(str, zzflkVar);
            return zzflkVar;
        } catch (Throwable th) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zzkJ)).booleanValue()) {
                this.zzb.zza(str, null);
            }
            c.n(th);
            return null;
        }
    }

    public final zzbwp zzb(String str) {
        zzbwp zzbwpVarZze = zzd().zze(str);
        this.zzb.zzb(str, zzbwpVarZze);
        return zzbwpVarZze;
    }

    public final boolean zzc() {
        return this.zza.zzd() != null;
    }

    public final zzbuq zzd() throws RemoteException {
        zzbuq zzbuqVarZzd = this.zza.zzd();
        if (zzbuqVarZzd != null) {
            return zzbuqVarZzd;
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Unexpected call to adapter creator.");
        c.g();
        return null;
    }
}
