package com.kameleoon.targeting.condition;

import ebk.data.entities.models.ad.a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {
    private static final /* synthetic */ t[] $VALUES;
    public static final t AMONG_VALUES;
    public static final t ANY;
    public static final t CONTAINS;
    public static final t EQUAL;
    public static final t EXACT;
    public static final t FALSE;
    public static final t GREATER;
    public static final t LOWER;
    public static final t REGULAR_EXPRESSION;
    public static final t TRUE;
    public static final t UNDEFINED;
    public static final t UNKNOWN;

    static {
        t tVar = new t(a8.BACKEND_DEFINITION_UNDEFINED_1, 0);
        UNDEFINED = tVar;
        t tVar2 = new t("CONTAINS", 1);
        CONTAINS = tVar2;
        t tVar3 = new t("EXACT", 2);
        EXACT = tVar3;
        t tVar4 = new t("ANY", 3);
        ANY = tVar4;
        t tVar5 = new t("REGULAR_EXPRESSION", 4);
        REGULAR_EXPRESSION = tVar5;
        t tVar6 = new t("LOWER", 5);
        LOWER = tVar6;
        t tVar7 = new t("GREATER", 6);
        GREATER = tVar7;
        t tVar8 = new t("EQUAL", 7);
        EQUAL = tVar8;
        t tVar9 = new t("TRUE", 8);
        TRUE = tVar9;
        t tVar10 = new t("FALSE", 9);
        FALSE = tVar10;
        t tVar11 = new t("AMONG_VALUES", 10);
        AMONG_VALUES = tVar11;
        t tVar12 = new t("UNKNOWN", 11);
        UNKNOWN = tVar12;
        $VALUES = new t[]{tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7, tVar8, tVar9, tVar10, tVar11, tVar12};
    }

    public static t a(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException unused) {
            com.kameleoon.logging.b.f("Unexpected TargetingOperator: '%s'", str);
            return UNKNOWN;
        }
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
