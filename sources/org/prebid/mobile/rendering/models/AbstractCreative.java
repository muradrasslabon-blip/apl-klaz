package org.prebid.mobile.rendering.models;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.prebidorg.adsession.i;
import java.lang.ref.WeakReference;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.api.exceptions.AdException;
import org.prebid.mobile.rendering.listeners.CreativeResolutionListener;
import org.prebid.mobile.rendering.session.manager.OmAdSessionManager;
import org.prebid.mobile.rendering.video.OmEventTracker;
import org.prebid.mobile.rendering.video.VideoAdEvent$Event;
import org.prebid.mobile.rendering.views.AdViewManager;
import org.prebid.mobile.rendering.views.interstitial.InterstitialManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractCreative {
    public final WeakReference a;
    public final CreativeModel b;
    public AdViewManager c;
    public CreativeResolutionListener d;
    public final WeakReference e;
    public final InterstitialManager f;
    public ViewGroup g;
    public CreativeVisibilityTracker h;

    public AbstractCreative(Context context, CreativeModel creativeModel, OmAdSessionManager omAdSessionManager, InterstitialManager interstitialManager) throws AdException {
        if (context == null) {
            throw new AdException("SDK internal error", "Context is null");
        }
        if (creativeModel == null) {
            throw new AdException("SDK internal error", "CreativeModel is null");
        }
        this.a = new WeakReference(context);
        this.b = creativeModel;
        this.e = new WeakReference(omAdSessionManager);
        this.f = interstitialManager;
        OmEventTracker omEventTracker = creativeModel.g;
        omEventTracker.getClass();
        omEventTracker.a = new WeakReference(omAdSessionManager);
    }

    public static void r(OmAdSessionManager omAdSessionManager, View view) {
        i iVar = omAdSessionManager.e;
        if (iVar == null) {
            LogUtil.c("OmAdSessionManager", "Failed to registerAdView. adSession is null");
        } else {
            try {
                iVar.b(view);
            } catch (IllegalArgumentException e) {
                LogUtil.c("OmAdSessionManager", "Failed to registerAdView. " + Log.getStackTraceString(e));
            }
        }
        i iVar2 = omAdSessionManager.e;
        if (iVar2 == null) {
            LogUtil.c("OmAdSessionManager", "Failed to startAdSession. adSession is null");
        } else {
            iVar2.c();
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public View d() {
        return this.g;
    }

    public long e() {
        LogUtil.e(3, "AbstractCreative", "getMediaDuration(): Returning default value: 0");
        return 0L;
    }

    public long f() {
        LogUtil.e(3, "AbstractCreative", "getVideoSkipOffset(): Returning default value: -1");
        return -1L;
    }

    public abstract void g();

    public abstract void h();

    public abstract boolean i();

    public abstract boolean j();

    public boolean k() {
        LogUtil.e(3, "AbstractCreative", "isInterstitialClosed(): Returning default value: false");
        return false;
    }

    public boolean l() {
        return false;
    }

    public abstract boolean m();

    public abstract boolean n();

    public abstract void o();

    public void p() {
        LogUtil.e(3, "AbstractCreative", "pause(): Base method implementation: ignoring");
    }

    public void q() {
        LogUtil.e(3, "AbstractCreative", "resume(): Base method implementation: ignoring");
    }

    public abstract void s();

    public void t(VideoAdEvent$Event videoAdEvent$Event) {
        LogUtil.e(3, "AbstractCreative", "trackVideoEvent(): Base method implementation: ignoring");
    }
}
