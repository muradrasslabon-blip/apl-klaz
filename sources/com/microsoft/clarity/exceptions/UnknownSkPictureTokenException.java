package com.microsoft.clarity.exceptions;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class UnknownSkPictureTokenException extends Exception {
    public final String a;
    public final String b;

    public UnknownSkPictureTokenException(String str, String str2, String str3) {
        super(str);
        this.a = str2;
        this.b = str3;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder("Unknown SkPicture token '");
        sb.append(this.a);
        sb.append("' in module '");
        return b0.d(this.b, "'.", sb);
    }
}
