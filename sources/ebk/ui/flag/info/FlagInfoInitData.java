package ebk.ui.flag.info;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import ebk.core.navigator.ActivityInitData;
import ebk.ui.flag.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FlagInfoInitData implements ActivityInitData<FlagInfoActivity> {
    public static final Parcelable.Creator<FlagInfoInitData> CREATOR = new ebk.ui.common.text_input.d(13);
    public final k a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final ebk.core.tracking.meridian.constants.f h;

    public FlagInfoInitData(k kVar, int i, int i2, int i3, int i4, int i5, int i6, ebk.core.tracking.meridian.constants.f fVar) {
        kVar.getClass();
        fVar.getClass();
        this.a = kVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = fVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagInfoInitData)) {
            return false;
        }
        FlagInfoInitData flagInfoInitData = (FlagInfoInitData) obj;
        return this.a == flagInfoInitData.a && this.b == flagInfoInitData.b && this.c == flagInfoInitData.c && this.d == flagInfoInitData.d && this.e == flagInfoInitData.e && this.f == flagInfoInitData.f && this.g == flagInfoInitData.g && this.h == flagInfoInitData.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + s.c(this.g, s.c(this.f, s.c(this.e, s.c(this.d, s.c(this.c, s.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagInfoInitData(flagOrigin=");
        sb.append(this.a);
        sb.append(", toolbarTitleResId=");
        sb.append(this.b);
        sb.append(", section1TitleResId=");
        androidx.compose.material.c.v(sb, this.c, ", section1BodyResId=", this.d, ", section2TitleResId=");
        androidx.compose.material.c.v(sb, this.e, ", section2BodyResId=", this.f, ", section2BodyLinkResId=");
        sb.append(this.g);
        sb.append(", screenNameForTracking=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a.name());
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.h.name());
    }
}
