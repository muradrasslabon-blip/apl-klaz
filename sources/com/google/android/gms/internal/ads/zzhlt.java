package com.google.android.gms.internal.ads;

import com.braze.l1;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhlt {
    private HashMap zza = new HashMap();

    public final zzhlu zza() {
        if (this.zza == null) {
            l1.a("cannot call build() twice");
            return null;
        }
        zzhlu zzhluVar = new zzhlu(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return zzhluVar;
    }
}
