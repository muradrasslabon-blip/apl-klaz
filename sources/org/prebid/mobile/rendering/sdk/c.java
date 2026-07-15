package org.prebid.mobile.rendering.sdk;

import org.prebid.mobile.rendering.models.CreativeVisibilityTracker;
import org.prebid.mobile.rendering.models.internal.VisibilityTrackerResult;
import org.prebid.mobile.rendering.utils.broadcast.local.EventForwardingLocalBroadcastReceiver;
import org.prebid.mobile.rendering.video.VideoAdEvent$Event;
import org.prebid.mobile.rendering.video.VideoCreative;
import org.prebid.mobile.rendering.views.VolumeControlView;
import org.prebid.mobile.rendering.views.base.BaseAdView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements CreativeVisibilityTracker.VisibilityTrackerListener, VolumeControlView.VolumeControlListener, EventForwardingLocalBroadcastReceiver.EventForwardingBroadcastListener {
    public final /* synthetic */ Object a;

    public /* synthetic */ c(Object obj) {
        this.a = obj;
    }

    @Override // org.prebid.mobile.rendering.utils.broadcast.local.EventForwardingLocalBroadcastReceiver.EventForwardingBroadcastListener
    public void a(String str) {
        ((BaseAdView) this.a).a(str);
    }

    @Override // org.prebid.mobile.rendering.models.CreativeVisibilityTracker.VisibilityTrackerListener
    public void b(VisibilityTrackerResult visibilityTrackerResult) {
        VideoCreative videoCreative = (VideoCreative) this.a;
        if (visibilityTrackerResult.c && visibilityTrackerResult.d) {
            videoCreative.i.c(VideoAdEvent$Event.AD_IMPRESSION);
            videoCreative.h.c();
            videoCreative.h = null;
        }
    }
}
