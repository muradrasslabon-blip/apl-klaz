package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhms {
    private final Map zza = new HashMap();

    public final zzhms zza(zziam zziamVar, Object obj) throws GeneralSecurityException {
        List list;
        if (zziamVar.zzd() != 0 && zziamVar.zzd() != 5) {
            c.m("PrefixMap only supports 0 and 5 byte prefixes");
            return null;
        }
        Map map = this.zza;
        if (map.containsKey(zziamVar)) {
            list = (List) map.get(zziamVar);
        } else {
            ArrayList arrayList = new ArrayList();
            map.put(zziamVar, arrayList);
            list = arrayList;
        }
        list.add(obj);
        return this;
    }

    public final zzhmu zzb() {
        return new zzhmu(this.zza, null);
    }
}
