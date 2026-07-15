package de.kleinanzeigen.liberty.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = de.kleinanzeigen.liberty.utils.serializers.b.class)
public final class f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final e Companion;
    public static final f DEFAULT;
    public static final f SRP_CATTO;
    public static final f SRP_COLLECTION_AD;
    private final String rawName;

    static {
        f fVar = new f("DEFAULT", 0, "");
        DEFAULT = fVar;
        f fVar2 = new f("SRP_COLLECTION_AD", 1, "SRP-CollectionAd");
        SRP_COLLECTION_AD = fVar2;
        f fVar3 = new f("SRP_CATTO", 2, "SRP-CATTO");
        SRP_CATTO = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        $VALUES = fVarArr;
        $ENTRIES = new kotlin.enums.b(fVarArr);
        Companion = new e();
    }

    public f(String str, int i, String str2) {
        this.rawName = str2;
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final String b() {
        return this.rawName;
    }
}
