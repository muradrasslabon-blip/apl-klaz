package net.engawapg.lib.zoomable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g Disabled;
    public static final g Enabled;
    public static final g EnabledWithAltKey;
    public static final g EnabledWithCtrlKey;
    public static final g EnabledWithMetaKey;
    public static final g EnabledWithShiftKey;

    static {
        g gVar = new g("Disabled", 0);
        Disabled = gVar;
        g gVar2 = new g("Enabled", 1);
        Enabled = gVar2;
        g gVar3 = new g("EnabledWithCtrlKey", 2);
        EnabledWithCtrlKey = gVar3;
        g gVar4 = new g("EnabledWithShiftKey", 3);
        EnabledWithShiftKey = gVar4;
        g gVar5 = new g("EnabledWithAltKey", 4);
        EnabledWithAltKey = gVar5;
        g gVar6 = new g("EnabledWithMetaKey", 5);
        EnabledWithMetaKey = gVar6;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6};
        $VALUES = gVarArr;
        $ENTRIES = new kotlin.enums.b(gVarArr);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
