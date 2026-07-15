package androidx.compose.foundation.gestures;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 {
    public int a;
    public ArrayList b;

    public synchronized List a() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public synchronized boolean b(List list) {
        this.b.clear();
        if (list.size() <= this.a) {
            return this.b.addAll(list);
        }
        Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.a, null);
        return this.b.addAll(list.subList(0, this.a));
    }
}
