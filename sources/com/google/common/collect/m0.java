package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m0 implements Map, Serializable {
    public transient d1 a;
    public transient e1 b;
    public transient f1 c;

    public static l0 a() {
        return new l0(4);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c0 values() {
        f1 f1Var = this.c;
        if (f1Var != null) {
            return f1Var;
        }
        g1 g1Var = (g1) this;
        f1 f1Var2 = new f1(g1Var.e, 1, g1Var.f);
        this.c = f1Var2;
        return f1Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        d1 d1Var = this.a;
        if (d1Var != null) {
            return d1Var;
        }
        g1 g1Var = (g1) this;
        d1 d1Var2 = new d1(g1Var, g1Var.e, g1Var.f);
        this.a = d1Var2;
        return d1Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return ((n0) entrySet()).equals(((Map) obj).entrySet());
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        d1 d1Var = this.a;
        if (d1Var == null) {
            g1 g1Var = (g1) this;
            d1 d1Var2 = new d1(g1Var, g1Var.e, g1Var.f);
            this.a = d1Var2;
            d1Var = d1Var2;
        }
        return r.g(d1Var);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((g1) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        e1 e1Var = this.b;
        if (e1Var != null) {
            return e1Var;
        }
        g1 g1Var = (g1) this;
        e1 e1Var2 = new e1(g1Var, new f1(g1Var.e, 0, g1Var.f));
        this.b = e1Var2;
        return e1Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i = ((g1) this).f;
        r.c(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
        sb.append('{');
        o1 it = ((d1) entrySet()).iterator();
        boolean z = true;
        while (true) {
            f0 f0Var = (f0) it;
            if (!f0Var.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) f0Var.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
    }
}
