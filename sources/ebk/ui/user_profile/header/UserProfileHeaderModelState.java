package ebk.ui.user_profile.header;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.store.Store;
import ebk.data.entities.models.user_profile.PublicUserProfile;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class UserProfileHeaderModelState implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Idle extends UserProfileHeaderModelState {
        public static final Idle a = new Idle();
        public static final Parcelable.Creator<Idle> CREATOR = new a();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static abstract class LoadedHeader extends UserProfileHeaderModelState {
        public final PublicUserProfile a;

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class PrivateLoaded extends LoadedHeader {
            public static final Parcelable.Creator<PrivateLoaded> CREATOR = new b();
            public final PublicUserProfile b;
            public final boolean c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PrivateLoaded(PublicUserProfile publicUserProfile, boolean z) {
                super(publicUserProfile);
                publicUserProfile.getClass();
                this.b = publicUserProfile;
                this.c = z;
            }

            @Override // ebk.ui.user_profile.header.UserProfileHeaderModelState.LoadedHeader
            public final PublicUserProfile a() {
                return this.b;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PrivateLoaded)) {
                    return false;
                }
                PrivateLoaded privateLoaded = (PrivateLoaded) obj;
                return kotlin.jvm.internal.n.d(this.b, privateLoaded.b) && this.c == privateLoaded.c;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
            }

            public final String toString() {
                return "PrivateLoaded(publicUserProfile=" + this.b + ", shouldShowDivider=" + this.c + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeParcelable(this.b, i);
                parcel.writeInt(this.c ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class StoreLoaded extends LoadedHeader {
            public static final Parcelable.Creator<StoreLoaded> CREATOR = new c();
            public final Store b;
            public final PublicUserProfile c;
            public final boolean d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StoreLoaded(Store store, PublicUserProfile publicUserProfile, boolean z) {
                super(publicUserProfile);
                store.getClass();
                publicUserProfile.getClass();
                this.b = store;
                this.c = publicUserProfile;
                this.d = z;
            }

            @Override // ebk.ui.user_profile.header.UserProfileHeaderModelState.LoadedHeader
            public final PublicUserProfile a() {
                return this.c;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StoreLoaded)) {
                    return false;
                }
                StoreLoaded storeLoaded = (StoreLoaded) obj;
                return kotlin.jvm.internal.n.d(this.b, storeLoaded.b) && kotlin.jvm.internal.n.d(this.c, storeLoaded.c) && this.d == storeLoaded.d;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.d) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("StoreLoaded(store=");
                sb.append(this.b);
                sb.append(", publicUserProfile=");
                sb.append(this.c);
                sb.append(", shouldShowDivider=");
                return androidx.appcompat.app.s.y(sb, this.d, ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeParcelable(this.b, i);
                parcel.writeParcelable(this.c, i);
                parcel.writeInt(this.d ? 1 : 0);
            }
        }

        public LoadedHeader(PublicUserProfile publicUserProfile) {
            this.a = publicUserProfile;
        }

        public PublicUserProfile a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class LoadingStore extends UserProfileHeaderModelState {
        public static final Parcelable.Creator<LoadingStore> CREATOR = new d();
        public final String a;

        public LoadingStore(String str) {
            str.getClass();
            this.a = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LoadingStore) && kotlin.jvm.internal.n.d(this.a, ((LoadingStore) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return androidx.appcompat.app.s.s("LoadingStore(storeId=", this.a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class LoadingUser extends UserProfileHeaderModelState {
        public static final Parcelable.Creator<LoadingUser> CREATOR = new e();
        public final String a;

        public LoadingUser(String str) {
            str.getClass();
            this.a = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LoadingUser) && kotlin.jvm.internal.n.d(this.a, ((LoadingUser) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return androidx.appcompat.app.s.s("LoadingUser(userId=", this.a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ProfileLoadingStore extends UserProfileHeaderModelState {
        public static final Parcelable.Creator<ProfileLoadingStore> CREATOR = new f();
        public final String a;
        public final PublicUserProfile b;

        public ProfileLoadingStore(String str, PublicUserProfile publicUserProfile) {
            str.getClass();
            publicUserProfile.getClass();
            this.a = str;
            this.b = publicUserProfile;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProfileLoadingStore)) {
                return false;
            }
            ProfileLoadingStore profileLoadingStore = (ProfileLoadingStore) obj;
            return kotlin.jvm.internal.n.d(this.a, profileLoadingStore.a) && kotlin.jvm.internal.n.d(this.b, profileLoadingStore.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        public final String toString() {
            return "ProfileLoadingStore(storeId=" + this.a + ", publicUserProfile=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeParcelable(this.b, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class StoreLoadingProfile extends UserProfileHeaderModelState {
        public static final Parcelable.Creator<StoreLoadingProfile> CREATOR = new g();
        public final Store a;

        public StoreLoadingProfile(Store store) {
            store.getClass();
            this.a = store;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StoreLoadingProfile) && kotlin.jvm.internal.n.d(this.a, ((StoreLoadingProfile) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "StoreLoadingProfile(store=" + this.a + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeParcelable(this.a, i);
        }
    }
}
