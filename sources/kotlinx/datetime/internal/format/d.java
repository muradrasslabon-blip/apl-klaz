package kotlinx.datetime.internal.format;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends f {
    public final kotlinx.datetime.internal.format.formatter.c b;
    public final kotlinx.datetime.internal.format.parser.o c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List list) {
        super(list);
        list.getClass();
        this.b = super.a();
        this.c = super.b();
    }

    @Override // kotlinx.datetime.internal.format.f, kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.f, kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.parser.o b() {
        return this.c;
    }
}
