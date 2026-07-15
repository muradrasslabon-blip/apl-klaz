package kotlinx.datetime.serializers;

import j$.time.LocalDate;
import j$.time.format.DateTimeParseException;
import kotlin.r;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.format.k0;
import kotlinx.datetime.n;
import kotlinx.datetime.o;
import kotlinx.datetime.p;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements kotlinx.serialization.b {
    public static final e a = new e();
    public static final f1 b = io.ktor.utils.io.core.b.a("kotlinx.datetime.LocalDate");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        n nVar = p.Companion;
        String strW = cVar.w();
        int i = o.a;
        r rVar = k0.a;
        kotlinx.datetime.format.a aVar = (kotlinx.datetime.format.a) rVar.getValue();
        nVar.getClass();
        strW.getClass();
        aVar.getClass();
        if (aVar != ((kotlinx.datetime.format.a) rVar.getValue())) {
            return (p) aVar.c(strW);
        }
        try {
            String string = strW.toString();
            string.getClass();
            return new p(LocalDate.parse(kotlinx.datetime.internal.b.b(6, string.toString())));
        } catch (DateTimeParseException e) {
            throw new DateTimeFormatException(e);
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        dVar.F(pVar.toString());
    }
}
