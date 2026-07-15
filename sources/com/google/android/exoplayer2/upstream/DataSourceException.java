package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataSourceException extends IOException {
    public final int a;

    public DataSourceException(int i) {
        this.a = i;
    }

    public DataSourceException(int i, Exception exc) {
        super(exc);
        this.a = i;
    }

    public DataSourceException(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
