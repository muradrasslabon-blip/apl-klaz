package com.braze.enums;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class DataStoreValueType {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ DataStoreValueType[] $VALUES;
    public static final DataStoreValueType STRING = new DataStoreValueType("STRING", 0);
    public static final DataStoreValueType LONG = new DataStoreValueType("LONG", 1);
    public static final DataStoreValueType INT = new DataStoreValueType("INT", 2);
    public static final DataStoreValueType DOUBLE = new DataStoreValueType("DOUBLE", 3);
    public static final DataStoreValueType FLOAT = new DataStoreValueType("FLOAT", 4);
    public static final DataStoreValueType BOOLEAN = new DataStoreValueType("BOOLEAN", 5);
    public static final DataStoreValueType MAP = new DataStoreValueType("MAP", 6);
    public static final DataStoreValueType LIST = new DataStoreValueType("LIST", 7);

    private static final /* synthetic */ DataStoreValueType[] $values() {
        return new DataStoreValueType[]{STRING, LONG, INT, DOUBLE, FLOAT, BOOLEAN, MAP, LIST};
    }

    static {
        DataStoreValueType[] dataStoreValueTypeArr$values = $values();
        $VALUES = dataStoreValueTypeArr$values;
        $ENTRIES = g0.d(dataStoreValueTypeArr$values);
    }

    private DataStoreValueType(String str, int i) {
    }

    public static DataStoreValueType valueOf(String str) {
        return (DataStoreValueType) Enum.valueOf(DataStoreValueType.class, str);
    }

    public static DataStoreValueType[] values() {
        return (DataStoreValueType[]) $VALUES.clone();
    }
}
