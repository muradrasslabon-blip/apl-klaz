package com.microsoft.clarity.models.project;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum g {
    Unknown(0),
    IsExactly(1),
    StartsWith(2),
    EndsWith(3),
    Contains(4);

    public static final f Companion = new f();
    private final int value;

    g(int i) {
        this.value = i;
    }

    public final int a() {
        return this.value;
    }
}
