package ebk.data.entities.models.ad;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.json.w {
    public final /* synthetic */ int a;
    public final /* synthetic */ String[] b;

    public /* synthetic */ g(int i, String[] strArr) {
        this.a = i;
        this.b = strArr;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        switch (this.a) {
        }
        return kotlinx.serialization.json.w.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        int i = this.a;
        String[] strArr = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof kotlinx.serialization.json.w) || !Arrays.equals(strArr, ((kotlinx.serialization.json.w) obj).names())) {
                    break;
                }
                break;
            default:
                if (!(obj instanceof kotlinx.serialization.json.w) || !Arrays.equals(strArr, ((kotlinx.serialization.json.w) obj).names())) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        int iHashCode;
        int i = this.a;
        String[] strArr = this.b;
        switch (i) {
            case 0:
                iHashCode = Arrays.hashCode(strArr);
                break;
            default:
                iHashCode = Arrays.hashCode(strArr);
                break;
        }
        return iHashCode ^ 397397176;
    }

    @Override // kotlinx.serialization.json.w
    public final /* synthetic */ String[] names() {
        int i = this.a;
        return this.b;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        int i = this.a;
        String string = Arrays.toString(this.b);
        switch (i) {
        }
        return androidx.appcompat.app.s.s("@kotlinx.serialization.json.JsonNames(names=", string, ")");
    }
}
