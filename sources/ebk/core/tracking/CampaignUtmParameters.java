package ebk.core.tracking;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CampaignUtmParameters implements Parcelable {
    public static final Parcelable.Creator<CampaignUtmParameters> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(9);
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public CampaignUtmParameters(String str, String str2, String str3, String str4) {
        i.t(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean a() {
        return this.a.length() > 0 || this.b.length() > 0 || this.c.length() > 0 || this.d.length() > 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CampaignUtmParameters)) {
            return false;
        }
        CampaignUtmParameters campaignUtmParameters = (CampaignUtmParameters) obj;
        return n.d(this.a, campaignUtmParameters.a) && n.d(this.b, campaignUtmParameters.b) && n.d(this.c, campaignUtmParameters.c) && n.d(this.d, campaignUtmParameters.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return c.l(g1.w("CampaignUtmParameters(utmSource=", this.a, ", utmMedium=", this.b, ", utmCampaign="), this.c, ", utmContent=", this.d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public /* synthetic */ CampaignUtmParameters() {
        this("", "", "", "");
    }
}
