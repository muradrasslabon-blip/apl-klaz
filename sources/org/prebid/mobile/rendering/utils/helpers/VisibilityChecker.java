package org.prebid.mobile.rendering.utils.helpers;

import android.graphics.Rect;
import org.prebid.mobile.rendering.models.internal.VisibilityTrackerOption;
import org.prebid.mobile.rendering.utils.exposure.ViewExposure;
import org.prebid.mobile.rendering.utils.exposure.ViewExposureChecker;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VisibilityChecker {
    public final VisibilityTrackerOption a;
    public final ViewExposureChecker b;
    public final Rect c;
    public ViewExposure d;

    public VisibilityChecker(VisibilityTrackerOption visibilityTrackerOption) {
        this.c = new Rect();
        this.a = visibilityTrackerOption;
        this.b = new ViewExposureChecker();
    }

    public VisibilityChecker(VisibilityTrackerOption visibilityTrackerOption, ViewExposureChecker viewExposureChecker) {
        this.c = new Rect();
        this.a = visibilityTrackerOption;
        this.b = viewExposureChecker;
    }
}
