package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.c;
import com.google.firebase.perf.config.o;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.v1.g0;
import com.google.firebase.perf.v1.h0;
import com.google.firebase.perf.v1.i0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new c(27);
    public final String a;
    public final Timer b;
    public boolean c;

    public PerfSession(Parcel parcel) {
        this.c = false;
        this.a = parcel.readString();
        this.c = parcel.readByte() != 0;
        this.b = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }

    public static h0[] b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        h0[] h0VarArr = new h0[list.size()];
        h0 h0VarA = ((PerfSession) list.get(0)).a();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            h0 h0VarA2 = ((PerfSession) list.get(i)).a();
            if (z || !((PerfSession) list.get(i)).c) {
                h0VarArr[i] = h0VarA2;
            } else {
                h0VarArr[0] = h0VarA2;
                h0VarArr[i] = h0VarA;
                z = true;
            }
        }
        if (!z) {
            h0VarArr[0] = h0VarA;
        }
        return h0VarArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.firebase.perf.session.PerfSession c(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.perf.session.PerfSession.c(java.lang.String):com.google.firebase.perf.session.PerfSession");
    }

    public final h0 a() {
        g0 g0VarA = h0.A();
        g0VarA.h();
        h0.w((h0) g0VarA.b, this.a);
        if (this.c) {
            i0 i0Var = i0.GAUGES_AND_SYSTEM_EVENTS;
            g0VarA.h();
            h0.x((h0) g0VarA.b, i0Var);
        }
        return (h0) g0VarA.g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean e() {
        o oVar;
        long jLongValue;
        long jA = this.b.a() / 60000000;
        com.google.firebase.perf.config.a aVarE = com.google.firebase.perf.config.a.e();
        aVarE.getClass();
        synchronized (o.class) {
            try {
                if (o.c == null) {
                    o.c = new o();
                }
                oVar = o.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVarI = aVarE.i(oVar);
        if (!fVarI.b() || ((Long) fVarI.a()).longValue() <= 0) {
            f fVar = aVarE.a.getLong("fpr_session_max_duration_min");
            if (!fVar.b() || ((Long) fVar.a()).longValue() <= 0) {
                f fVarC = aVarE.c(oVar);
                jLongValue = (!fVarC.b() || ((Long) fVarC.a()).longValue() <= 0) ? 240L : ((Long) fVarC.a()).longValue();
            } else {
                aVarE.c.e(((Long) fVar.a()).longValue(), "com.google.firebase.perf.SessionsMaxDurationMinutes");
                jLongValue = ((Long) fVar.a()).longValue();
            }
        } else {
            jLongValue = ((Long) fVarI.a()).longValue();
        }
        return jA > jLongValue;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.b, 0);
    }

    public PerfSession(String str, com.adyen.checkout.sessions.core.internal.data.model.a aVar) {
        this.c = false;
        this.a = str;
        this.b = new Timer();
    }
}
