package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    public final String a;
    public CharSequence b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public Uri g;
    public AudioAttributes h;
    public boolean i;
    public final int j;
    public boolean k;
    public final long[] l;
    public final String m;
    public final String n;

    public p(NotificationChannel notificationChannel) {
        this(n.r(notificationChannel), n.t(notificationChannel));
        this.b = n.w(notificationChannel);
        this.d = n.p(notificationChannel);
        this.e = n.q(notificationChannel);
        this.f = n.b(notificationChannel);
        this.g = n.B(notificationChannel);
        this.h = n.n(notificationChannel);
        this.i = n.P(notificationChannel);
        this.j = n.u(notificationChannel);
        this.k = n.Q(notificationChannel);
        this.l = n.C(notificationChannel);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.m = o.c(notificationChannel);
            this.n = o.a(notificationChannel);
        }
        n.a(notificationChannel);
        n.v(notificationChannel);
        if (i >= 29) {
            h.a(notificationChannel);
        }
        if (i >= 30) {
            o.e(notificationChannel);
        }
    }

    public final NotificationChannel a() {
        String str;
        String str2;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        NotificationChannel notificationChannelD = n.d(this.c, this.b, this.a);
        n.F(notificationChannelD, this.d);
        n.G(notificationChannelD, this.e);
        n.L(notificationChannelD, this.f);
        n.M(notificationChannelD, this.g, this.h);
        n.l(notificationChannelD, this.i);
        n.I(notificationChannelD, this.j);
        n.O(notificationChannelD, this.l);
        n.m(notificationChannelD, this.k);
        if (i >= 30 && (str = this.m) != null && (str2 = this.n) != null) {
            o.f(notificationChannelD, str, str2);
        }
        return notificationChannelD;
    }

    public p(String str, int i) {
        this.f = true;
        this.g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.j = 0;
        str.getClass();
        this.a = str;
        this.c = i;
        this.h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }
}
