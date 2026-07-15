package androidx.datastore.preferences.core;

import androidx.compose.ui.text.q0;
import com.braze.l1;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.e0;
import kotlin.collections.o0;
import kotlin.collections.x;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {
    public final LinkedHashMap a;
    public final com.airbnb.lottie.network.e b;

    public a(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new com.airbnb.lottie.network.e(z);
    }

    @Override // androidx.datastore.preferences.core.f
    public final Map a() {
        m mVar;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iA = o0.a(x.o(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                mVar = new m(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                mVar = new m(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(mVar.a, mVar.b);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    @Override // androidx.datastore.preferences.core.f
    public final Object b(d dVar) {
        dVar.getClass();
        Object obj = this.a.get(dVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d() {
        if (((AtomicBoolean) this.b.b).get()) {
            l1.a("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void e(d dVar) {
        dVar.getClass();
        d();
        this.a.remove(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.preferences.core.a
            r1 = 0
            if (r0 != 0) goto L6
            goto L60
        L6:
            androidx.datastore.preferences.core.a r6 = (androidx.datastore.preferences.core.a) r6
            java.util.LinkedHashMap r6 = r6.a
            java.util.LinkedHashMap r5 = r5.a
            r0 = 1
            if (r6 != r5) goto L10
            goto L61
        L10:
            int r2 = r6.size()
            int r3 = r5.size()
            if (r2 == r3) goto L1b
            goto L60
        L1b:
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L22
            goto L61
        L22:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2a:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r6.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r3 = r5.get(r3)
            if (r3 == 0) goto L5d
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L58
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L5d
            byte[] r2 = (byte[]) r2
            byte[] r3 = (byte[]) r3
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L5d
            r2 = r0
            goto L5e
        L58:
            boolean r2 = kotlin.jvm.internal.n.d(r2, r3)
            goto L5e
        L5d:
            r2 = r1
        L5e:
            if (r2 != 0) goto L2a
        L60:
            return r1
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.core.a.equals(java.lang.Object):boolean");
    }

    public final void f(d dVar, Object obj) {
        dVar.getClass();
        g(dVar, obj);
    }

    public final void g(d dVar, Object obj) {
        dVar.getClass();
        d();
        if (obj == null) {
            e(dVar);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(e0.y0((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(dVar, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(dVar, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(dVar, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return e0.S(this.a.entrySet(), ",\n", "{\n", "\n}", new q0(15), 24);
    }

    public /* synthetic */ a(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
