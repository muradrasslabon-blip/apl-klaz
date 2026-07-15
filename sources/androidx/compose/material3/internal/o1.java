package androidx.compose.material3.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements q0, kotlin.jvm.internal.h {
    public final /* synthetic */ kotlin.jvm.internal.z a;

    public o1(kotlin.jvm.internal.z zVar) {
        this.a = zVar;
    }

    @Override // kotlin.jvm.internal.h
    public final kotlin.e c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q0) || !(obj instanceof kotlin.jvm.internal.h)) {
            return false;
        }
        return this.a.equals(((kotlin.jvm.internal.h) obj).c());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // androidx.compose.material3.internal.q0
    public final float invoke() {
        return ((Number) this.a.get()).floatValue();
    }
}
