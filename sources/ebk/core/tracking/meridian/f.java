package ebk.core.tracking.meridian;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements h {
    public final String a;

    public f(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.a.equals(((f) obj).a);
    }

    @Override // ebk.core.tracking.meridian.h
    public final String getName() {
        return this.a;
    }

    @Override // ebk.core.tracking.meridian.h
    public final Object getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s.s("Dynamic(value=", this.a, ")");
    }
}
