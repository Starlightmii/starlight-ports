package com.oplus.pantanal.plugin.classloader;

import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.Oh;
import dalvik.system.DexClassLoader;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class PantaBaseDexClassLoader extends DexClassLoader {
    public static final Companion Companion = new Companion(null);
    public static final String FUNCTION = "kotlin.jvm.functions.";
    public static final String TAG = "BaseDexClassLoader";
    private final String dexPath;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String ensureFileReadOnly(String str) {
            Object objA;
            if (str != null) {
                try {
                    File file = new File(str);
                    if (file.exists() && AbstractC0264ih.a(false) && !file.setReadOnly()) {
                        ILog.DefaultImpls.v$default(Oh.b, PantaBaseDexClassLoader.TAG, "setReadOnly failed.dexPath=".concat(str), false, null, false, 0, false, null, 252, null);
                    }
                    objA = Unit.a;
                } catch (Throwable th) {
                    objA = b.a(th);
                }
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    ILog.DefaultImpls.w$default(Oh.b, PantaBaseDexClassLoader.TAG, a.B("setReadOnly fail ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                }
            }
            return str;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PantaBaseDexClassLoader(String dexPath, String filePath, String str, ClassLoader mHostClassLoader) {
        super(Companion.ensureFileReadOnly(dexPath), filePath, str, mHostClassLoader);
        Intrinsics.checkNotNullParameter(dexPath, "dexPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(mHostClassLoader, "mHostClassLoader");
        this.dexPath = dexPath;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        Class<?> result = super.findClass(str);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    @Override // dalvik.system.BaseDexClassLoader
    public String toString() {
        return super.toString() + "@" + hashCode();
    }
}
