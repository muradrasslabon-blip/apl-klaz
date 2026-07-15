package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface x1 extends y1 {
    @Override // androidx.compose.animation.core.v1
    default long b(o oVar, o oVar2, o oVar3) {
        return ((long) (m() + k())) * 1000000;
    }

    int k();

    int m();
}
