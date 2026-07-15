package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Braze b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ k(Braze braze, boolean z, int i) {
        this.a = i;
        this.b = braze;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        boolean z = this.c;
        Braze braze = this.b;
        switch (i) {
            case 0:
                return Braze.setSyncPolicyOfflineStatus$lambda$204(braze, z);
            default:
                return Braze.requestGeofenceRefresh$lambda$167(braze, z);
        }
    }
}
