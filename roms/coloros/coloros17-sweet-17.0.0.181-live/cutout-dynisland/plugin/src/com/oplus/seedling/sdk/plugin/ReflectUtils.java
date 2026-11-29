package com.oplus.seedling.sdk.plugin;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.Oh;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ReflectUtils {
    public static final ReflectUtils INSTANCE = new ReflectUtils();
    private static final String KEY_ADD_ASSET_PATH = "addAssetPath";
    private static final String KEY_DEX_ELEMENTS = "dexElements";
    private static final String KEY_NATIVE_LIBRARY_PATH_ELEMENTS = "nativeLibraryPathElements";
    private static final String KEY_PATH_LIST = "pathList";
    private static final String KEY_RESOURCES = "mResources";
    private static final String TAG = "ReflectUtils";

    private ReflectUtils() {
    }

    @JvmStatic
    private static final Field findReflectField(Object obj, String str) {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.C("Start find reflect field for ", str, "."), false, null, false, 0, false, null, 252, null);
        if (obj == null || TextUtils.isEmpty(str)) {
            ILog.DefaultImpls.w$default(oh, TAG, a.C("find reflect field abandon for fieldName : ", str, ". "), false, null, false, 0, false, null, 252, null);
            return null;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, a.C("Exception happen for find field ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
            }
        }
        return null;
    }

    @JvmStatic
    public static final Context getPluginContext() {
        return PluginManager.Companion.getSInstance().getPluginContext();
    }

    @JvmStatic
    public static final void hookElements$pantanal_client_release() {
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        Context sAppContext$pantanal_client_release = seedlingSdk.getSAppContext$pantanal_client_release();
        String pathPlugin = SeedlingConstants.PluginFilePath.getPathPlugin(sAppContext$pantanal_client_release);
        File file = new File(pathPlugin);
        if (!file.exists()) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "apkFile is not exists!", false, null, false, 0, false, null, 252, null);
            return;
        }
        try {
            ClassLoader classLoader = sAppContext$pantanal_client_release.getClassLoader();
            Field fieldFindReflectField = findReflectField(classLoader, KEY_PATH_LIST);
            if (fieldFindReflectField == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook elements abandon via pathList is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            Object obj = fieldFindReflectField.get(classLoader);
            if (obj == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook elements abandon via hostListObject is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            if (AbstractC0264ih.a(true)) {
                file.setReadOnly();
            }
            Object obj2 = fieldFindReflectField.get(new DexClassLoader(pathPlugin, sAppContext$pantanal_client_release.getFilesDir().getAbsolutePath(), SeedlingConstants.PluginFilePath.getPathFolderSo(seedlingSdk.getSAppContext$pantanal_client_release()), classLoader));
            if (obj2 == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook elements abandon via pluginListObject is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            hookElementsInternal(obj, obj2, KEY_DEX_ELEMENTS);
            hookElementsInternal(obj, obj2, KEY_NATIVE_LIBRARY_PATH_ELEMENTS);
            ILog.DefaultImpls.i$default(Oh.b, TAG, "hook elements success.", false, null, false, 0, false, null, 252, null);
        } catch (Exception e) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, a.C("Exception happen while hook elements : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
        }
    }

    @JvmStatic
    private static final void hookElementsInternal(Object obj, Object obj2, String str) {
        try {
            Field fieldFindReflectField = findReflectField(obj, str);
            if (fieldFindReflectField == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook abandon via filed is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            Object obj3 = fieldFindReflectField.get(obj);
            Object[] objArr = obj3 instanceof Object[] ? (Object[]) obj3 : null;
            if (objArr == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook abandon via host elements array is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            Object obj4 = fieldFindReflectField.get(obj2);
            Object[] objArr2 = obj4 instanceof Object[] ? (Object[]) obj4 : null;
            if (objArr2 == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook abandon via plugin elements array is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            Class<?> componentType = objArr.getClass().getComponentType();
            if (componentType == null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, "hook abandon via elements type is null.", false, null, false, 0, false, null, 252, null);
                return;
            }
            Object objNewInstance = Array.newInstance(componentType, objArr.length + objArr2.length);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) objNewInstance;
            System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
            System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
            fieldFindReflectField.set(obj, objArr3);
            ILog.DefaultImpls.i$default(Oh.b, TAG, "hook elements " + str + " success.", false, null, false, 0, false, null, 252, null);
        } catch (Exception e) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, a.C("Exception happen while hook elements : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
        }
    }

    @JvmStatic
    public static final Context hookResources(Context context) {
        Throwable th;
        ContextThemeWrapper contextThemeWrapper;
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapper2 = null;
        try {
            AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
            AssetManager.class.getDeclaredMethod(KEY_ADD_ASSET_PATH, String.class).invoke(assetManager, SeedlingConstants.PluginFilePath.getPathPlugin(SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release()));
            Resources resources = new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
            contextThemeWrapper = new ContextThemeWrapper(context, 0);
            try {
                Field declaredField = ContextThemeWrapper.class.getDeclaredField(KEY_RESOURCES);
                declaredField.setAccessible(true);
                declaredField.set(contextThemeWrapper, resources);
            } catch (Throwable th2) {
                th = th2;
                contextThemeWrapper2 = contextThemeWrapper;
                ILog.DefaultImpls.e$default(Oh.b, TAG, "Exception while hook resource :" + th.getCause() + ".", false, null, false, 0, false, null, 252, null);
                contextThemeWrapper = contextThemeWrapper2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "Finish hook resources.", false, null, false, 0, false, null, 252, null);
        return contextThemeWrapper;
    }
}
