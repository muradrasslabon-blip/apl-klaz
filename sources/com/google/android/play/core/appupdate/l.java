package com.google.android.play.core.appupdate;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public final int a;

    public l(int i) {
        this.a = i;
    }

    public static k a(int i) {
        k kVar = new k();
        kVar.a = i;
        kVar.b = (byte) (((byte) (kVar.b | 1)) | 2);
        return kVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof l) && this.a == ((l) obj).a;
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ 1237;
    }

    public final String toString() {
        return s.m(this.a, "AppUpdateOptions{appUpdateType=", ", allowAssetPackDeletion=false}");
    }
}
