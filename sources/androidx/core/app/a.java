package androidx.core.app;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.Person;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static d1 b(Person person) {
        CharSequence name = person.getName();
        IconCompat iconCompatB = person.getIcon() != null ? IconCompat.b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        d1 d1Var = new d1();
        d1Var.a = name;
        d1Var.b = iconCompatB;
        d1Var.c = uri;
        d1Var.d = key;
        d1Var.e = zIsBot;
        d1Var.f = zIsImportant;
        return d1Var;
    }

    public static String c(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getDescription();
    }

    public static NotificationChannelGroup d(NotificationManager notificationManager, String str) {
        return notificationManager.getNotificationChannelGroup(str);
    }

    public static void e(NotificationChannelGroup notificationChannelGroup) {
        notificationChannelGroup.isBlocked();
    }

    public static View f(Activity activity) {
        return activity.requireViewById(R.id.nav_host_container);
    }

    public static void g(NotificationChannelGroup notificationChannelGroup, String str) {
        notificationChannelGroup.setDescription(str);
    }

    public static void h(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    public static Person i(d1 d1Var) {
        Person.Builder name = new Person.Builder().setName(d1Var.a);
        IconCompat iconCompat = d1Var.b;
        return name.setIcon(iconCompat != null ? iconCompat.h(null) : null).setUri(d1Var.c).setKey(d1Var.d).setBot(d1Var.e).setImportant(d1Var.f).build();
    }
}
