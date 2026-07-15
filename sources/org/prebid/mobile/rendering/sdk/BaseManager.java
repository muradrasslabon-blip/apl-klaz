package org.prebid.mobile.rendering.sdk;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseManager {
    public final WeakReference a;

    public BaseManager(Context context) {
        this.a = new WeakReference(context);
    }

    public final Context a() {
        WeakReference weakReference = this.a;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }
}
