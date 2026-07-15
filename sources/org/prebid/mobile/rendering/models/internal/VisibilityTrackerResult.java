package org.prebid.mobile.rendering.models.internal;

import org.prebid.mobile.rendering.models.ntv.NativeEventTracker$EventType;
import org.prebid.mobile.rendering.utils.exposure.ViewExposure;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VisibilityTrackerResult {
    public final NativeEventTracker$EventType a;
    public final ViewExposure b;
    public final boolean c;
    public final boolean d;

    public VisibilityTrackerResult(NativeEventTracker$EventType nativeEventTracker$EventType, ViewExposure viewExposure, boolean z, boolean z2) {
        this.a = nativeEventTracker$EventType;
        this.b = viewExposure;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VisibilityTrackerResult visibilityTrackerResult = (VisibilityTrackerResult) obj;
        if (this.c == visibilityTrackerResult.c && this.d == visibilityTrackerResult.d && this.a == visibilityTrackerResult.a) {
            return this.b.equals(visibilityTrackerResult.b);
        }
        return false;
    }

    public final int hashCode() {
        NativeEventTracker$EventType nativeEventTracker$EventType = this.a;
        return ((((this.b.hashCode() + ((nativeEventTracker$EventType != null ? nativeEventTracker$EventType.hashCode() : 0) * 31)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0);
    }
}
