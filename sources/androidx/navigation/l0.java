package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends p0 {
    public final Class r;

    public l0(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            UjDApXYJO.a.h(cls, " does not implement Parcelable.");
            throw null;
        }
        try {
            this.r = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e) {
            retrofit2.q0.f(e);
            throw null;
        }
    }

    @Override // androidx.navigation.p0
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        return (Parcelable[]) bundle.get(str);
    }

    @Override // androidx.navigation.p0
    public final String b() {
        return this.r.getName();
    }

    @Override // androidx.navigation.p0
    public final Object d(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // androidx.navigation.p0
    public final void e(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        str.getClass();
        this.r.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !l0.class.equals(obj.getClass())) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.r, ((l0) obj).r);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }
}
