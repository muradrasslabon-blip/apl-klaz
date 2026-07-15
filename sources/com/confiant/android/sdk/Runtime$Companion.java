package com.confiant.android.sdk;

import android.os.Build;
import android.webkit.WebView;
import com.confiant.android.sdk.Environment;
import com.confiant.android.sdk.Error;
import com.confiant.android.sdk.Result;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Runtime$Companion {
    public static Result b(boolean z, boolean z2, boolean z3, boolean z4, int[] iArr) {
        Result failure;
        Result failure2;
        Result failure3;
        Result failure4;
        Result failure5;
        Object failure6;
        kotlin.c0 c0Var = kotlin.c0.a;
        ReentrantLock reentrantLock = a3.b;
        reentrantLock.lock();
        try {
            if (a3.c) {
                failure3 = new Result.Failure(Error.RuntimeAlreadyInitialized.f);
            } else {
                n4 n4Var = n4.a;
                try {
                    System.loadLibrary("nhook");
                    failure = new Result.Success(c0Var);
                } catch (Throwable th) {
                    n4 n4Var2 = n4.a;
                    UnsatisfiedLinkError unsatisfiedLinkError = !(th instanceof UnsatisfiedLinkError) ? null : th;
                    Result failure7 = unsatisfiedLinkError == null ? new Result.Failure(c0Var) : new Result.Success(unsatisfiedLinkError);
                    if (!(failure7 instanceof Result.Success)) {
                        if (failure7 instanceof Result.Failure) {
                            throw th;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    failure = new Result.Failure(((Result.Success) failure7).a);
                }
                if (failure instanceof Result.Success) {
                    failure2 = new Result.Success(((Result.Success) failure).a);
                } else {
                    if (!(failure instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    UnsatisfiedLinkError unsatisfiedLinkError2 = (UnsatisfiedLinkError) ((Result.Failure) failure).a;
                    int i = Error.RuntimeInitializationLoadFailed.f;
                    failure2 = new Result.Failure(w0.a(unsatisfiedLinkError2));
                }
                if (failure2 instanceof Result.Success) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    strArr.getClass();
                    String str = (String) kotlin.collections.t.y(strArr);
                    if (str == null) {
                        str = "<unknown>";
                    }
                    String.format("HM.initialize hardware %s", Arrays.copyOf(new Object[]{str}, 1));
                    try {
                        Runtime$Companion runtime$Companion = a3.a;
                        Environment.Companion.getClass();
                        failure4 = new Result.Success(runtime$Companion.nativeInitialize(Environment.b.a, z, z2, z3, z4, iArr));
                    } catch (Throwable th2) {
                        failure4 = new Result.Failure(th2);
                    }
                    if (failure4 instanceof Result.Success) {
                        failure5 = new Result.Success(((Result.Success) failure4).a);
                    } else {
                        if (!(failure4 instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String message = ((Throwable) ((Result.Failure) failure4).a).getMessage();
                        if (message == null) {
                            message = "Unexpected exception thrown";
                        }
                        failure5 = new Result.Failure(message);
                    }
                    if (failure5 instanceof Result.Success) {
                        failure6 = ((Result.Success) failure5).a;
                    } else {
                        if (!(failure5 instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        failure6 = new Result.Failure((String) ((Result.Failure) failure5).a);
                    }
                    Result result = (Result) failure6;
                    if (result == null) {
                        failure3 = new Result.Failure(Error.RuntimeInitializationFailedUnspecified.f);
                    } else if (result instanceof Result.Success) {
                        a3.c = true;
                        failure3 = new Result.Success(c0Var);
                    } else {
                        if (!(result instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String str2 = (String) ((Result.Failure) result).a;
                        int i2 = Error.RuntimeInitializationFailedWithErrorMessage.f;
                        failure3 = new Result.Failure(v0.a(str2));
                    }
                } else {
                    if (!(failure2 instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    failure3 = failure2;
                }
            }
            reentrantLock.unlock();
            return failure3;
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    private final native Result<Object, String> nativeInitialize(Environment.Android android2, boolean z, boolean z2, boolean z3, boolean z4, int[] iArr);

    private final native Result<Long, String> nativeInstallHook(Method method, Method method2);

    private final native boolean nativeUninstallHook(long j);

    public final m2 a(com.adyen.checkout.components.core.internal.provider.b bVar, com.adyen.checkout.components.core.internal.provider.b bVar2) {
        Result failure;
        Object obj;
        Result failure2;
        Object obj2;
        m2 s2Var;
        n4 n4Var = n4.a;
        try {
            failure = new Result.Success(WebView.class.getDeclaredMethod("loadDataWithBaseURL", (Class[]) Arrays.copyOf((Class[]) bVar.a, 5)));
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Success) {
            obj = ((Result.Success) failure).a;
        } else {
            if (!(failure instanceof Result.Failure)) {
                androidx.transition.l0.r();
                return null;
            }
            obj = null;
        }
        Method method = (Method) obj;
        if (method == null) {
            return new u2();
        }
        n4 n4Var2 = n4.a;
        try {
            failure2 = new Result.Success(WebView_Hooks.class.getDeclaredMethod("loadDataWithBaseURL", (Class[]) Arrays.copyOf((Class[]) bVar2.a, 5)));
        } catch (Throwable th2) {
            failure2 = new Result.Failure(th2);
        }
        if (failure2 instanceof Result.Success) {
            obj2 = ((Result.Success) failure2).a;
        } else {
            if (!(failure2 instanceof Result.Failure)) {
                androidx.transition.l0.r();
                return null;
            }
            obj2 = null;
        }
        Method method2 = (Method) obj2;
        if (method2 == null) {
            return new v2();
        }
        Result<Long, String> resultNativeInstallHook = nativeInstallHook(method, method2);
        if (resultNativeInstallHook == null) {
            return new s2("HM.install unspecified result");
        }
        if (resultNativeInstallHook instanceof Result.Success) {
            s2Var = new t2(((Number) ((Result.Success) resultNativeInstallHook).a).longValue());
        } else {
            if (!(resultNativeInstallHook instanceof Result.Failure)) {
                androidx.transition.l0.r();
                return null;
            }
            s2Var = new s2((String) ((Result.Failure) resultNativeInstallHook).a);
        }
        return s2Var;
    }

    public final z2 c(m2 m2Var) {
        if (m2Var instanceof s2) {
            return z2.a;
        }
        if (m2Var instanceof u2) {
            return z2.a;
        }
        if (m2Var instanceof v2) {
            return z2.a;
        }
        if (m2Var instanceof t2) {
            return nativeUninstallHook(((t2) m2Var).b) ? z2.b : z2.c;
        }
        androidx.transition.l0.r();
        return null;
    }

    public final native int getOriginalCallPolicy();

    public final native void nativeInvokeCallOriginalVoidMethod(long j, Object obj, Object[] objArr);

    public final native void pauseHook(long j);

    public final native void unpauseHook(long j);

    public final native WebView unsafeCastToWebView(WebView webView);
}
