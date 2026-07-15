package androidx.core.app;

import android.app.Notification;
import android.app.NotificationManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.canPostPromotedNotifications();
    }

    public static void b(Notification.Builder builder) {
        builder.setShortCriticalText(null);
    }
}
