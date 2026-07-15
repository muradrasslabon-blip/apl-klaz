package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    public static final r Companion;
    public static final t ON_ANY;
    public static final t ON_CREATE;
    public static final t ON_DESTROY;
    public static final t ON_PAUSE;
    public static final t ON_RESUME;
    public static final t ON_START;
    public static final t ON_STOP;

    static {
        t tVar = new t("ON_CREATE", 0);
        ON_CREATE = tVar;
        t tVar2 = new t("ON_START", 1);
        ON_START = tVar2;
        t tVar3 = new t("ON_RESUME", 2);
        ON_RESUME = tVar3;
        t tVar4 = new t("ON_PAUSE", 3);
        ON_PAUSE = tVar4;
        t tVar5 = new t("ON_STOP", 4);
        ON_STOP = tVar5;
        t tVar6 = new t("ON_DESTROY", 5);
        ON_DESTROY = tVar6;
        t tVar7 = new t("ON_ANY", 6);
        ON_ANY = tVar7;
        t[] tVarArr = {tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7};
        $VALUES = tVarArr;
        $ENTRIES = new kotlin.enums.b(tVarArr);
        Companion = new r();
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }

    public final Lifecycle.State a() {
        switch (s.a[ordinal()]) {
            case 1:
            case 2:
                return Lifecycle.State.CREATED;
            case 3:
            case 4:
                return Lifecycle.State.STARTED;
            case 5:
                return Lifecycle.State.RESUMED;
            case 6:
                return Lifecycle.State.DESTROYED;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                androidx.transition.l0.r();
                return null;
        }
    }
}
