package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface h1 {
    Object a();

    Object b();

    default boolean c(Object obj, Object obj2) {
        return kotlin.jvm.internal.n.d(obj, b()) && kotlin.jvm.internal.n.d(obj2, a());
    }
}
