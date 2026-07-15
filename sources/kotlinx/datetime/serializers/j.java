package kotlinx.datetime.serializers;

import j$.time.YearMonth;
import j$.time.format.DateTimeParseException;
import kotlin.r;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.format.x1;
import kotlinx.datetime.y;
import kotlinx.datetime.z;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements kotlinx.serialization.b {
    public static final j a = new j();
    public static final f1 b = io.ktor.utils.io.core.b.a("kotlinx.datetime.YearMonth");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        y yVar = z.Companion;
        String strW = cVar.w();
        r rVar = x1.b;
        kotlinx.datetime.format.a aVar = (kotlinx.datetime.format.a) rVar.getValue();
        yVar.getClass();
        strW.getClass();
        aVar.getClass();
        if (aVar != ((kotlinx.datetime.format.a) rVar.getValue())) {
            return (z) aVar.c(strW);
        }
        try {
            String string = strW.toString();
            string.getClass();
            return new z(YearMonth.parse(kotlinx.datetime.internal.b.b(3, string.toString())));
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
        z zVar = (z) obj;
        zVar.getClass();
        dVar.F(zVar.toString());
    }
}
