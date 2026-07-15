package org.prebid.mobile.rendering.utils.helpers;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.URLUtil;
import androidx.appcompat.app.s;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.utils.url.ActionNotResolvedException;
import org.prebid.mobile.rendering.views.browser.AdBrowserActivity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ExternalViewerUtils {
    public static boolean a(Context context, Intent intent) {
        if (context != null) {
            return context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
        }
        LogUtil.e(3, "ExternalViewerUtils", "isActivityCallable(): returning false. Intent or context is null");
        return false;
    }

    public static void b(Context context, Uri uri) throws ActionNotResolvedException {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (!a(context, intent)) {
            throw new ActionNotResolvedException(s.p(uri, "launchApplicationUrl: Failure. No activity was found to handle action for "));
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            c(context, intent);
        } catch (ActivityNotFoundException e) {
            throw new ActionNotResolvedException(e);
        }
    }

    public static void c(Context context, Intent intent) {
        if (context == null) {
            LogUtil.c("ExternalViewerUtils", "Can't start activity!");
            return;
        }
        if (!(context instanceof Activity)) {
            LogUtil.e(3, "ExternalViewerUtils", "Context is not Activity type. Intent flag FLAG_ACTIVITY_NEW_TASK added.");
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void d(Context context, int i, String str) {
        Intent intent = new Intent(context, (Class<?>) AdBrowserActivity.class);
        intent.putExtra("EXTRA_URL", str);
        intent.putExtra("densityScalingEnabled", false);
        intent.putExtra("EXTRA_ALLOW_ORIENTATION_CHANGES", true);
        intent.putExtra("EXTRA_SHOULD_FIRE_EVENTS", true);
        intent.putExtra("EXTRA_BROADCAST_ID", i);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (a(context, intent)) {
            c(context, intent);
            LogUtil.e(3, "ExternalViewerUtils", "notifyBrowserActionSuccess(): Failed. BrowserActionResultListener is null.");
            return;
        }
        if (context == null || str == null) {
            LogUtil.c("ExternalViewerUtils", "startExternalBrowser: Failure. Context or URL is null");
        } else {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(str));
            if (URLUtil.isValidUrl(str) || a(context, intent2)) {
                c(context, intent2);
            } else {
                LogUtil.c("ExternalViewerUtils", "No activity available to handle action " + intent2.toString());
            }
        }
        LogUtil.e(3, "ExternalViewerUtils", "notifyBrowserActionSuccess(): Failed. BrowserActionResultListener is null.");
    }
}
