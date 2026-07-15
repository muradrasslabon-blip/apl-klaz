package com.google.android.exoplayer2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {
    public final Uri a;
    public final List b;
    public final List c;

    public d0(Uri uri, com.google.android.exoplayer2.drm.j jVar, com.auth0.android.result.b bVar) {
        List list = Collections.EMPTY_LIST;
        this.a = uri;
        this.b = list;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0) || !this.a.equals(((d0) obj).a)) {
            return false;
        }
        int i = com.google.android.exoplayer2.util.v.a;
        if (!com.google.android.exoplayer2.util.v.a(null, null) || !com.google.android.exoplayer2.util.v.a(null, null)) {
            return false;
        }
        List list = Collections.EMPTY_LIST;
        return list.equals(list) && list.equals(list);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 923521;
        List list = Collections.EMPTY_LIST;
        return (list.hashCode() + ((list.hashCode() + iHashCode) * 961)) * 31;
    }
}
