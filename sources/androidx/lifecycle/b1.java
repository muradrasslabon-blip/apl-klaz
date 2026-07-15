package androidx.lifecycle;

import android.os.Parcelable;
import androidx.camera.camera2.pipe.compat.e4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.u1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 {
    public final LinkedHashMap a;
    public final e4 b;

    public b1() {
        this.a = new LinkedHashMap();
        this.b = new e4(kotlin.collections.h0.a);
    }

    public final Object a(String str) {
        Object value;
        e4 e4Var = this.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var.b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) e4Var.e;
        try {
            u1 u1Var = (u1) linkedHashMap2.get(str);
            if (u1Var != null && (value = u1Var.getValue()) != null) {
                return value;
            }
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            ((LinkedHashMap) e4Var.d).remove(str);
            linkedHashMap2.remove(str);
            return null;
        }
    }

    public final u1 b(Object obj, String str) {
        if (!this.a.containsKey(str)) {
            return this.b.w(obj, str);
        }
        okhttp3.internal.f.o(androidx.appcompat.app.s.s("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both."));
        return null;
    }

    public final kotlinx.coroutines.flow.d1 c(Parcelable parcelable, String str) {
        e4 e4Var = this.b;
        if (((LinkedHashMap) e4Var.e).containsKey(str)) {
            return new kotlinx.coroutines.flow.d1(e4Var.w(parcelable, str));
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) e4Var.b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) e4Var.d;
        Object objC = linkedHashMap2.get(str);
        if (objC == null) {
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, parcelable);
            }
            objC = kotlinx.coroutines.flow.o.c(linkedHashMap.get(str));
            linkedHashMap2.put(str, objC);
        }
        return new kotlinx.coroutines.flow.d1((u1) objC);
    }

    public final void d(Object obj, String str) {
        if (obj != null) {
            ArrayList arrayList = androidx.lifecycle.internal.a.a;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Class) it.next()).isInstance(obj)) {
                    }
                }
            }
            androidx.core.view.accessibility.b.l(obj.getClass(), "Can't put value with type ", " into saved state");
            return;
        }
        ArrayList arrayList2 = androidx.lifecycle.internal.a.a;
        Object obj2 = this.a.get(str);
        m0 m0Var = obj2 instanceof m0 ? (m0) obj2 : null;
        if (m0Var != null) {
            m0Var.j(obj);
        }
        this.b.I(obj, str);
    }

    public b1(kotlin.collections.builders.f fVar) {
        this.a = new LinkedHashMap();
        this.b = new e4(fVar);
    }
}
