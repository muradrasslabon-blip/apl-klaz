package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface ViewModelProvider$Factory {
    default k1 a(Class cls, androidx.lifecycle.viewmodel.e eVar) {
        return c(cls);
    }

    default k1 b(kotlin.jvm.internal.f fVar, androidx.lifecycle.viewmodel.e eVar) {
        return a(io.ktor.serialization.kotlinx.json.i.c(fVar), eVar);
    }

    default k1 c(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
