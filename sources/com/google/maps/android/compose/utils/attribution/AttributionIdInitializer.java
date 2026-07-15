package com.google.maps.android.compose.utils.attribution;

import android.content.Context;
import androidx.startup.b;
import com.google.android.gms.maps.MapsApiSettings;
import java.util.List;
import kotlin.c0;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AttributionIdInitializer implements b {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m66create(Context context) {
        context.getClass();
        MapsApiSettings.addInternalUsageAttributionId(context, "gmp_git_androidmapscompose_v8.3.0");
    }

    @Override // androidx.startup.b
    public List<Class<? extends b>> dependencies() {
        return g0.a;
    }

    @Override // androidx.startup.b
    public /* bridge */ /* synthetic */ Object create(Context context) {
        m66create(context);
        return c0.a;
    }
}
