package ebk.data.services.auth;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AuthenticationRefreshTokenException extends Exception {
    public final Throwable a;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Fatal extends AuthenticationRefreshTokenException {
        public final Throwable b;
        public final String c;

        public Fatal(Throwable th) {
            super("Fatal authentication error: ".concat("Token refresh failed - authentication required"), th);
            this.b = th;
            this.c = "Token refresh failed - authentication required";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Fatal)) {
                return false;
            }
            Fatal fatal = (Fatal) obj;
            return kotlin.jvm.internal.n.d(this.b, fatal.b) && kotlin.jvm.internal.n.d(this.c, fatal.c);
        }

        @Override // ebk.data.services.auth.AuthenticationRefreshTokenException, java.lang.Throwable
        public final Throwable getCause() {
            return this.b;
        }

        public final int hashCode() {
            Throwable th = this.b;
            return this.c.hashCode() + ((th == null ? 0 : th.hashCode()) * 31);
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Fatal(cause=" + this.b + ", reason=" + this.c + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Transient extends AuthenticationRefreshTokenException {
        public final Throwable b;

        /* JADX WARN: Illegal instructions before constructor call */
        public Transient(Throwable th) {
            String message = th.getMessage();
            super(message == null ? "Transient token refresh failure" : message, th);
            this.b = th;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Transient) && kotlin.jvm.internal.n.d(this.b, ((Transient) obj).b);
        }

        @Override // ebk.data.services.auth.AuthenticationRefreshTokenException, java.lang.Throwable
        public final Throwable getCause() {
            return this.b;
        }

        public final int hashCode() {
            Throwable th = this.b;
            if (th == null) {
                return 0;
            }
            return th.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return com.adyen.checkout.components.core.internal.data.model.i.f("Transient(cause=", ")", this.b);
        }
    }

    public AuthenticationRefreshTokenException(String str, Throwable th) {
        super(str, th);
        this.a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.a;
    }
}
