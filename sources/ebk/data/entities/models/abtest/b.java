package ebk.data.entities.models.abtest;

import ebk.data.entities.models.n1;
import io.ktor.http.g0;
import java.lang.annotation.Annotation;
import kotlin.j;
import kotlin.k;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final a Companion;
    public static final b MINILABS = new b("MINILABS", 0);
    public static final b KAMELEOON = new b("KAMELEOON", 1);
    public static final b UNSUPPORTED = new b("UNSUPPORTED", 2);

    private static final /* synthetic */ b[] $values() {
        return new b[]{MINILABS, KAMELEOON, UNSUPPORTED};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = g0.d(bVarArr$values);
        Companion = new a();
        $cachedSerializer$delegate = j.e(k.PUBLICATION, new n1(9));
    }

    private b(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.abtest.ABTestFramework", values(), new String[]{"minilabs", "kameleoon", "unsupported"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
