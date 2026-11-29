package com.accountservice;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences$PrefKeyEncryptionScheme;
import androidx.security.crypto.EncryptedSharedPreferences$PrefValueEncryptionScheme;
import androidx.security.crypto.MasterKey$KeyScheme;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f3000a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f3001b = LazyKt.lazy(a.INSTANCE);

    public static final class a extends Lambda implements sf.a {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final HashMap<String, i0> mo43invoke() {
            return new HashMap<>();
        }
    }

    public static final i0 b(String fileName, Context context) {
        kotlin.jvm.internal.j.g(fileName, "fileName");
        kotlin.jvm.internal.j.g(context, "context");
        j0 j0Var = f3000a;
        i0 i0Var = j0Var.a().get(fileName);
        if (i0Var != null) {
            return i0Var;
        }
        SharedPreferences newSp = context.getSharedPreferences(fileName, 0);
        kotlin.jvm.internal.j.f(newSp, "newSp");
        i0 i0Var2 = new i0(newSp, false, fileName);
        j0Var.a().put(fileName, i0Var2);
        return i0Var2;
    }

    public static final i0 c(String fileName, Context context) {
        kotlin.jvm.internal.j.g(fileName, "fileName");
        kotlin.jvm.internal.j.g(context, "context");
        i0 i0VarA = a(fileName, context);
        return i0VarA == null ? b(fileName, context) : i0VarA;
    }

    public final HashMap<String, i0> a() {
        return (HashMap) f3001b.getValue();
    }

    public static final i0 a(String fileName, Context context) {
        kotlin.jvm.internal.j.g(fileName, "fileName");
        kotlin.jvm.internal.j.g(context, "context");
        j0 j0Var = f3000a;
        i0 i0Var = j0Var.a().get(fileName);
        if (i0Var != null) {
            return i0Var;
        }
        try {
            com.google.common.reflect.w wVar = new com.google.common.reflect.w(context);
            wVar.g(MasterKey$KeyScheme.AES256_GCM);
            androidx.security.crypto.c cVarA = androidx.security.crypto.c.a(context, fileName, wVar.b(), EncryptedSharedPreferences$PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences$PrefValueEncryptionScheme.AES256_GCM);
            AcLogUtil.i("AcSpUtils", "create EncryptedSharedPreferences for ".concat(fileName));
            i0 i0Var2 = new i0(cVarA, true, fileName);
            j0Var.a().put(fileName, i0Var2);
            return i0Var2;
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "getEncryptedSp error! " + th);
            return null;
        }
    }

    public static final i0 b(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        return b(AcConstants.SP_LOGGED, context);
    }

    public static final i0 a(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        return b(AcConstants.SP_COMMON, context);
    }
}
