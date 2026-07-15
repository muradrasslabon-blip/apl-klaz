package org.bouncycastle.pqc.crypto.rainbow;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f CIRCUMZENITHAL;
    public static final f CLASSIC;
    public static final f COMPRESSED;

    static {
        f fVar = new f("CLASSIC", 0);
        CLASSIC = fVar;
        f fVar2 = new f("CIRCUMZENITHAL", 1);
        CIRCUMZENITHAL = fVar2;
        f fVar3 = new f("COMPRESSED", 2);
        COMPRESSED = fVar3;
        $VALUES = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
