package ebk.ui.payment.kyc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.room.coroutines.f;
import de.kleinanzeigen.imagepicker.editor.composables.i;
import ebk.data.entities.models.payment.v5;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class KYCInitData implements Parcelable {
    public static final Parcelable.Creator<KYCInitData> CREATOR = new ebk.ui.payment.cancel_reasons_bottom_sheet.state.b(26);
    public final String a;
    public final v5 b;
    public final ebk.ui.payment.kyc.state.e c;
    public final String d;
    public final List e;
    public final boolean f;
    public final String g;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ KYCInitData(java.lang.String r9, ebk.data.entities.models.payment.v5 r10, ebk.ui.payment.kyc.state.e r11, java.lang.String r12, java.util.ArrayList r13, boolean r14, java.lang.String r15, int r16) {
        /*
            r8 = this;
            r0 = r16 & 4
            if (r0 == 0) goto L6
            ebk.ui.payment.kyc.state.e r11 = ebk.ui.payment.kyc.state.e.PAYMENT
        L6:
            r3 = r11
            r11 = r16 & 8
            r0 = 0
            if (r11 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r12
        Lf:
            r11 = r16 & 16
            if (r11 == 0) goto L15
            r5 = r0
            goto L16
        L15:
            r5 = r13
        L16:
            r11 = r16 & 32
            if (r11 == 0) goto L1b
            r14 = 0
        L1b:
            r6 = r14
            r11 = r16 & 64
            if (r11 == 0) goto L25
            r7 = r0
            r1 = r9
            r2 = r10
            r0 = r8
            goto L29
        L25:
            r7 = r15
            r0 = r8
            r1 = r9
            r2 = r10
        L29:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.ui.payment.kyc.KYCInitData.<init>(java.lang.String, ebk.data.entities.models.payment.v5, ebk.ui.payment.kyc.state.e, java.lang.String, java.util.ArrayList, boolean, java.lang.String, int):void");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KYCInitData)) {
            return false;
        }
        KYCInitData kYCInitData = (KYCInitData) obj;
        return n.d(this.a, kYCInitData.a) && this.b == kYCInitData.b && this.c == kYCInitData.c && n.d(this.d, kYCInitData.d) && n.d(this.e, kYCInitData.e) && this.f == kYCInitData.f && n.d(this.g, kYCInitData.g);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.e;
        int iE = s.e((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31, this.f);
        String str2 = this.g;
        return iE + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KYCInitData(userId=");
        sb.append(this.a);
        sb.append(", paymentServiceProvider=");
        sb.append(this.b);
        sb.append(", startedFrom=");
        sb.append(this.c);
        sb.append(", conversationId=");
        sb.append(this.d);
        sb.append(", requirements=");
        i.y(sb, this.e, ", hasProvidedOtherPsp=", this.f, ", transactionId=");
        return b0.d(this.g, ")", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b.name());
        parcel.writeString(this.c.name());
        parcel.writeString(this.d);
        List list = this.e;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itR = f.r(parcel, 1, list);
            while (itR.hasNext()) {
                parcel.writeParcelable((Parcelable) itR.next(), i);
            }
        }
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeString(this.g);
    }

    public KYCInitData(String str, v5 v5Var, ebk.ui.payment.kyc.state.e eVar, String str2, List list, boolean z, String str3) {
        str.getClass();
        v5Var.getClass();
        eVar.getClass();
        this.a = str;
        this.b = v5Var;
        this.c = eVar;
        this.d = str2;
        this.e = list;
        this.f = z;
        this.g = str3;
    }
}
