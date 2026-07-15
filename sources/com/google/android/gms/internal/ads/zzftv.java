package com.google.android.gms.internal.ads;

import com.google.gson.internal.b;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzftv {
    private final zzfuh zza;
    private final zzfuh zzb;
    private final boolean zzc;
    private final zzftz zzd;
    private final zzfuc zze;

    private zzftv(zzftz zzftzVar, zzfuc zzfucVar, zzfuh zzfuhVar, zzfuh zzfuhVar2, boolean z) {
        this.zzd = zzftzVar;
        this.zze = zzfucVar;
        this.zza = zzfuhVar;
        if (zzfuhVar2 == null) {
            this.zzb = zzfuh.NONE;
        } else {
            this.zzb = zzfuhVar2;
        }
        this.zzc = z;
    }

    public static zzftv zza(zzftz zzftzVar, zzfuc zzfucVar, zzfuh zzfuhVar, zzfuh zzfuhVar2, boolean z) {
        zzfvs.zzb(zzftzVar, "CreativeType is null");
        zzfvs.zzb(zzfucVar, "ImpressionType is null");
        zzfvs.zzb(zzfuhVar, "Impression owner is null");
        if (zzfuhVar == zzfuh.NONE) {
            b.n("Impression owner is none");
            return null;
        }
        if (zzftzVar == zzftz.DEFINED_BY_JAVASCRIPT && zzfuhVar == zzfuh.NATIVE) {
            b.n("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            return null;
        }
        if (zzfucVar != zzfuc.DEFINED_BY_JAVASCRIPT || zzfuhVar != zzfuh.NATIVE) {
            return new zzftv(zzftzVar, zzfucVar, zzfuhVar, zzfuhVar2, z);
        }
        b.n("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        return null;
    }

    public final JSONObject zzb() {
        JSONObject jSONObject = new JSONObject();
        zzfvo.zzc(jSONObject, "impressionOwner", this.zza);
        zzfvo.zzc(jSONObject, "mediaEventsOwner", this.zzb);
        zzfvo.zzc(jSONObject, "creativeType", this.zzd);
        zzfvo.zzc(jSONObject, "impressionType", this.zze);
        zzfvo.zzc(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.zzc));
        return jSONObject;
    }
}
