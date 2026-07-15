package de.kleinanzeigen.imagepicker.capture.vm;

import de.kleinanzeigen.imagepicker.model.Image;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final Image a;
    public final String b;

    public e(Image image) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        image.getClass();
        this.a = image;
        this.b = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.n.d(this.a, eVar.a) && kotlin.jvm.internal.n.d(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CaptureImageItem(image=" + this.a + ", key=" + this.b + ")";
    }
}
