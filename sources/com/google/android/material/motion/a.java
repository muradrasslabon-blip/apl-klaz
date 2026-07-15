package com.google.android.material.motion;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public final PathInterpolator a = new PathInterpolator(0.1f, 0.1f, BitmapDescriptorFactory.HUE_RED, 1.0f);
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public androidx.activity.b f;

    public a(View view) {
        this.b = view;
        Context context = view.getContext();
        this.c = androidx.versionedparcelable.a.i0(context, R.attr.motionDurationMedium2, 300);
        this.d = androidx.versionedparcelable.a.i0(context, R.attr.motionDurationShort3, 150);
        this.e = androidx.versionedparcelable.a.i0(context, R.attr.motionDurationShort2, 100);
    }

    public final androidx.activity.b a() {
        if (this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        androidx.activity.b bVar = this.f;
        this.f = null;
        return bVar;
    }
}
