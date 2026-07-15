package org.prebid.mobile.rendering.models;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.models.internal.VisibilityTrackerOption;
import org.prebid.mobile.rendering.models.internal.VisibilityTrackerResult;
import org.prebid.mobile.rendering.utils.exposure.ViewExposureChecker;
import org.prebid.mobile.rendering.utils.helpers.VisibilityChecker;
import org.prebid.mobile.rendering.views.webview.mraid.Views;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class CreativeVisibilityTracker {
    public final a a;
    public WeakReference b;
    public final WeakReference c;
    public final ArrayList d;
    public final b e;
    public final Handler f;
    public VisibilityTrackerListener g;
    public final boolean h;
    public boolean i;
    public boolean j;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public interface VisibilityTrackerListener {
        void b(VisibilityTrackerResult visibilityTrackerResult);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [org.prebid.mobile.rendering.models.b] */
    public CreativeVisibilityTracker(View view, Set set) {
        this.d = new ArrayList();
        final int i = 0;
        this.h = false;
        this.i = false;
        this.j = false;
        if (view == null) {
            LogUtil.e(3, "CreativeVisibilityTracker", "Tracked view can't be null");
            return;
        }
        this.c = new WeakReference(view);
        ViewExposureChecker viewExposureChecker = new ViewExposureChecker();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.d.add(new VisibilityChecker((VisibilityTrackerOption) it.next(), viewExposureChecker));
        }
        Handler handler = new Handler(Looper.getMainLooper());
        this.f = handler;
        this.e = new Runnable(this) { // from class: org.prebid.mobile.rendering.models.b
            public final /* synthetic */ CreativeVisibilityTracker b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x02aa  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0227  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instruction units count: 742
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.models.b.run():void");
            }
        };
        this.a = new a(this);
        this.b = new WeakReference(null);
        final int i2 = 1;
        handler.postDelayed(new Runnable(this) { // from class: org.prebid.mobile.rendering.models.b
            public final /* synthetic */ CreativeVisibilityTracker b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x02aa  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0227  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instruction units count: 742
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.models.b.run():void");
            }
        }, 200L);
    }

    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.postDelayed(this.e, 200L);
    }

    public final void b(Context context) {
        WeakReference weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            LogUtil.c("CreativeVisibilityTracker", "Couldn't start visibility check. Target view is null");
            return;
        }
        View view = (View) weakReference.get();
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.b.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            LogUtil.e(3, "CreativeVisibilityTracker", "Original ViewTreeObserver is still alive.");
            return;
        }
        View viewA = Views.a(context, view);
        if (viewA == null) {
            LogUtil.e(3, "CreativeVisibilityTracker", "Unable to set Visibility Tracker due to no available root view.");
            return;
        }
        ViewTreeObserver viewTreeObserver2 = viewA.getViewTreeObserver();
        if (!viewTreeObserver2.isAlive()) {
            LogUtil.e(3, "CreativeVisibilityTracker", "Visibility Tracker was unable to track views because the root view tree observer was not alive");
        } else {
            this.b = new WeakReference(viewTreeObserver2);
            viewTreeObserver2.addOnPreDrawListener(this.a);
        }
    }

    public final void c() {
        this.f.removeCallbacksAndMessages(null);
        this.i = false;
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.b.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.a);
        }
        this.b.clear();
    }

    public CreativeVisibilityTracker(ViewGroup viewGroup, VisibilityTrackerOption visibilityTrackerOption) {
        this(viewGroup, Collections.singleton(visibilityTrackerOption));
    }

    public CreativeVisibilityTracker(ViewGroup viewGroup, VisibilityTrackerOption visibilityTrackerOption, boolean z) {
        this(viewGroup, Collections.singleton(visibilityTrackerOption));
        this.h = z;
    }
}
