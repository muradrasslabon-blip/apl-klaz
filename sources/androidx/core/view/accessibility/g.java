package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class g extends AccessibilityNodeProvider {
    public final AccessibilityNodeProviderCompat a;

    public g(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
        this.a = accessibilityNodeProviderCompat;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatB = this.a.b(i);
        if (accessibilityNodeInfoCompatB == null) {
            return null;
        }
        return accessibilityNodeInfoCompatB.b1();
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        List<AccessibilityNodeInfoCompat> listC = this.a.c(str, i);
        if (listC == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = listC.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(listC.get(i2).b1());
        }
        return arrayList;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatD = this.a.d(i);
        if (accessibilityNodeInfoCompatD == null) {
            return null;
        }
        return accessibilityNodeInfoCompatD.b1();
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        return this.a.f(i, i2, bundle);
    }
}
