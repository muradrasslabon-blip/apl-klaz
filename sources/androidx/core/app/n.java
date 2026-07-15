package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static List A(NotificationManager notificationManager) {
        return notificationManager.getNotificationChannels();
    }

    public static Uri B(NotificationChannel notificationChannel) {
        return notificationChannel.getSound();
    }

    public static long[] C(NotificationChannel notificationChannel) {
        return notificationChannel.getVibrationPattern();
    }

    public static void D(RemoteInput.Builder builder, String str) {
        builder.setAllowDataType(str, true);
    }

    public static void E(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void F(NotificationChannel notificationChannel, String str) {
        notificationChannel.setDescription(str);
    }

    public static void G(NotificationChannel notificationChannel, String str) {
        notificationChannel.setGroup(str);
    }

    public static void H(Notification.Builder builder) {
        builder.setGroupAlertBehavior(0);
    }

    public static void I(NotificationChannel notificationChannel, int i) {
        notificationChannel.setLightColor(i);
    }

    public static void J(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void K(Notification.Builder builder, String str) {
        builder.setShortcutId(str);
    }

    public static void L(NotificationChannel notificationChannel, boolean z) {
        notificationChannel.setShowBadge(z);
    }

    public static void M(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
        notificationChannel.setSound(uri, audioAttributes);
    }

    public static void N(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    public static void O(NotificationChannel notificationChannel, long[] jArr) {
        notificationChannel.setVibrationPattern(jArr);
    }

    public static boolean P(NotificationChannel notificationChannel) {
        return notificationChannel.shouldShowLights();
    }

    public static boolean Q(NotificationChannel notificationChannel) {
        return notificationChannel.shouldVibrate();
    }

    public static void a(NotificationChannel notificationChannel) {
        notificationChannel.canBypassDnd();
    }

    public static boolean b(NotificationChannel notificationChannel) {
        return notificationChannel.canShowBadge();
    }

    public static Notification.Builder c(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static NotificationChannel d(int i, CharSequence charSequence, String str) {
        return new NotificationChannel(str, charSequence, i);
    }

    public static void e(NotificationManager notificationManager, NotificationChannel notificationChannel) {
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public static NotificationChannelGroup f(CharSequence charSequence, String str) {
        return new NotificationChannelGroup(str, charSequence);
    }

    public static void g(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
        notificationManager.createNotificationChannelGroup(notificationChannelGroup);
    }

    public static void h(NotificationManager notificationManager, List list) {
        notificationManager.createNotificationChannelGroups(list);
    }

    public static void i(NotificationManager notificationManager, List list) {
        notificationManager.createNotificationChannels(list);
    }

    public static void j(NotificationManager notificationManager, String str) {
        notificationManager.deleteNotificationChannel(str);
    }

    public static void k(NotificationManager notificationManager, String str) {
        notificationManager.deleteNotificationChannelGroup(str);
    }

    public static void l(NotificationChannel notificationChannel, boolean z) {
        notificationChannel.enableLights(z);
    }

    public static void m(NotificationChannel notificationChannel, boolean z) {
        notificationChannel.enableVibration(z);
    }

    public static AudioAttributes n(NotificationChannel notificationChannel) {
        return notificationChannel.getAudioAttributes();
    }

    public static List o(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getChannels();
    }

    public static String p(NotificationChannel notificationChannel) {
        return notificationChannel.getDescription();
    }

    public static String q(NotificationChannel notificationChannel) {
        return notificationChannel.getGroup();
    }

    public static String r(NotificationChannel notificationChannel) {
        return notificationChannel.getId();
    }

    public static String s(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getId();
    }

    public static int t(NotificationChannel notificationChannel) {
        return notificationChannel.getImportance();
    }

    public static int u(NotificationChannel notificationChannel) {
        return notificationChannel.getLightColor();
    }

    public static void v(NotificationChannel notificationChannel) {
        notificationChannel.getLockscreenVisibility();
    }

    public static CharSequence w(NotificationChannel notificationChannel) {
        return notificationChannel.getName();
    }

    public static CharSequence x(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getName();
    }

    public static NotificationChannel y(NotificationManager notificationManager, String str) {
        return notificationManager.getNotificationChannel(str);
    }

    public static List z(NotificationManager notificationManager) {
        return notificationManager.getNotificationChannelGroups();
    }
}
