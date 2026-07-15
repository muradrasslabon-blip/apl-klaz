package io.reactivex.rxjava3.internal.disposables;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements io.reactivex.rxjava3.disposables.b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b DISPOSED;

    static {
        b bVar = new b("DISPOSED", 0);
        DISPOSED = bVar;
        $VALUES = new b[]{bVar};
    }

    public static void a(AtomicReference atomicReference) {
        io.reactivex.rxjava3.disposables.b bVar;
        io.reactivex.rxjava3.disposables.b bVar2 = (io.reactivex.rxjava3.disposables.b) atomicReference.get();
        b bVar3 = DISPOSED;
        if (bVar2 == bVar3 || (bVar = (io.reactivex.rxjava3.disposables.b) atomicReference.getAndSet(bVar3)) == bVar3 || bVar == null) {
            return;
        }
        bVar.b();
    }

    public static boolean c(AtomicReference atomicReference, io.reactivex.rxjava3.disposables.b bVar) {
        while (true) {
            io.reactivex.rxjava3.disposables.b bVar2 = (io.reactivex.rxjava3.disposables.b) atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.b();
                return false;
            }
            while (!atomicReference.compareAndSet(bVar2, bVar)) {
                if (atomicReference.get() != bVar2) {
                    break;
                }
            }
            return true;
        }
    }

    public static boolean d(AtomicReference atomicReference, io.reactivex.rxjava3.disposables.b bVar) {
        Objects.requireNonNull(bVar, "d is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.b();
                if (atomicReference.get() == DISPOSED) {
                    return false;
                }
                io.reactivex.rxjava3.plugins.a.g(new ProtocolViolationException("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean e(io.reactivex.rxjava3.disposables.b bVar, io.reactivex.rxjava3.disposables.b bVar2) {
        if (bVar2 == null) {
            io.reactivex.rxjava3.plugins.a.g(new NullPointerException("next is null"));
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar2.b();
        io.reactivex.rxjava3.plugins.a.g(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
    }
}
