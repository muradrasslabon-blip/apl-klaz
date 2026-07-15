package com.google.android.ads.mediationtestsuite.dataobjects;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.ads.mediationtestsuite.utils.q;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.VersionInfo;
import com.google.gson.annotations.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkAdapter implements Parcelable {
    public static final Parcelable.Creator<NetworkAdapter> CREATOR = new AnonymousClass1();
    private boolean adapterPresent;

    @b("className")
    private String className;

    @b("format")
    private AdFormat format;
    private boolean initializerPresent;

    @b("is_rtb")
    private boolean isRtbAdapter;
    private Network network;

    @b("networkLabel")
    private String networkLabel;

    @b("serverParameters")
    private Map<String, String> serverParameters;

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.NetworkAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class AnonymousClass1 implements Parcelable.Creator<NetworkAdapter> {
        @Override // android.os.Parcelable.Creator
        public final NetworkAdapter createFromParcel(Parcel parcel) {
            return new NetworkAdapter(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final NetworkAdapter[] newArray(int i) {
            return new NetworkAdapter[i];
        }
    }

    private NetworkAdapter(Parcel parcel) {
        boolean[] zArr = new boolean[3];
        parcel.readBooleanArray(zArr);
        this.adapterPresent = zArr[0];
        this.isRtbAdapter = zArr[1];
        this.initializerPresent = zArr[2];
        this.format = AdFormat.from(parcel.readString());
        this.className = parcel.readString();
        this.networkLabel = parcel.readString();
        this.network = (Network) parcel.readParcelable(Network.class.getClassLoader());
        this.serverParameters = new HashMap();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.serverParameters.put(parcel.readString(), parcel.readString());
        }
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        try {
            Class.forName(this.className);
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        this.adapterPresent = z;
        String strF = f();
        if (strF != null) {
            try {
                Class.forName(strF);
                z2 = true;
            } catch (ClassNotFoundException unused2) {
            }
            this.initializerPresent = z2;
        }
    }

    public final Adapter b() {
        Class<?> clsLoadClass;
        Class<?> clsLoadClass2;
        try {
            clsLoadClass = NetworkAdapter.class.getClassLoader().loadClass(this.className);
        } catch (Exception unused) {
        }
        if (clsLoadClass != null && Adapter.class.isAssignableFrom(clsLoadClass)) {
            return (Adapter) clsLoadClass.asSubclass(Adapter.class).getConstructor(null).newInstance(null);
        }
        if (f() != null && (clsLoadClass2 = NetworkAdapter.class.getClassLoader().loadClass(f())) != null && Adapter.class.isAssignableFrom(clsLoadClass2)) {
            return (Adapter) clsLoadClass2.asSubclass(Adapter.class).getConstructor(null).newInstance(null);
        }
        return null;
    }

    public final String c() {
        return this.className;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final AdFormat e() {
        return this.format;
    }

    public final String f() {
        Network network = this.network;
        if (network != null) {
            return network.e();
        }
        return null;
    }

    public final Network h() {
        return this.network;
    }

    public final String i() {
        return (q.d().b && this.networkLabel.equals("AdMob")) ? "Ad Manager" : this.networkLabel;
    }

    public final VersionInfo j() {
        Adapter adapterB = b();
        if (adapterB == null) {
            return null;
        }
        return adapterB.getSDKVersionInfo();
    }

    public final Map k() {
        return this.serverParameters;
    }

    public final VersionInfo l() {
        Adapter adapterB = b();
        if (adapterB == null) {
            return null;
        }
        return adapterB.getVersionInfo();
    }

    public final boolean n() {
        return this.adapterPresent;
    }

    public final boolean o() {
        return this.isRtbAdapter;
    }

    public final void q(String str) {
        this.className = str;
    }

    public final void s(AdFormat adFormat) {
        this.format = adFormat;
    }

    public final void t(Network network) {
        this.network = network;
    }

    public final void u(String str) {
        this.networkLabel = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBooleanArray(new boolean[]{this.adapterPresent, this.isRtbAdapter, this.initializerPresent});
        parcel.writeString(this.format.getFormatString());
        parcel.writeString(this.className);
        parcel.writeString(this.networkLabel);
        parcel.writeParcelable(this.network, 0);
        parcel.writeInt(this.serverParameters.size());
        for (String str : this.serverParameters.keySet()) {
            parcel.writeString(str);
            parcel.writeString(this.serverParameters.get(str));
        }
    }

    public NetworkAdapter() {
        this.serverParameters = new HashMap();
    }

    public /* synthetic */ NetworkAdapter(Parcel parcel, AnonymousClass1 anonymousClass1) {
        this(parcel);
    }
}
