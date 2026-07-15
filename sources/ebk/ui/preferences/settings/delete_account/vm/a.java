package ebk.ui.preferences.settings.delete_account.vm;

import ebk.data.entities.models.AccountDeletionError;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final AccountDeletionError a;

    public a(AccountDeletionError accountDeletionError) {
        this.a = accountDeletionError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && n.d(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        AccountDeletionError accountDeletionError = this.a;
        if (accountDeletionError == null) {
            return 0;
        }
        return accountDeletionError.hashCode();
    }

    public final String toString() {
        return "ShowError(accountDeletionError=" + this.a + ")";
    }
}
