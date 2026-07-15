package ebk.data.entities.models.ad.pro_quota;

import ebk.data.entities.models.ad.b8;
import io.ktor.http.g0;
import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class q {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final p Companion;
    public static final q UPGRADE_PACKAGE = new q("UPGRADE_PACKAGE", 0);
    public static final q EDIT_ADS = new q("EDIT_ADS", 1);
    public static final q RE_PARTNER = new q("RE_PARTNER", 2);

    private static final /* synthetic */ q[] $values() {
        return new q[]{UPGRADE_PACKAGE, EDIT_ADS, RE_PARTNER};
    }

    static {
        q[] qVarArr$values = $values();
        $VALUES = qVarArr$values;
        $ENTRIES = g0.d(qVarArr$values);
        Companion = new p();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new b8(12));
    }

    private q(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.ad.pro_quota.QuotaValidationActionType", values(), new String[]{"UPGRADE_PACKAGE", "EDIT_ADS", "RE_PARTNER"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
