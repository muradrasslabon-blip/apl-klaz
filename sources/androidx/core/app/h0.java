package androidx.core.app;

import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    public final CharSequence a;
    public final long b;
    public final d1 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public h0(CharSequence charSequence, long j, d1 d1Var) {
        this.a = charSequence;
        this.b = j;
        this.c = d1Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h0 h0Var = (h0) arrayList.get(i);
            d1 d1Var = h0Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = h0Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", h0Var.b);
            if (d1Var != null) {
                bundle.putCharSequence("sender", d1Var.a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", g0.a(a.i(d1Var)));
                } else {
                    bundle.putBundle("person", d1Var.b());
                }
            }
            String str = h0Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = h0Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = h0Var.d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public static ArrayList b(Parcelable[] parcelableArr) {
        d1 d1VarB;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                h0 h0Var = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            d1VarB = d1.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            d1VarB = a.b((Person) bundle.getParcelable("sender_person"));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            d1 d1Var = new d1();
                            d1Var.a = charSequence;
                            d1Var.b = null;
                            d1Var.c = null;
                            d1Var.d = null;
                            d1Var.e = false;
                            d1Var.f = false;
                            d1VarB = d1Var;
                        } else {
                            d1VarB = null;
                        }
                        h0 h0Var2 = new h0(bundle.getCharSequence("text"), bundle.getLong("time"), d1VarB);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            h0Var2.e = string;
                            h0Var2.f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            h0Var2.d.putAll(bundle.getBundle("extras"));
                        }
                        h0Var = h0Var2;
                    }
                } catch (ClassCastException unused) {
                }
                if (h0Var != null) {
                    arrayList.add(h0Var);
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message messageA;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        d1 d1Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            messageA = g0.b(charSequence, j, d1Var != null ? a.i(d1Var) : null);
        } else {
            messageA = f0.a(charSequence, j, d1Var != null ? d1Var.a : null);
        }
        String str = this.e;
        if (str != null) {
            f0.b(messageA, str, this.f);
        }
        return messageA;
    }
}
