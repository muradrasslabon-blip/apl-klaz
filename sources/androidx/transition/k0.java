package androidx.transition;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface k0 {
    void a();

    default void b(Transition transition) {
        e(transition);
    }

    default void c(Transition transition) {
        f(transition);
    }

    void d();

    void e(Transition transition);

    void f(Transition transition);

    void g(Transition transition);
}
