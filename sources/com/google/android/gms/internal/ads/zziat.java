package com.google.android.gms.internal.ads;

import com.braze.l1;
import java.io.IOException;
import okhttp3.internal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zziat {
    @Deprecated
    public zziat() {
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            zzibs zzibsVar = new zzibs(zzibn.zza(sb));
            zzibsVar.zza(zziay.LENIENT);
            zzibo.zza.zza(zzibsVar, this);
            return sb.toString();
        } catch (IOException e) {
            f.f(e);
            return null;
        }
    }

    public String zzd() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final zziav zze() {
        if (this instanceof zziav) {
            return (zziav) this;
        }
        l1.a("Not a JSON Object: ".concat(toString()));
        return null;
    }

    public final zzias zzf() {
        if (this instanceof zzias) {
            return (zzias) this;
        }
        l1.a("Not a JSON Array: ".concat(toString()));
        return null;
    }

    public final zziax zzg() {
        if (this instanceof zziax) {
            return (zziax) this;
        }
        l1.a("Not a JSON Primitive: ".concat(toString()));
        return null;
    }
}
