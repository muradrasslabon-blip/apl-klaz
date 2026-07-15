package androidx.compose.runtime.tooling;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.app.h1;
import androidx.core.app.r;
import androidx.core.app.v;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final boolean a;
    public final boolean b;
    public final Object c;
    public final CharSequence d;
    public final Object e;
    public final Object f;
    public List g;

    public n(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        this.a = true;
        this.b = true;
        this.c = iconCompat;
        this.d = v.c(charSequence);
        this.e = pendingIntent;
        this.f = bundle;
        this.g = null;
        this.a = true;
        this.b = true;
    }

    public r a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<h1> arrayList3 = (ArrayList) this.g;
        if (arrayList3 != null) {
            for (h1 h1Var : arrayList3) {
                h1Var.getClass();
                arrayList2.add(h1Var);
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new r((IconCompat) this.c, this.d, (PendingIntent) this.e, (Bundle) this.f, arrayList2.isEmpty() ? null : (h1[]) arrayList2.toArray(new h1[arrayList2.size()]), this.a, this.b);
    }

    public n(int i, String str, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.e(null, "", i) : null, str, pendingIntent, new Bundle());
    }

    public n(boolean z, boolean z2, String str, String str2, List list, String str3, List list2) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.f = list;
        this.e = str3;
        this.g = list2;
    }
}
