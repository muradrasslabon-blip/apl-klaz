package com.microsoft.clarity.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a Cordova;
    public static final a Ionic;
    public static final a Native;
    public static final a ReactNative;

    static {
        a aVar = new a("Native", 0);
        Native = aVar;
        a aVar2 = new a("Cordova", 1);
        Cordova = aVar2;
        a aVar3 = new a("ReactNative", 2);
        ReactNative = aVar3;
        a aVar4 = new a("Ionic", 3);
        Ionic = aVar4;
        $VALUES = new a[]{aVar, aVar2, aVar3, aVar4};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
