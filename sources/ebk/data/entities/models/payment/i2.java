package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final h2 Companion;
    public static final i2 INFO = new i2("INFO", 0);
    public static final i2 WARN = new i2("WARN", 1);
    public static final i2 ERROR = new i2("ERROR", 2);

    private static final /* synthetic */ i2[] $values() {
        return new i2[]{INFO, WARN, ERROR};
    }

    static {
        i2[] i2VarArr$values = $values();
        $VALUES = i2VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(i2VarArr$values);
        Companion = new h2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(18));
    }

    private i2(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentLogLevel", values(), new String[]{"INFO", "WARN", "ERROR"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) $VALUES.clone();
    }
}
