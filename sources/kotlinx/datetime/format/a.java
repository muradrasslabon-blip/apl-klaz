package kotlinx.datetime.format;

import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.internal.format.parser.ParseException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public abstract kotlinx.datetime.internal.format.d a();

    public abstract kotlinx.datetime.internal.format.parser.c b();

    public final Object c(String str) {
        String str2;
        try {
            kotlinx.datetime.internal.format.parser.o oVar = a().c;
            oVar.getClass();
            try {
                return d(io.ktor.http.cio.internals.a.c(oVar, str, b()));
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null) {
                    str2 = "The value parsed from '" + ((Object) str) + "' is invalid";
                } else {
                    str2 = message + " (when parsing '" + ((Object) str) + "')";
                }
                throw new DateTimeFormatException(str2, e);
            }
        } catch (ParseException e2) {
            throw new DateTimeFormatException("Failed to parse value from '" + ((Object) str) + '\'', e2);
        }
    }

    public abstract Object d(kotlinx.datetime.internal.format.parser.c cVar);
}
