package com.microsoft.clarity.repositories;

import android.content.Context;
import android.content.SharedPreferences;
import com.microsoft.clarity.models.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final com.microsoft.clarity.models.d c = com.microsoft.clarity.models.d.Implicit;
    public final h a;
    public final SharedPreferences b;

    public a(Context context, h hVar) {
        context.getClass();
        this.a = hVar;
        this.b = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
    }
}
