package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface v1 {
    boolean a();

    long b(o oVar, o oVar2, o oVar3);

    default o l(o oVar, o oVar2, o oVar3) {
        return r(b(oVar, oVar2, oVar3), oVar, oVar2, oVar3);
    }

    o r(long j, o oVar, o oVar2, o oVar3);

    o x(long j, o oVar, o oVar2, o oVar3);
}
