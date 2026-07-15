package com.google.protobuf;

import com.google.android.gms.auth.api.phone.IncomingCallRetriever;
import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r BOOL;
    public static final r BOOL_LIST;
    public static final r BOOL_LIST_PACKED;
    public static final r BYTES;
    public static final r BYTES_LIST;
    public static final r DOUBLE;
    public static final r DOUBLE_LIST;
    public static final r DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final r ENUM;
    public static final r ENUM_LIST;
    public static final r ENUM_LIST_PACKED;
    public static final r FIXED32;
    public static final r FIXED32_LIST;
    public static final r FIXED32_LIST_PACKED;
    public static final r FIXED64;
    public static final r FIXED64_LIST;
    public static final r FIXED64_LIST_PACKED;
    public static final r FLOAT;
    public static final r FLOAT_LIST;
    public static final r FLOAT_LIST_PACKED;
    public static final r GROUP;
    public static final r GROUP_LIST;
    public static final r INT32;
    public static final r INT32_LIST;
    public static final r INT32_LIST_PACKED;
    public static final r INT64;
    public static final r INT64_LIST;
    public static final r INT64_LIST_PACKED;
    public static final r MAP;
    public static final r MESSAGE;
    public static final r MESSAGE_LIST;
    public static final r SFIXED32;
    public static final r SFIXED32_LIST;
    public static final r SFIXED32_LIST_PACKED;
    public static final r SFIXED64;
    public static final r SFIXED64_LIST;
    public static final r SFIXED64_LIST_PACKED;
    public static final r SINT32;
    public static final r SINT32_LIST;
    public static final r SINT32_LIST_PACKED;
    public static final r SINT64;
    public static final r SINT64_LIST;
    public static final r SINT64_LIST_PACKED;
    public static final r STRING;
    public static final r STRING_LIST;
    public static final r UINT32;
    public static final r UINT32_LIST;
    public static final r UINT32_LIST_PACKED;
    public static final r UINT64;
    public static final r UINT64_LIST;
    public static final r UINT64_LIST_PACKED;
    private static final r[] VALUES;
    private final q collection;
    private final Class<?> elementType;
    private final int id;
    private final h0 javaType;
    private final boolean primitiveScalar;

    static {
        q qVar = q.SCALAR;
        h0 h0Var = h0.DOUBLE;
        r rVar = new r("DOUBLE", 0, 0, qVar, h0Var);
        DOUBLE = rVar;
        h0 h0Var2 = h0.FLOAT;
        r rVar2 = new r("FLOAT", 1, 1, qVar, h0Var2);
        FLOAT = rVar2;
        h0 h0Var3 = h0.LONG;
        r rVar3 = new r("INT64", 2, 2, qVar, h0Var3);
        INT64 = rVar3;
        r rVar4 = new r("UINT64", 3, 3, qVar, h0Var3);
        UINT64 = rVar4;
        h0 h0Var4 = h0.INT;
        r rVar5 = new r("INT32", 4, 4, qVar, h0Var4);
        INT32 = rVar5;
        r rVar6 = new r("FIXED64", 5, 5, qVar, h0Var3);
        FIXED64 = rVar6;
        r rVar7 = new r("FIXED32", 6, 6, qVar, h0Var4);
        FIXED32 = rVar7;
        h0 h0Var5 = h0.BOOLEAN;
        r rVar8 = new r("BOOL", 7, 7, qVar, h0Var5);
        BOOL = rVar8;
        h0 h0Var6 = h0.STRING;
        r rVar9 = new r("STRING", 8, 8, qVar, h0Var6);
        STRING = rVar9;
        h0 h0Var7 = h0.MESSAGE;
        r rVar10 = new r(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 9, 9, qVar, h0Var7);
        MESSAGE = rVar10;
        h0 h0Var8 = h0.BYTE_STRING;
        r rVar11 = new r("BYTES", 10, 10, qVar, h0Var8);
        BYTES = rVar11;
        r rVar12 = new r("UINT32", 11, 11, qVar, h0Var4);
        UINT32 = rVar12;
        h0 h0Var9 = h0.ENUM;
        r rVar13 = new r("ENUM", 12, 12, qVar, h0Var9);
        ENUM = rVar13;
        r rVar14 = new r("SFIXED32", 13, 13, qVar, h0Var4);
        SFIXED32 = rVar14;
        r rVar15 = new r("SFIXED64", 14, 14, qVar, h0Var3);
        SFIXED64 = rVar15;
        r rVar16 = new r("SINT32", 15, 15, qVar, h0Var4);
        SINT32 = rVar16;
        r rVar17 = new r("SINT64", 16, 16, qVar, h0Var3);
        SINT64 = rVar17;
        r rVar18 = new r("GROUP", 17, 17, qVar, h0Var7);
        GROUP = rVar18;
        q qVar2 = q.VECTOR;
        r rVar19 = new r("DOUBLE_LIST", 18, 18, qVar2, h0Var);
        DOUBLE_LIST = rVar19;
        r rVar20 = new r("FLOAT_LIST", 19, 19, qVar2, h0Var2);
        FLOAT_LIST = rVar20;
        r rVar21 = new r("INT64_LIST", 20, 20, qVar2, h0Var3);
        INT64_LIST = rVar21;
        r rVar22 = new r("UINT64_LIST", 21, 21, qVar2, h0Var3);
        UINT64_LIST = rVar22;
        r rVar23 = new r("INT32_LIST", 22, 22, qVar2, h0Var4);
        INT32_LIST = rVar23;
        r rVar24 = new r("FIXED64_LIST", 23, 23, qVar2, h0Var3);
        FIXED64_LIST = rVar24;
        r rVar25 = new r("FIXED32_LIST", 24, 24, qVar2, h0Var4);
        FIXED32_LIST = rVar25;
        r rVar26 = new r("BOOL_LIST", 25, 25, qVar2, h0Var5);
        BOOL_LIST = rVar26;
        r rVar27 = new r("STRING_LIST", 26, 26, qVar2, h0Var6);
        STRING_LIST = rVar27;
        r rVar28 = new r("MESSAGE_LIST", 27, 27, qVar2, h0Var7);
        MESSAGE_LIST = rVar28;
        r rVar29 = new r("BYTES_LIST", 28, 28, qVar2, h0Var8);
        BYTES_LIST = rVar29;
        r rVar30 = new r("UINT32_LIST", 29, 29, qVar2, h0Var4);
        UINT32_LIST = rVar30;
        r rVar31 = new r("ENUM_LIST", 30, 30, qVar2, h0Var9);
        ENUM_LIST = rVar31;
        r rVar32 = new r("SFIXED32_LIST", 31, 31, qVar2, h0Var4);
        SFIXED32_LIST = rVar32;
        r rVar33 = new r("SFIXED64_LIST", 32, 32, qVar2, h0Var3);
        SFIXED64_LIST = rVar33;
        r rVar34 = new r("SINT32_LIST", 33, 33, qVar2, h0Var4);
        SINT32_LIST = rVar34;
        r rVar35 = new r("SINT64_LIST", 34, 34, qVar2, h0Var3);
        SINT64_LIST = rVar35;
        q qVar3 = q.PACKED_VECTOR;
        r rVar36 = new r("DOUBLE_LIST_PACKED", 35, 35, qVar3, h0Var);
        DOUBLE_LIST_PACKED = rVar36;
        r rVar37 = new r("FLOAT_LIST_PACKED", 36, 36, qVar3, h0Var2);
        FLOAT_LIST_PACKED = rVar37;
        r rVar38 = new r("INT64_LIST_PACKED", 37, 37, qVar3, h0Var3);
        INT64_LIST_PACKED = rVar38;
        r rVar39 = new r("UINT64_LIST_PACKED", 38, 38, qVar3, h0Var3);
        UINT64_LIST_PACKED = rVar39;
        r rVar40 = new r("INT32_LIST_PACKED", 39, 39, qVar3, h0Var4);
        INT32_LIST_PACKED = rVar40;
        r rVar41 = new r("FIXED64_LIST_PACKED", 40, 40, qVar3, h0Var3);
        FIXED64_LIST_PACKED = rVar41;
        r rVar42 = new r("FIXED32_LIST_PACKED", 41, 41, qVar3, h0Var4);
        FIXED32_LIST_PACKED = rVar42;
        r rVar43 = new r("BOOL_LIST_PACKED", 42, 42, qVar3, h0Var5);
        BOOL_LIST_PACKED = rVar43;
        r rVar44 = new r("UINT32_LIST_PACKED", 43, 43, qVar3, h0Var4);
        UINT32_LIST_PACKED = rVar44;
        r rVar45 = new r("ENUM_LIST_PACKED", 44, 44, qVar3, h0Var9);
        ENUM_LIST_PACKED = rVar45;
        r rVar46 = new r("SFIXED32_LIST_PACKED", 45, 45, qVar3, h0Var4);
        SFIXED32_LIST_PACKED = rVar46;
        r rVar47 = new r("SFIXED64_LIST_PACKED", 46, 46, qVar3, h0Var3);
        SFIXED64_LIST_PACKED = rVar47;
        r rVar48 = new r("SINT32_LIST_PACKED", 47, 47, qVar3, h0Var4);
        SINT32_LIST_PACKED = rVar48;
        r rVar49 = new r("SINT64_LIST_PACKED", 48, 48, qVar3, h0Var3);
        SINT64_LIST_PACKED = rVar49;
        r rVar50 = new r("GROUP_LIST", 49, 49, qVar2, h0Var7);
        GROUP_LIST = rVar50;
        r rVar51 = new r("MAP", 50, 50, q.MAP, h0.VOID);
        MAP = rVar51;
        $VALUES = new r[]{rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9, rVar10, rVar11, rVar12, rVar13, rVar14, rVar15, rVar16, rVar17, rVar18, rVar19, rVar20, rVar21, rVar22, rVar23, rVar24, rVar25, rVar26, rVar27, rVar28, rVar29, rVar30, rVar31, rVar32, rVar33, rVar34, rVar35, rVar36, rVar37, rVar38, rVar39, rVar40, rVar41, rVar42, rVar43, rVar44, rVar45, rVar46, rVar47, rVar48, rVar49, rVar50, rVar51};
        EMPTY_TYPES = new Type[0];
        r[] rVarArrValues = values();
        VALUES = new r[rVarArrValues.length];
        for (r rVar52 : rVarArrValues) {
            VALUES[rVar52.id] = rVar52;
        }
    }

    public r(String str, int i, int i2, q qVar, h0 h0Var) {
        int i3;
        this.id = i2;
        this.collection = qVar;
        this.javaType = h0Var;
        int i4 = p.a[qVar.ordinal()];
        if (i4 == 1 || i4 == 2) {
            this.elementType = h0Var.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (qVar != q.SCALAR || (i3 = p.b[h0Var.ordinal()]) == 1 || i3 == 2 || i3 == 3) ? false : true;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }
}
