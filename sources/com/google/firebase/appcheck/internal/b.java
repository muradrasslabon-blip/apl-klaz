package com.google.firebase.appcheck.internal;

import android.content.Context;
import com.google.firebase.heartbeatinfo.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements com.google.firebase.inject.b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ b(Context context, String str, int i) {
        this.a = i;
        this.b = context;
        this.c = str;
    }

    @Override // com.google.firebase.inject.b
    public final Object get() {
        int i = this.a;
        String str = this.c;
        Context context = this.b;
        switch (i) {
            case 0:
                return context.getSharedPreferences(str, 0);
            default:
                return new i(context, str);
        }
    }
}
