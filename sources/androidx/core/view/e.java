package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d, f {
    public final /* synthetic */ int a = 0;
    public ClipData b;
    public int c;
    public int d;
    public Uri e;
    public Bundle f;

    public e(e eVar) {
        ClipData clipData = eVar.b;
        clipData.getClass();
        this.b = clipData;
        int i = eVar.c;
        androidx.core.util.e.d(i, 0, 5, "source");
        this.c = i;
        int i2 = eVar.d;
        if ((i2 & 1) != i2) {
            androidx.compose.ui.graphics.colorspace.c.n("Requested flags 0x", Integer.toHexString(i2), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.d = i2;
        this.e = eVar.e;
        this.f = eVar.f;
    }

    @Override // androidx.core.view.f
    public int a() {
        return this.c;
    }

    @Override // androidx.core.view.d
    public void b(Uri uri) {
        this.e = uri;
    }

    @Override // androidx.core.view.d
    public g build() {
        return new g(new e(this));
    }

    @Override // androidx.core.view.f
    public ContentInfo c() {
        return null;
    }

    @Override // androidx.core.view.f
    public ClipData d() {
        return this.b;
    }

    @Override // androidx.core.view.d
    public void e(int i) {
        this.d = i;
    }

    @Override // androidx.core.view.f
    public int f() {
        return this.d;
    }

    @Override // androidx.core.view.d
    public void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                Uri uri = this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.b.getDescription());
                sb.append(", source=");
                int i = this.c;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.d;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return androidx.camera.camera2.adapter.b0.d(this.f != null ? ", hasExtras" : "", "}", sb);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ e() {
    }
}
