package ebk.util.gdpr;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements io.reactivex.rxjava3.functions.c, io.reactivex.rxjava3.functions.b {
    public static final x a = new x();
    public static final x b = new x();

    @Override // io.reactivex.rxjava3.functions.b
    public Object apply(Object obj) {
        obj.getClass();
        return (ebk.data.entities.events.a) obj;
    }

    @Override // io.reactivex.rxjava3.functions.c
    public boolean test(Object obj) {
        obj.getClass();
        return obj instanceof ebk.data.entities.events.a;
    }
}
