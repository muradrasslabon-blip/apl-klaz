package coil3.request;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final kotlin.coroutines.f a;
    public final kotlin.coroutines.f b;
    public final kotlin.coroutines.f c;
    public final Function1 d;
    public final Function1 e;
    public final Function1 f;
    public final coil3.size.i g;
    public final coil3.size.g h;
    public final coil3.size.d i;

    public g(kotlin.coroutines.f fVar, kotlin.coroutines.f fVar2, kotlin.coroutines.f fVar3, Function1 function1, Function1 function12, Function1 function13, coil3.size.i iVar, coil3.size.g gVar, coil3.size.d dVar) {
        this.a = fVar;
        this.b = fVar2;
        this.c = fVar3;
        this.d = function1;
        this.e = function12;
        this.f = function13;
        this.g = iVar;
        this.h = gVar;
        this.i = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.n.d(this.a, gVar.a) && kotlin.jvm.internal.n.d(this.b, gVar.b) && kotlin.jvm.internal.n.d(this.c, gVar.c) && kotlin.jvm.internal.n.d(this.d, gVar.d) && kotlin.jvm.internal.n.d(this.e, gVar.e) && kotlin.jvm.internal.n.d(this.f, gVar.f) && kotlin.jvm.internal.n.d(this.g, gVar.g) && this.h == gVar.h && this.i == gVar.i;
    }

    public final int hashCode() {
        kotlin.coroutines.f fVar = this.a;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        kotlin.coroutines.f fVar2 = this.b;
        int iHashCode2 = (iHashCode + (fVar2 == null ? 0 : fVar2.hashCode())) * 31;
        kotlin.coroutines.f fVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (fVar3 == null ? 0 : fVar3.hashCode())) * 923521;
        Function1 function1 = this.d;
        int iHashCode4 = (iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function12 = this.e;
        int iHashCode5 = (iHashCode4 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1 function13 = this.f;
        int iHashCode6 = (iHashCode5 + (function13 == null ? 0 : function13.hashCode())) * 31;
        coil3.size.i iVar = this.g;
        int iHashCode7 = (iHashCode6 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        coil3.size.g gVar = this.h;
        int iHashCode8 = (iHashCode7 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        coil3.size.d dVar = this.i;
        return iHashCode8 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.a + ", fetcherCoroutineContext=" + this.b + ", decoderCoroutineContext=" + this.c + ", memoryCachePolicy=null, diskCachePolicy=null, networkCachePolicy=null, placeholderFactory=" + this.d + ", errorFactory=" + this.e + ", fallbackFactory=" + this.f + ", sizeResolver=" + this.g + ", scale=" + this.h + ", precision=" + this.i + ")";
    }
}
