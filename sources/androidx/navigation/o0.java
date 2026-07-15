package androidx.navigation;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class o0 extends p0 {
    public final Class r;

    public o0(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            UjDApXYJO.a.h(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            UjDApXYJO.a.h(cls, " is an Enum. You should use EnumType instead.");
            throw null;
        }
        this.r = cls;
    }

    @Override // androidx.navigation.p0
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        return (Serializable) bundle.get(str);
    }

    @Override // androidx.navigation.p0
    public String b() {
        return this.r.getName();
    }

    @Override // androidx.navigation.p0
    public final void e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        str.getClass();
        serializable.getClass();
        this.r.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.r, ((o0) obj).r);
    }

    @Override // androidx.navigation.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Serializable d(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.r.hashCode();
    }

    public o0(Class cls, int i) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.r = cls;
        } else {
            UjDApXYJO.a.h(cls, " does not implement Serializable.");
            throw null;
        }
    }
}
