package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {
    public final int a;

    public FirebaseRemoteConfigServerException(String str) {
        super(str);
        this.a = -1;
    }

    public FirebaseRemoteConfigServerException(int i, String str, FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) {
        super(str, firebaseRemoteConfigServerException);
        this.a = i;
    }

    public FirebaseRemoteConfigServerException(int i, String str, int i2) {
        super(str);
        this.a = i;
    }

    public FirebaseRemoteConfigServerException(int i, String str) {
        super(str);
        this.a = i;
    }
}
