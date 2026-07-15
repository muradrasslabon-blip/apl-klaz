package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements m {
    public final Context a;
    public final Notification.Builder b;
    public final v c;
    public final Bundle d = new Bundle();

    public u0(v vVar) {
        ArrayList<d1> arrayList;
        Bundle[] bundleArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        r rVarA;
        this.c = vVar;
        Context context = vVar.a;
        ArrayList arrayList4 = vVar.z;
        ArrayList<d1> arrayList5 = vVar.c;
        ArrayList arrayList6 = vVar.d;
        this.a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.b = n.c(context, vVar.v);
        } else {
            this.b = new Notification.Builder(context);
        }
        Notification notification = vVar.y;
        Bundle[] bundleArr2 = null;
        int i = 2;
        int i2 = 0;
        this.b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(vVar.e).setContentText(vVar.f).setContentInfo(null).setContentIntent(vVar.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & UserVerificationMethods.USER_VERIFY_PATTERN) != 0).setNumber(vVar.i).setProgress(0, 0, false);
        Notification.Builder builder = this.b;
        IconCompat iconCompat = vVar.h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.h(context));
        this.b.setSubText(vVar.m).setUsesChronometer(false).setPriority(vVar.j);
        o0 o0Var = vVar.l;
        if (o0Var instanceof y) {
            y yVar = (y) o0Var;
            PendingIntent pendingIntent = yVar.d;
            Integer num = yVar.h;
            r rVarA2 = pendingIntent == null ? yVar.a(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, num, R.color.call_notification_decline_color, yVar.e) : yVar.a(R.drawable.ic_call_decline, R.string.call_notification_decline_action, num, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = yVar.c;
            if (pendingIntent2 == null) {
                rVarA = null;
            } else {
                boolean z = yVar.f;
                rVarA = yVar.a(z ? R.drawable.ic_call_answer_video : R.drawable.ic_call_answer, z ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, yVar.g, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList7 = new ArrayList(3);
            arrayList7.add(rVarA2);
            ArrayList<r> arrayList8 = yVar.mBuilder.b;
            if (arrayList8 != null) {
                for (r rVar : arrayList8) {
                    rVar.getClass();
                    if (!rVar.a.getBoolean("key_action_priority")) {
                        arrayList7.add(rVar);
                        i--;
                    }
                    if (rVarA != null && i == 1) {
                        arrayList7.add(rVarA);
                        i--;
                    }
                }
            }
            if (rVarA != null && i >= 1) {
                arrayList7.add(rVarA);
            }
            Iterator it = arrayList7.iterator();
            while (it.hasNext()) {
                a((r) it.next());
            }
        } else {
            Iterator it2 = vVar.b.iterator();
            while (it2.hasNext()) {
                a((r) it2.next());
            }
        }
        Bundle bundle = vVar.p;
        if (bundle != null) {
            this.d.putAll(bundle);
        }
        this.b.setShowWhen(vVar.k);
        this.b.setLocalOnly(vVar.n);
        this.b.setGroup(null);
        this.b.setSortKey(null);
        this.b.setGroupSummary(false);
        this.b.setCategory(vVar.o);
        this.b.setColor(vVar.q);
        this.b.setVisibility(vVar.r);
        this.b.setPublicVersion(vVar.s);
        this.b.setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList5 == null) {
                arrayList3 = null;
            } else {
                arrayList3 = new ArrayList(arrayList5.size());
                for (d1 d1Var : arrayList5) {
                    CharSequence charSequence = d1Var.a;
                    String str = d1Var.c;
                    if (str == null) {
                        str = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList3.add(str);
                }
            }
            if (arrayList3 != null) {
                if (arrayList4 == null) {
                    arrayList4 = arrayList3;
                } else {
                    androidx.collection.g gVar = new androidx.collection.g(arrayList4.size() + arrayList3.size());
                    gVar.addAll(arrayList3);
                    gVar.addAll(arrayList4);
                    arrayList4 = new ArrayList(gVar);
                }
            }
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                this.b.addPerson((String) it3.next());
            }
        }
        if (arrayList6.size() > 0) {
            if (vVar.p == null) {
                vVar.p = new Bundle();
            }
            Bundle bundle2 = vVar.p.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i3 = 0;
            while (i3 < arrayList6.size()) {
                String string = Integer.toString(i3);
                r rVar2 = (r) arrayList6.get(i3);
                Bundle bundle5 = new Bundle();
                IconCompat iconCompatA = rVar2.a();
                Bundle bundle6 = rVar2.a;
                bundle5.putInt("icon", iconCompatA != null ? iconCompatA.f() : i2);
                bundle5.putCharSequence("title", rVar2.g);
                bundle5.putParcelable("actionIntent", rVar2.h);
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                bundle7.putBoolean("android.support.allowGeneratedReplies", rVar2.d);
                bundle5.putBundle("extras", bundle7);
                h1[] h1VarArr = rVar2.c;
                if (h1VarArr == null) {
                    arrayList2 = arrayList5;
                    bundleArr = bundleArr2;
                } else {
                    bundleArr = new Bundle[h1VarArr.length];
                    arrayList2 = arrayList5;
                    int i4 = 0;
                    while (i4 < h1VarArr.length) {
                        h1 h1Var = h1VarArr[i4];
                        ArrayList arrayList9 = arrayList6;
                        Bundle bundle8 = new Bundle();
                        int i5 = i3;
                        int i6 = i4;
                        bundle8.putString("resultKey", h1Var.a);
                        bundle8.putCharSequence("label", h1Var.b);
                        bundle8.putCharSequenceArray("choices", null);
                        bundle8.putBoolean("allowFreeFormInput", true);
                        bundle8.putBundle("extras", h1Var.c);
                        HashSet hashSet = h1Var.d;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList10 = new ArrayList<>(hashSet.size());
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                arrayList10.add((String) it4.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList10);
                        }
                        bundleArr[i6] = bundle8;
                        i4 = i6 + 1;
                        arrayList6 = arrayList9;
                        i3 = i5;
                    }
                }
                ArrayList arrayList11 = arrayList6;
                int i7 = i3;
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", rVar2.e);
                bundle5.putInt("semanticAction", 0);
                bundle4.putBundle(string, bundle5);
                i3 = i7 + 1;
                arrayList5 = arrayList2;
                arrayList6 = arrayList11;
                bundleArr2 = null;
                i2 = 0;
            }
            arrayList = arrayList5;
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            if (vVar.p == null) {
                vVar.p = new Bundle();
            }
            vVar.p.putBundle("android.car.EXTENSIONS", bundle2);
            this.d.putBundle("android.car.EXTENSIONS", bundle3);
        } else {
            arrayList = arrayList5;
        }
        this.b.setExtras(vVar.p);
        this.b.setRemoteInputHistory(null);
        RemoteViews remoteViews = vVar.t;
        if (remoteViews != null) {
            this.b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = vVar.u;
        if (remoteViews2 != null) {
            this.b.setCustomBigContentView(remoteViews2);
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            n.E(this.b);
            n.J(this.b);
            n.K(this.b, vVar.w);
            n.N(this.b);
            n.H(this.b);
            if (!TextUtils.isEmpty(vVar.v)) {
                this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i8 >= 28) {
            for (d1 d1Var2 : arrayList) {
                Notification.Builder builder2 = this.b;
                d1Var2.getClass();
                a.a(builder2, a.i(d1Var2));
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            h.c(this.b, vVar.x);
            h.d(this.b);
        }
        if (i9 >= 36) {
            t0.b(this.b);
        }
    }

    public final void a(r rVar) {
        IconCompat iconCompatA = rVar.a();
        boolean z = rVar.d;
        Bundle bundle = rVar.a;
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatA != null ? iconCompatA.h(null) : null, rVar.g, rVar.h);
        h1[] h1VarArr = rVar.c;
        if (h1VarArr != null) {
            for (RemoteInput remoteInput : h1.a(h1VarArr)) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        builder.setAllowGeneratedReplies(z);
        bundle2.putInt("android.support.action.semanticAction", 0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            a.h(builder);
        }
        if (i >= 29) {
            h.e(builder);
        }
        if (i >= 31) {
            s0.a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", rVar.e);
        builder.addExtras(bundle2);
        this.b.addAction(builder.build());
    }
}
