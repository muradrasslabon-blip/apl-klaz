package ebk.data.entities.models.user_profile;

import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final l0 Companion;
    public static final m0 RATING = new m0("RATING", 0);
    public static final m0 REPLY_RATE = new m0("REPLY_RATE", 1);
    public static final m0 REPLY_SPEED = new m0("REPLY_SPEED", 2);
    public static final m0 FOLLOWER = new m0("FOLLOWER", 3);
    public static final m0 FRIENDLINESS = new m0("FRIENDLINESS", 4);
    public static final m0 SUSTAINABILITY = new m0("SUSTAINABILITY", 5);
    public static final m0 RELIABILITY = new m0("RELIABILITY", 6);

    private static final /* synthetic */ m0[] $values() {
        return new m0[]{RATING, REPLY_RATE, REPLY_SPEED, FOLLOWER, FRIENDLINESS, SUSTAINABILITY, RELIABILITY};
    }

    static {
        m0[] m0VarArr$values = $values();
        $VALUES = m0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(m0VarArr$values);
        Companion = new l0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.tab_content.f(25));
    }

    private m0(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.user_profile.UserBadgeType", values(), new String[]{"rating", "replyRate", "replySpeed", "followers", "friendliness", "sustainability", "reliability"}, new Annotation[][]{null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) $VALUES.clone();
    }
}
