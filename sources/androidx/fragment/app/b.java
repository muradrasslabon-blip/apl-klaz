package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new BackStackRecordState(parcel);
            case 1:
                return new BackStackState(parcel);
            case 2:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.e = null;
                fragmentManagerState.f = new ArrayList();
                fragmentManagerState.g = new ArrayList();
                fragmentManagerState.a = parcel.createStringArrayList();
                fragmentManagerState.b = parcel.createStringArrayList();
                fragmentManagerState.c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
                fragmentManagerState.d = parcel.readInt();
                fragmentManagerState.e = parcel.readString();
                fragmentManagerState.f = parcel.createStringArrayList();
                fragmentManagerState.g = parcel.createTypedArrayList(BackStackState.CREATOR);
                fragmentManagerState.h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
                return fragmentManagerState;
            default:
                return new FragmentState(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new BackStackRecordState[i];
            case 1:
                return new BackStackState[i];
            case 2:
                return new FragmentManagerState[i];
            default:
                return new FragmentState[i];
        }
    }
}
