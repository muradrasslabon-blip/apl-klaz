package coil3.request;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final Context a;
    public final Object b;
    public final coil3.target.b c;
    public final String d;
    public final Map e;
    public final okio.j f;
    public final kotlin.coroutines.f g;
    public final kotlin.coroutines.f h;
    public final kotlin.coroutines.f i;
    public final b j;
    public final b k;
    public final b l;
    public final Function1 m;
    public final Function1 n;
    public final Function1 o;
    public final coil3.size.i p;
    public final coil3.size.g q;
    public final coil3.size.d r;
    public final coil3.j s;
    public final g t;
    public final f u;

    public h(Context context, Object obj, coil3.target.b bVar, String str, Map map, okio.j jVar, kotlin.coroutines.f fVar, kotlin.coroutines.f fVar2, kotlin.coroutines.f fVar3, b bVar2, b bVar3, b bVar4, Function1 function1, Function1 function12, Function1 function13, coil3.size.i iVar, coil3.size.g gVar, coil3.size.d dVar, coil3.j jVar2, g gVar2, f fVar4) {
        this.a = context;
        this.b = obj;
        this.c = bVar;
        this.d = str;
        this.e = map;
        this.f = jVar;
        this.g = fVar;
        this.h = fVar2;
        this.i = fVar3;
        this.j = bVar2;
        this.k = bVar3;
        this.l = bVar4;
        this.m = function1;
        this.n = function12;
        this.o = function13;
        this.p = iVar;
        this.q = gVar;
        this.r = dVar;
        this.s = jVar2;
        this.t = gVar2;
        this.u = fVar4;
    }

    public static e a(h hVar) {
        Context context = hVar.a;
        hVar.getClass();
        return new e(hVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.n.d(this.a, hVar.a) && this.b.equals(hVar.b) && kotlin.jvm.internal.n.d(this.c, hVar.c) && kotlin.jvm.internal.n.d(this.d, hVar.d) && this.e.equals(hVar.e) && kotlin.jvm.internal.n.d(this.f, hVar.f) && kotlin.jvm.internal.n.d(this.g, hVar.g) && kotlin.jvm.internal.n.d(this.h, hVar.h) && kotlin.jvm.internal.n.d(this.i, hVar.i) && this.j == hVar.j && this.k == hVar.k && this.l == hVar.l && kotlin.jvm.internal.n.d(this.m, hVar.m) && kotlin.jvm.internal.n.d(this.n, hVar.n) && kotlin.jvm.internal.n.d(this.o, hVar.o) && kotlin.jvm.internal.n.d(this.p, hVar.p) && this.q == hVar.q && this.r == hVar.r && this.s.equals(hVar.s) && this.t.equals(hVar.t) && kotlin.jvm.internal.n.d(this.u, hVar.u);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        coil3.target.b bVar = this.c;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 961;
        String str = this.d;
        return this.u.hashCode() + ((this.t.hashCode() + androidx.appcompat.app.s.f((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + androidx.appcompat.app.s.f((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, this.e, 961)) * 29791)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, this.s.a, 31)) * 31);
    }

    public final String toString() {
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=null, memoryCacheKey=" + this.d + ", memoryCacheKeyExtras=" + this.e + ", diskCacheKey=null, fileSystem=" + this.f + ", fetcherFactory=null, decoderFactory=null, interceptorCoroutineContext=" + this.g + ", fetcherCoroutineContext=" + this.h + ", decoderCoroutineContext=" + this.i + ", memoryCachePolicy=" + this.j + ", diskCachePolicy=" + this.k + ", networkCachePolicy=" + this.l + ", placeholderMemoryCacheKey=null, placeholderFactory=" + this.m + ", errorFactory=" + this.n + ", fallbackFactory=" + this.o + ", sizeResolver=" + this.p + ", scale=" + this.q + ", precision=" + this.r + ", extras=" + this.s + ", defined=" + this.t + ", defaults=" + this.u + ")";
    }
}
