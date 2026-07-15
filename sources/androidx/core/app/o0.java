package androidx.core.app;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {
    CharSequence mBigContentTitle;
    protected v mBuilder;
    CharSequence mSummaryText;
    boolean mSummaryTextSet = false;

    public static o0 constructCompatStyleByName(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "androidx.core.app.NotificationCompat$ProgressStyle":
                return new n0();
            case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                return new a0();
            case "androidx.core.app.NotificationCompat$BigPictureStyle":
                return new t();
            case "androidx.core.app.NotificationCompat$CallStyle":
                return new y();
            case "androidx.core.app.NotificationCompat$InboxStyle":
                return new b0();
            case "androidx.core.app.NotificationCompat$BigTextStyle":
                return new u();
            case "androidx.core.app.NotificationCompat$MessagingStyle":
                return new i0();
            default:
                return null;
        }
    }

    public static o0 constructCompatStyleForBundle(Bundle bundle) {
        o0 o0VarConstructCompatStyleByName = constructCompatStyleByName(bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE"));
        if (o0VarConstructCompatStyleByName != null) {
            return o0VarConstructCompatStyleByName;
        }
        if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
            return new i0();
        }
        if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
            return new t();
        }
        if (bundle.containsKey("android.bigText")) {
            return new u();
        }
        if (bundle.containsKey("android.textLines")) {
            return new b0();
        }
        if (bundle.containsKey("android.callType")) {
            return new y();
        }
        if (bundle.containsKey("android.progressSegments") || bundle.containsKey("android.progressPoints")) {
            return new n0();
        }
        String string = bundle.getString("android.template");
        if (string == null) {
            return null;
        }
        if (string.equals(Notification.BigPictureStyle.class.getName())) {
            return new t();
        }
        if (string.equals(Notification.BigTextStyle.class.getName())) {
            return new u();
        }
        if (string.equals(Notification.InboxStyle.class.getName())) {
            return new b0();
        }
        if (Build.VERSION.SDK_INT >= 36 && string.equals(Notification.ProgressStyle.class.getName())) {
            return new n0();
        }
        if (string.equals(Notification.MessagingStyle.class.getName())) {
            return new i0();
        }
        if (string.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
            return new a0();
        }
        return null;
    }

    public static o0 constructStyleForExtras(Bundle bundle) {
        o0 o0VarConstructCompatStyleForBundle = constructCompatStyleForBundle(bundle);
        if (o0VarConstructCompatStyleForBundle == null) {
            return null;
        }
        try {
            o0VarConstructCompatStyleForBundle.restoreFromCompatExtras(bundle);
            return o0VarConstructCompatStyleForBundle;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public static o0 extractStyleFromNotification(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        return constructStyleForExtras(bundle);
    }

    public void addCompatExtras(Bundle bundle) {
        if (this.mSummaryTextSet) {
            bundle.putCharSequence("android.summaryText", this.mSummaryText);
        }
        CharSequence charSequence = this.mBigContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String className = getClassName();
        if (className != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
    }

    public String getClassName() {
        return null;
    }

    public RemoteViews makeBigContentView(m mVar) {
        return null;
    }

    public RemoteViews makeContentView(m mVar) {
        return null;
    }

    public RemoteViews makeHeadsUpContentView(m mVar) {
        return null;
    }

    public void restoreFromCompatExtras(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.mSummaryText = bundle.getCharSequence("android.summaryText");
            this.mSummaryTextSet = true;
        }
        this.mBigContentTitle = bundle.getCharSequence("android.title.big");
    }

    public void setBuilder(v vVar) {
        if (this.mBuilder != vVar) {
            this.mBuilder = vVar;
            if (vVar != null) {
                vVar.j(this);
            }
        }
    }

    public void apply(m mVar) {
    }
}
