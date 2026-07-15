package com.microsoft.clarity.models.project;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final String a;

    public c(String str) {
        this.a = str;
    }

    public final String toString() {
        return b0.d(this.a, "\"}", new StringBuilder("{\"screenName\": \""));
    }
}
