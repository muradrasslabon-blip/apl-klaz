package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class AccessibilityNodeProviderCompat {
    public final Object a;

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.a = new h(this);
        } else {
            this.a = new g(this);
        }
    }

    public AccessibilityNodeInfoCompat b(int i) {
        return null;
    }

    public List<AccessibilityNodeInfoCompat> c(String str, int i) {
        return null;
    }

    public AccessibilityNodeInfoCompat d(int i) {
        return null;
    }

    public Object e() {
        return this.a;
    }

    public boolean f(int i, int i2, Bundle bundle) {
        return false;
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.a = obj;
    }

    public void a(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
    }
}
