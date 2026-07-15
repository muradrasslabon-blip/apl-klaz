package androidx.core.app;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {
    public final String a;
    public final String b;
    public final Bundle c;
    public final HashSet d;

    public h1(String str, String str2, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = str2;
        this.c = bundle;
        this.d = hashSet;
    }

    public static RemoteInput[] a(h1[] h1VarArr) {
        if (h1VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[h1VarArr.length];
        for (int i = 0; i < h1VarArr.length; i++) {
            h1 h1Var = h1VarArr[i];
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(h1Var.a).setLabel(h1Var.b).setChoices(null).setAllowFreeFormInput(true).addExtras(h1Var.c);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = h1Var.d.iterator();
                while (it.hasNext()) {
                    n.D(builderAddExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                h.f(builderAddExtras);
            }
            remoteInputArr[i] = builderAddExtras.build();
        }
        return remoteInputArr;
    }
}
