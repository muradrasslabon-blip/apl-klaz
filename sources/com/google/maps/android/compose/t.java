package com.google.maps.android.compose;

import android.content.Context;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t extends kotlin.jvm.internal.k implements Function2 {
    public static final t a = new t(2, MapView.class, "<init>", "<init>(Landroid/content/Context;Lcom/google/android/gms/maps/GoogleMapOptions;)V", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        context.getClass();
        return new MapView(context, (GoogleMapOptions) obj2);
    }
}
