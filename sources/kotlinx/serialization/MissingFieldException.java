package kotlinx.serialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MissingFieldException extends SerializationException {
    public final List a;
    public final String b;

    /* JADX WARN: Illegal instructions before constructor call */
    public MissingFieldException(String str, ArrayList arrayList) {
        String strL;
        str.getClass();
        if (arrayList.size() == 1) {
            strL = androidx.compose.material.c.l(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", str, "', but it was missing");
        } else {
            strL = "Fields " + arrayList + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(strL, null, arrayList, str);
    }

    public MissingFieldException(String str, MissingFieldException missingFieldException, List list, String str2) {
        super(str, missingFieldException);
        this.a = list;
        this.b = str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MissingFieldException(String str, String str2) {
        this(androidx.compose.material.c.i("Field '", str, "' is required for type with serial name '", str2, "', but it was missing"), null, v.c(str), str2);
        str2.getClass();
    }
}
