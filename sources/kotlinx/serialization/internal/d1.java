package kotlinx.serialization.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends m0 {
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(kotlinx.serialization.descriptors.e eVar) {
        super(eVar);
        eVar.getClass();
        this.b = eVar.i() + "Array";
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String i() {
        return this.b;
    }
}
