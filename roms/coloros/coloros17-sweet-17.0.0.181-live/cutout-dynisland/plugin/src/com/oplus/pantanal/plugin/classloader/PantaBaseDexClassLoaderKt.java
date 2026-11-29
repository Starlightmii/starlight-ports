package com.oplus.pantanal.plugin.classloader;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PantaBaseDexClassLoaderKt {
    public static final ClassLoader calLCAParentClassLoader(ClassLoader mHostClassLoader, int i) {
        Intrinsics.checkNotNullParameter(mHostClassLoader, "mHostClassLoader");
        ILog.DefaultImpls.i$default(Oh.b, PantaBaseDexClassLoader.TAG, "calLCAParentClassLoader,mHostClassLoader = " + mHostClassLoader + ",deltaOfLCAParentClassLoader = " + i, false, null, false, 0, false, null, 252, null);
        ClassLoader parent = mHostClassLoader;
        while (parent != null && i > 0) {
            ILog.DefaultImpls.i$default(Oh.b, PantaBaseDexClassLoader.TAG, "calLCAParentClassLoader,curStep = curStep = " + i + ",lcaClassLoader = " + parent, false, null, false, 0, false, null, 252, null);
            parent = parent.getParent();
            i += -1;
        }
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, PantaBaseDexClassLoader.TAG, "calLCAParentClassLoader,lcaClassLoader = " + parent + ",remainStep = " + i, false, null, false, 0, false, null, 252, null);
        if (parent == null) {
            parent = mHostClassLoader.getParent();
            ILog.DefaultImpls.i$default(oh, PantaBaseDexClassLoader.TAG, "calLCAParentClassLoader,lcaClassLoader is null,wrong step value,use default,lcaClassLoader = " + parent, false, null, false, 0, false, null, 252, null);
        }
        Intrinsics.checkNotNull(parent);
        return parent;
    }

    public static /* synthetic */ ClassLoader calLCAParentClassLoader$default(ClassLoader classLoader, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return calLCAParentClassLoader(classLoader, i);
    }
}
