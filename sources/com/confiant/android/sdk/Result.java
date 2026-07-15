package com.confiant.android.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Result<TypeContent, TypeError> {
    public static final Companion Companion = new Companion();

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Failure<TypeContent, TypeError> extends Result<TypeContent, TypeError> {
        public final Object a;

        public Failure(TypeError typeerror) {
            this.a = typeerror;
        }

        public final Object a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Success<TypeContent, TypeError> extends Result<TypeContent, TypeError> {
        public final Object a;

        public Success(TypeContent typecontent) {
            this.a = typecontent;
        }

        public final Object a() {
            return this.a;
        }
    }
}
