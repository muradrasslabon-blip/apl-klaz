package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e0 extends d implements kotlin.reflect.i {
    public final boolean a;

    public e0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = (i & 2) == 2;
    }

    @Override // kotlin.jvm.internal.d
    public final kotlin.reflect.b compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            return getOwner().equals(e0Var.getOwner()) && getName().equals(e0Var.getName()) && getSignature().equals(e0Var.getSignature()) && n.d(getBoundReceiver(), e0Var.getBoundReceiver());
        }
        if (obj instanceof kotlin.reflect.i) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final kotlin.reflect.i getReflected() {
        if (!this.a) {
            return (kotlin.reflect.i) super.getReflected();
        }
        UjDApXYJO.a.i("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        kotlin.reflect.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public e0() {
        this.a = false;
    }
}
