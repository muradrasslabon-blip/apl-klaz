package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends p0 {
    public final Class r;

    public m0(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.r = cls;
        } else {
            UjDApXYJO.a.h(cls, " does not implement Parcelable or Serializable.");
            throw null;
        }
    }

    @Override // androidx.navigation.p0
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        return bundle.get(str);
    }

    @Override // androidx.navigation.p0
    public final String b() {
        return this.r.getName();
    }

    @Override // androidx.navigation.p0
    public final Object d(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // androidx.navigation.p0
    public final void e(Bundle bundle, String str, Object obj) {
        str.getClass();
        this.r.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !m0.class.equals(obj.getClass())) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.r, ((m0) obj).r);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }
}
