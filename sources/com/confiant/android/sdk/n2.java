package com.confiant.android.sdk;

import com.confiant.android.sdk.Error;
import com.confiant.android.sdk.Result;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n2 {
    public final String a;
    public final Class b;

    public n2(Class cls, String str) {
        this.a = str;
        this.b = cls;
    }

    public final Result a(String str) {
        Result result;
        Result failure;
        n2 n2Var;
        Result failure2;
        String str2;
        Result.Success success;
        Result failure3;
        Method method;
        String str3;
        y2 y2Var;
        Result failure4;
        Result failure5;
        Class[] clsArr = new Class[0];
        kotlin.c0 c0Var = kotlin.c0.a;
        Class cls = this.b;
        n4 n4Var = n4.a;
        try {
            failure = new Result.Success(cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, 0)));
            result = null;
        } catch (Throwable th) {
            n4 n4Var2 = n4.a;
            NoSuchMethodException noSuchMethodException = !(th instanceof NoSuchMethodException) ? null : th;
            Result failure6 = noSuchMethodException == null ? new Result.Failure(c0Var) : new Result.Success(noSuchMethodException);
            if (failure6 instanceof Result.Success) {
                int i = Error.RuntimeClassMethodNameMethodNotFound.f;
                String strB = b();
                result = null;
                failure = new Result.Failure(new Error.RuntimeClassMethodNameMethodNotFound(androidx.compose.material.c.i("Runtime: method named <", str, "> not found on class <", strB, ">"), "runtimeClassMethodNameMethodNotFound", new c2(kotlin.collections.p0.d(m2.b(strB, "classDescription"), m2.b(str, AppMeasurementSdk.ConditionalUserProperty.NAME))), kotlin.collections.w0.b(m1.Runtime), null));
            } else {
                result = null;
                if (!(failure6 instanceof Result.Failure)) {
                    androidx.transition.l0.r();
                    return null;
                }
                int i2 = Error.RuntimeClassMethodNameGetMethodException.f;
                String strB2 = b();
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "None";
                }
                failure = new Result.Failure(new Error.RuntimeClassMethodNameGetMethodException(androidx.camera.camera2.adapter.b0.d(strB2, ">", androidx.camera.camera2.pipe.g1.w("Runtime: unexpected error <", localizedMessage, "> while getting method named <", str, "> on class <")), "runtimeClassMethodNameGetMethodException", new c2(kotlin.collections.p0.d(m2.b(strB2, "classDescription"), m2.b(str, AppMeasurementSdk.ConditionalUserProperty.NAME), m2.b(localizedMessage, "underlyingErrorDescription"))), kotlin.collections.w0.b(m1.Runtime), null));
            }
        }
        if (failure instanceof Result.Success) {
            Method method2 = (Method) ((Result.Success) failure).a;
            if (method2 == null) {
                int i3 = Error.RuntimeClassMethodNameMethodNull.f;
                String strB3 = b();
                failure2 = new Result.Failure(new Error.RuntimeClassMethodNameMethodNull(androidx.compose.material.c.i("Runtime: method reference is null for name <", str, "> on class <", strB3, ">"), "runtimeClassMethodNameMethodNull", new c2(kotlin.collections.p0.d(m2.b(strB3, "classDescription"), m2.b(str, AppMeasurementSdk.ConditionalUserProperty.NAME))), kotlin.collections.w0.b(m1.Runtime), null));
                n2Var = this;
            } else {
                int length = method2.getParameterTypes().length;
                if (length == 0) {
                    Class<?> returnType = method2.getReturnType();
                    returnType.getClass();
                    boolean zEquals = returnType.equals(Void.class);
                    x2 x2Var = x2.a;
                    if (zEquals) {
                        success = new Result.Success(x2Var);
                        str2 = "None";
                    } else {
                        str2 = "None";
                        if (returnType.equals(kotlin.c0.class)) {
                            success = new Result.Success(x2Var);
                        } else {
                            String canonicalName = returnType.getCanonicalName();
                            if (canonicalName == null) {
                                canonicalName = str2;
                            }
                            success = new Result.Success(new w2(new n2(returnType, canonicalName)));
                        }
                    }
                    y2 y2Var2 = (y2) success.a;
                    if (method2.isAccessible()) {
                        failure4 = new Result.Success(c0Var);
                        method = method2;
                        y2Var = y2Var2;
                    } else {
                        try {
                            method2.setAccessible(true);
                            failure3 = new Result.Success(c0Var);
                        } catch (Throwable th2) {
                            failure3 = new Result.Failure(th2);
                        }
                        if (failure3 instanceof Result.Success) {
                            method = method2;
                            y2Var = y2Var2;
                            failure4 = new Result.Success(((Result.Success) failure3).a);
                        } else {
                            if (!(failure3 instanceof Result.Failure)) {
                                androidx.transition.l0.r();
                                return result;
                            }
                            Throwable th3 = (Throwable) ((Result.Failure) failure3).a;
                            int i4 = Error.RuntimeClassMethodNameSetAccessibleException.f;
                            String strB4 = b();
                            String string = method2.toString();
                            string.getClass();
                            String strA = y2Var2.a();
                            String localizedMessage2 = th3.getLocalizedMessage();
                            if (localizedMessage2 == null) {
                                String str4 = str2;
                                method = method2;
                                str3 = str4;
                            } else {
                                method = method2;
                                str3 = localizedMessage2;
                            }
                            y2Var = y2Var2;
                            StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("Runtime: unexpected error <", str3, "> while setting accessibility for method <", string, "> named <");
                            androidx.compose.material.c.w(sbW, length, str, "> with <", "> arguments and return type <");
                            failure4 = new Result.Failure(new Error.RuntimeClassMethodNameSetAccessibleException(androidx.compose.material.c.l(sbW, strA, "> on class <", strB4, ">"), "runtimeClassMethodNameSetAccessibleException", new c2(kotlin.collections.p0.d(m2.b(strB4, "classDescription"), m2.b(str, AppMeasurementSdk.ConditionalUserProperty.NAME), m2.b(string, "platformMethodDescription"), new kotlin.m("numberOfArguments", new b2(length)), m2.b(strA, "returnTypeDescription"), m2.b(str3, "underlyingErrorDescription"))), kotlin.collections.w0.b(m1.Runtime), null));
                        }
                    }
                    if (failure4 instanceof Result.Success) {
                        n2Var = this;
                        failure5 = new Result.Success(new q2(str, n2Var, clsArr, y2Var, method));
                    } else {
                        n2Var = this;
                        if (!(failure4 instanceof Result.Failure)) {
                            androidx.transition.l0.r();
                            return result;
                        }
                        failure5 = new Result.Failure((Error) ((Result.Failure) failure4).a);
                    }
                    failure2 = failure5;
                } else {
                    n2Var = this;
                    int i5 = Error.RuntimeClassMethodNameWrongNumberOfArguments.f;
                    String strB5 = n2Var.b();
                    String string2 = method2.toString();
                    string2.getClass();
                    StringBuilder sbW2 = androidx.camera.camera2.pipe.g1.w("Runtime: method <", string2, "> named <", str, "> on class <");
                    sbW2.append(strB5);
                    sbW2.append("> has invalid number of arguments <");
                    sbW2.append(length);
                    sbW2.append(">, expected number of arguments is <0>");
                    failure2 = new Result.Failure(new Error.RuntimeClassMethodNameWrongNumberOfArguments(sbW2.toString(), "runtimeClassMethodNameWrongNumberOfArguments", new c2(kotlin.collections.p0.d(m2.b(strB5, "classDescription"), m2.b(str, AppMeasurementSdk.ConditionalUserProperty.NAME), m2.b(string2, "platformMethodDescription"), new kotlin.m("numberOfArguments", new b2(length)), new kotlin.m("expectedNumberOfArguments", new b2(0.0d)))), kotlin.collections.w0.b(m1.Runtime), null));
                }
            }
        } else {
            n2Var = this;
            if (!(failure instanceof Result.Failure)) {
                androidx.transition.l0.r();
                return result;
            }
            failure2 = new Result.Failure(((Result.Failure) failure).a);
        }
        if (failure2 instanceof Result.Success) {
            return new Result.Success(new r2(n2Var, str, (q2) ((Result.Success) failure2).a));
        }
        if (!(failure2 instanceof Result.Failure)) {
            androidx.transition.l0.r();
            return result;
        }
        Error error = (Error) ((Result.Failure) failure2).a;
        int i6 = Error.RuntimeClassPropertyNameGetMethod.f;
        String strB6 = n2Var.b();
        error.getClass();
        String strD = androidx.camera.camera2.adapter.b0.d(error.getLocalizedMessage(), ">.", androidx.camera.camera2.pipe.g1.w("Runtime: failed to get method for property named <", str, "> on class <", strB6, ">. Error <"));
        kotlin.m mVarB = m2.b(strB6, "classDescription");
        kotlin.m mVarB2 = m2.b(str, "propertyName");
        int i7 = Error.e;
        return new Result.Failure(new Error.RuntimeClassPropertyNameGetMethod(strD, "runtimeClassPropertyNameGetMethod", new c2(kotlin.collections.p0.d(mVarB, mVarB2, new kotlin.m("underlyingError", y4.c(error)))), kotlin.collections.e0.z0(kotlin.collections.w0.b(m1.Runtime), error.d), error));
    }

    public final String b() {
        String string;
        Class cls = this.b;
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null || (string = classLoader.toString()) == null) {
            string = "None";
        }
        return this.a + "<" + cls + "> <" + string + ">";
    }
}
