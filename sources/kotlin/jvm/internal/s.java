package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s extends w implements kotlin.reflect.g {
    @Override // kotlin.jvm.internal.d
    public final kotlin.reflect.b computeReflected() {
        k0.a.getClass();
        return this;
    }

    @Override // kotlin.reflect.g
    public final void g() {
        ((s) getReflected()).g();
    }

    public final void h() {
        ((s) getReflected()).h();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    public abstract void j(Object obj, Object obj2);
}
