package com.microsoft.clarity.models.project;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum b {
    Unknown(0),
    PNG(1),
    WEBP_LOSSY(2);

    public static final a Companion = new a();
    private final int value;

    b(int i) {
        this.value = i;
    }

    public final int a() {
        return this.value;
    }
}
