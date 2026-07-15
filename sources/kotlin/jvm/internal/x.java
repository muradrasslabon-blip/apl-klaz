package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements e {
    public final Class a;

    public x(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // kotlin.jvm.internal.e
    public final Class d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return n.d(this.a, ((x) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
