package com.adyen.checkout.components.core.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final com.adyen.checkout.ui.core.internal.util.l a;

    public o(com.adyen.checkout.ui.core.internal.util.l lVar) {
        this.a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.a == ((o) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() - 606401735;
    }

    public final String toString() {
        return "PermissionRequestData(requiredPermission=android.permission.WRITE_EXTERNAL_STORAGE, permissionCallback=" + this.a + ")";
    }
}
