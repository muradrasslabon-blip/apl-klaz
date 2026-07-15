package com.google.android.ads.mediationtestsuite.dataobjects;

import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.ads.mediationtestsuite.utils.f;
import com.google.gson.annotations.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkSDK implements Parcelable {
    public static final Parcelable.Creator<NetworkSDK> CREATOR = new AnonymousClass1();
    private boolean installationDetected;
    private boolean manifestPresent;

    @b("requiredActivities")
    private List<String> requiredActivities;

    @b("requiredMetadata")
    private List<String> requiredMetadata;

    @b("requiredPermissions")
    private List<String> requiredPermissions;

    @b("requiredProviders")
    private List<String> requiredProviders;

    @b("requiredReceivers")
    private List<String> requiredReceivers;

    @b("sdkDetectionClass")
    private String sdkDetectionClass;
    private boolean sdkPresent;

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.NetworkSDK$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class AnonymousClass1 implements Parcelable.Creator<NetworkSDK> {
        @Override // android.os.Parcelable.Creator
        public final NetworkSDK createFromParcel(Parcel parcel) {
            return new NetworkSDK(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final NetworkSDK[] newArray(int i) {
            return new NetworkSDK[i];
        }
    }

    private NetworkSDK(Parcel parcel) {
        this.installationDetected = false;
        boolean[] zArr = new boolean[2];
        parcel.readBooleanArray(zArr);
        this.sdkPresent = zArr[0];
        this.manifestPresent = zArr[1];
        this.sdkDetectionClass = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.requiredActivities = arrayList;
        parcel.readStringList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.requiredPermissions = arrayList2;
        parcel.readStringList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        this.requiredReceivers = arrayList3;
        parcel.readStringList(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        this.requiredProviders = arrayList4;
        parcel.readStringList(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        this.requiredMetadata = arrayList5;
        parcel.readStringList(arrayList5);
    }

    public final void a() {
        boolean z;
        if (this.installationDetected) {
            return;
        }
        try {
            Class.forName(this.sdkDetectionClass);
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        this.sdkPresent = z;
        boolean z2 = true;
        for (String str : this.requiredActivities) {
            Iterator it = f.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((ActivityInfo) it.next()).name.equals(str)) {
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        }
        Iterator<String> it2 = this.requiredPermissions.iterator();
        while (it2.hasNext()) {
            if (!f.d.contains(it2.next())) {
                z2 = false;
            }
        }
        for (String str2 : this.requiredReceivers) {
            Iterator it3 = f.b.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (((ActivityInfo) it3.next()).name.equals(str2)) {
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        }
        for (String str3 : this.requiredProviders) {
            Iterator it4 = f.c.iterator();
            while (true) {
                if (it4.hasNext()) {
                    if (((ProviderInfo) it4.next()).name.equals(str3)) {
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        }
        for (String str4 : this.requiredMetadata) {
            Bundle bundle = f.e;
            if (bundle == null || !bundle.containsKey(str4)) {
                z2 = false;
            }
        }
        this.manifestPresent = z2;
        this.installationDetected = true;
    }

    public final boolean b() {
        a();
        return this.manifestPresent;
    }

    public final boolean c() {
        a();
        return this.sdkPresent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj instanceof NetworkSDK ? this.sdkDetectionClass.equals(((NetworkSDK) obj).sdkDetectionClass) : this == obj;
    }

    public final int hashCode() {
        return this.sdkDetectionClass.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.sdkDetectionClass);
        parcel.writeStringList(this.requiredActivities);
        parcel.writeStringList(this.requiredPermissions);
        parcel.writeStringList(this.requiredReceivers);
        parcel.writeStringList(this.requiredProviders);
        parcel.writeStringList(this.requiredMetadata);
    }

    public /* synthetic */ NetworkSDK(Parcel parcel, AnonymousClass1 anonymousClass1) {
        this(parcel);
    }
}
