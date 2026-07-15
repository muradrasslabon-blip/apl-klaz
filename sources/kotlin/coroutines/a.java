package kotlin.coroutines;

import io.ktor.http.v;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements d {
    private final e key;

    public a(e eVar) {
        eVar.getClass();
        this.key = eVar;
    }

    @Override // kotlin.coroutines.f
    public <R> R fold(R r, Function2 function2) {
        function2.getClass();
        return (R) function2.invoke(r, this);
    }

    @Override // kotlin.coroutines.f
    public /* bridge */ <E extends d> E get(e eVar) {
        return (E) v.l(this, eVar);
    }

    @Override // kotlin.coroutines.d
    public e getKey() {
        return this.key;
    }

    @Override // kotlin.coroutines.f
    public /* bridge */ f minusKey(e eVar) {
        return v.n(this, eVar);
    }

    @Override // kotlin.coroutines.f
    public /* bridge */ f plus(f fVar) {
        return v.o(this, fVar);
    }
}
