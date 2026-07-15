package com.google.android.gms.internal.measurement;

import androidx.collection.a1;
import com.braze.l1;
import com.google.common.collect.n0;
import ebk.data.repository.messagebox.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class zzwl {
    private static final zzwj zza = zzwj.zza(Boolean.class);
    private final zzwl zzb;
    private final a1 zzc;
    private boolean zzd = false;

    public /* synthetic */ zzwl(zzwl zzwlVar, a1 a1Var, byte[] bArr) {
        if (zzwlVar != null) {
            j.K(zzwlVar.zzd);
        }
        this.zzb = zzwlVar;
        this.zzc = a1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzwl zza(zzwl zzwlVar, zzwl zzwlVar2) {
        if (zzwlVar.zzc()) {
            return zzwlVar2;
        }
        if (zzwlVar2.zzc()) {
            return zzwlVar;
        }
        n0<zzwl> n0VarK = n0.k(2, zzwlVar, zzwlVar2);
        if (n0VarK.isEmpty()) {
            return zzwk.zza;
        }
        if (n0VarK.size() == 1) {
            return (zzwl) n0VarK.iterator().next();
        }
        int i = 0;
        for (zzwl zzwlVar3 : n0VarK) {
            do {
                i += zzwlVar3.zzc.c;
                zzwlVar3 = zzwlVar3.zzb;
            } while (zzwlVar3 != null);
        }
        if (i == 0) {
            return zzwk.zza;
        }
        a1 a1Var = new a1(i);
        for (zzwl zzwlVar4 : n0VarK) {
            do {
                int i2 = 0;
                while (true) {
                    a1 a1Var2 = zzwlVar4.zzc;
                    if (i2 >= a1Var2.c) {
                        break;
                    }
                    j.L(a1Var.put((zzwj) a1Var2.g(i2), a1Var2.j(i2)) == null, "Duplicate bindings: %s", a1Var2.g(i2));
                    i2++;
                }
                zzwlVar4 = zzwlVar4.zzb;
            } while (zzwlVar4 != null);
        }
        return new zzwk(null, a1Var, 0 == true ? 1 : 0).zzb();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (zzwl zzwlVar = this; zzwlVar != null; zzwlVar = zzwlVar.zzb) {
            for (int i = 0; i < zzwlVar.zzc.c; i++) {
                sb.append("[");
                sb.append(this.zzc.j(i));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }

    public final zzwl zzb() {
        if (this.zzd) {
            l1.a("Already frozen");
            return null;
        }
        this.zzd = true;
        zzwl zzwlVar = this.zzb;
        return (zzwlVar == null || !this.zzc.isEmpty()) ? this : zzwlVar;
    }

    public final boolean zzc() {
        return this == zzwk.zza;
    }

    public final boolean zzd(zzwj zzwjVar) {
        if (this.zzc.containsKey(zzwjVar)) {
            return true;
        }
        zzwl zzwlVar = this.zzb;
        return zzwlVar != null && zzwlVar.zzd(zzwjVar);
    }

    public final boolean zze() {
        return this.zzd;
    }

    public final /* synthetic */ a1 zzg() {
        return this.zzc;
    }

    public final /* synthetic */ boolean zzh() {
        return this.zzd;
    }
}
