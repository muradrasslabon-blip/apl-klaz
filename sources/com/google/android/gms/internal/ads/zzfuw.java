package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.gson.internal.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfuw {
    private static final Pattern zza = Pattern.compile("^[a-zA-Z0-9 ]+$");
    private final List zzb = new ArrayList();

    public final List zza() {
        return this.zzb;
    }

    public final void zzb(View view, zzfub zzfubVar, String str) {
        zzfuv zzfuvVar;
        if (view == null) {
            b.n("FriendlyObstruction is null");
            return;
        }
        if (!zza.matcher("Ad overlay").matches()) {
            b.n("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            return;
        }
        List list = this.zzb;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzfuvVar = null;
                break;
            } else {
                zzfuvVar = (zzfuv) it.next();
                if (zzfuvVar.zza().get() == view) {
                    break;
                }
            }
        }
        if (zzfuvVar == null) {
            list.add(new zzfuv(view, zzfubVar, "Ad overlay"));
        }
    }

    public final void zzc() {
        this.zzb.clear();
    }
}
