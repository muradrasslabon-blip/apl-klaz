package org.prebid.mobile.rendering.models;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ CreativeVisibilityTracker a;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.a.a();
        return true;
    }
}
