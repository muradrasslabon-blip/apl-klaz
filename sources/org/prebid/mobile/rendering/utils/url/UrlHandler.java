package org.prebid.mobile.rendering.utils.url;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.mraid.methods.network.UrlResolutionTask;
import org.prebid.mobile.rendering.networking.tracking.TrackingManager;
import org.prebid.mobile.rendering.utils.url.action.UrlAction;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class UrlHandler {
    public static final UrlHandlerResultListener e = new AnonymousClass1();
    public final Set a;
    public final UrlHandlerResultListener b;
    public boolean d = false;
    public boolean c = false;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class Builder {
        public final HashSet a = new HashSet();
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public interface UrlHandlerResultListener {
        void a();

        void b(String str);
    }

    public UrlHandler(HashSet hashSet, UrlHandlerResultListener urlHandlerResultListener) {
        this.a = hashSet;
        this.b = urlHandlerResultListener;
    }

    public final boolean a(Context context, String str, List list) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        UrlHandlerResultListener urlHandlerResultListener = this.b;
        if (zIsEmpty) {
            urlHandlerResultListener.b(str);
            LogUtil.c("UrlHandler", "handleResolvedUrl(): Attempted to handle empty url.");
            return false;
        }
        Uri uri = Uri.parse(str);
        for (UrlAction urlAction : this.a) {
            if (urlAction.b(uri)) {
                try {
                    urlAction.a(context, this, uri);
                    if (this.c || this.d) {
                        LogUtil.e(5, "UrlHandler", "notifySuccess(): Action is finished or action is still pending.");
                    } else {
                        TrackingManager.c().getClass();
                        TrackingManager.b(list);
                        urlHandlerResultListener.a();
                        this.c = true;
                    }
                    return true;
                } catch (ActionNotResolvedException unused) {
                    LogUtil.c("UrlHandler", "handleResolvedUrl(): Unable to handle action: " + urlAction + " for given uri: " + uri);
                }
            }
        }
        urlHandlerResultListener.b(str);
        return false;
    }

    public final void b(final Context context, final String str, final List list) {
        if (str == null || TextUtils.isEmpty(str.trim())) {
            this.b.b(str);
            LogUtil.c("UrlHandler", "handleUrl(): Attempted to handle empty url.");
        } else {
            new UrlResolutionTask(new UrlResolutionTask.UrlResolutionListener() { // from class: org.prebid.mobile.rendering.utils.url.UrlHandler.2
                @Override // org.prebid.mobile.rendering.mraid.methods.network.UrlResolutionTask.UrlResolutionListener
                public final void a() {
                    UrlHandler urlHandler = UrlHandler.this;
                    urlHandler.d = false;
                    urlHandler.b.b(str);
                    LogUtil.c("UrlHandler", "Task for resolving url was cancelled");
                }

                @Override // org.prebid.mobile.rendering.mraid.methods.network.UrlResolutionTask.UrlResolutionListener
                public final void onSuccess(String str2) {
                    UrlHandler urlHandler = UrlHandler.this;
                    urlHandler.d = false;
                    urlHandler.a(context, str2, list);
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
            this.d = true;
        }
    }

    /* JADX INFO: renamed from: org.prebid.mobile.rendering.utils.url.UrlHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class AnonymousClass1 implements UrlHandlerResultListener {
        @Override // org.prebid.mobile.rendering.utils.url.UrlHandler.UrlHandlerResultListener
        public final void a() {
        }

        @Override // org.prebid.mobile.rendering.utils.url.UrlHandler.UrlHandlerResultListener
        public final void b(String str) {
        }
    }
}
