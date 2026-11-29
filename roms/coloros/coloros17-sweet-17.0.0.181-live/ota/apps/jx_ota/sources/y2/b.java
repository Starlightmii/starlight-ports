package y2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.view.e;
import com.support.appcompat.R$array;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$id;
import com.support.appcompat.R$style;
import java.io.File;
import java.lang.reflect.Method;
import oplus.content.res.OplusExtraConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13646b;
    public static final int c;
    public static final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f13647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f13648f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseIntArray f13649a;

    static {
        int i9;
        String strValueOf = "com.oplus.inner.content.res.ConfigurationWrapper";
        char[] cArr = c3.a.f2730b;
        int i10 = 0;
        try {
            Class.forName("com.oplus.inner.content.res.ConfigurationWrapper");
        } catch (Exception unused) {
            c3.a.a().getClass();
            char[] cArr2 = new char[48];
            for (int i11 = 0; i11 < 48; i11++) {
                cArr2[i11] = cArr[c3.a.f2732f[i11]];
            }
            strValueOf = String.valueOf(cArr2);
        }
        f13646b = strValueOf;
        String str = Build.MANUFACTURER;
        d = str.equals(String.valueOf(new char[]{'O', 'P', 'P', 'O'})) || str.equals(String.valueOf(new char[]{'O', 'p', 'p', 'o'}));
        f13648f = str.equals(String.valueOf(new char[]{'R', 'E', 'A', 'L', 'M', 'E'})) || str.equals(String.valueOf(new char[]{'R', 'e', 'a', 'l', 'm', 'e'})) || str.equals(String.valueOf(new char[]{'r', 'e', 'a', 'l', 'm', 'e'}));
        f13647e = (str.equals(String.valueOf(new char[]{'O', 'n', 'e', 'P', 'l', 'u', 's'})) || str.equals(String.valueOf(new char[]{'O', 'N', 'E', 'P', 'L', 'U', 'S'})) || str.equals(String.valueOf(new char[]{'G', 'A', 'L', 'I', 'L', 'E', 'I'})) || str.equals(String.valueOf(new char[]{'g', 'a', 'l', 'i', 'l', 'e', 'i'})) || str.equals(String.valueOf(new char[]{'F', 'A', 'R', 'A', 'D', 'A', 'Y'})) || str.equals(String.valueOf(new char[]{'f', 'a', 'r', 'a', 'd', 'a', 'y'}))) && s4.a.t() > 0;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            String str2 = (String) method.invoke(null, "ro.oplus.theme.version");
            i9 = !TextUtils.isEmpty(str2) ? Integer.parseInt(str2.trim()) : 0;
            if (i9 == 0) {
                try {
                    c3.a.a().getClass();
                    char[] cArr3 = new char[21];
                    while (i10 < 21) {
                        cArr3[i10] = cArr[c3.a.f2733g[i10]];
                        i10++;
                    }
                    String str3 = (String) method.invoke(null, String.valueOf(cArr3));
                    if (!TextUtils.isEmpty(str3)) {
                        i9 = Integer.parseInt(str3.trim());
                    }
                } catch (Exception e3) {
                    e = e3;
                    i10 = i9;
                    e2.a.c("COUIThemeOverlay", "getCompatVersion e: " + e);
                    i9 = i10;
                }
            }
        } catch (Exception e10) {
            e = e10;
        }
        c = i9;
    }

    public static OplusExtraConfiguration b(Configuration configuration) {
        if (configuration == null || !OplusBaseConfiguration.class.isInstance(configuration)) {
            configuration = null;
        }
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) configuration;
        if (oplusBaseConfiguration == null) {
            return null;
        }
        return oplusBaseConfiguration.mOplusExtraConfiguration;
    }

    public static int c(Context context, String str) {
        if (context.getResources() == null || TextUtils.isEmpty(str) || TextUtils.isEmpty("array") || TextUtils.isEmpty(context.getPackageName())) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "array", context.getPackageName());
    }

    public final void a(Context context) {
        synchronized (this.f13649a) {
            try {
                synchronized (this.f13649a) {
                    this.f13649a.clear();
                }
                d(context);
                for (int i9 = 0; i9 < this.f13649a.size(); i9++) {
                    context.setTheme(this.f13649a.valueAt(i9));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0262  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    public final void d(Context context) {
        OplusExtraConfiguration oplusExtraConfigurationB;
        long jLongValue;
        boolean zExists;
        boolean z10;
        boolean z11;
        long jLongValue2;
        int resourceId;
        int iC;
        Configuration configuration = context.getResources().getConfiguration();
        String str = f13646b;
        if (configuration != null) {
            try {
                Class.forName("android.content.res.OplusBaseConfiguration");
                try {
                    oplusExtraConfigurationB = b(context.getResources().getConfiguration());
                    if (oplusExtraConfigurationB != null) {
                        try {
                            jLongValue = oplusExtraConfigurationB.mThemeChangedFlags;
                        } catch (Exception e3) {
                            e = e3;
                            Log.d("COUIThemeOverlay", "get extra config failed : " + e.getMessage());
                            jLongValue = 0;
                        }
                    } else {
                        jLongValue = 0;
                    }
                } catch (Exception e10) {
                    e = e10;
                    oplusExtraConfigurationB = null;
                }
                if (oplusExtraConfigurationB == null) {
                    try {
                        Class<?> cls = Class.forName(str);
                        if (cls.newInstance() != null) {
                            jLongValue = ((Long) cls.getMethod("getThemeChangedFlags", Configuration.class).invoke(null, configuration)).longValue();
                        }
                    } catch (Exception e11) {
                        e2.a.c("COUIThemeOverlay", "isRejectTheme e: " + e11);
                    }
                }
                if ((1 & jLongValue) == 0) {
                    zExists = false;
                } else if ((jLongValue & 256) != 0) {
                    String packageName = context.getPackageName();
                    File file = new File("my_company/media/theme/");
                    if (!file.exists() || TextUtils.isEmpty(packageName)) {
                        zExists = false;
                    } else if (new File(file, packageName).exists()) {
                        zExists = true;
                    } else {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                            zExists = false;
                        } else {
                            String string = Settings.System.getString(context.getContentResolver(), "custom_theme_path_setting");
                            if (TextUtils.isEmpty(string)) {
                                zExists = false;
                            } else {
                                zExists = new File(string, packageName).exists();
                            }
                        }
                    }
                } else {
                    String packageName2 = context.getPackageName();
                    if (TextUtils.isEmpty(packageName2)) {
                        zExists = false;
                    } else {
                        OplusExtraConfiguration oplusExtraConfigurationB2 = b(context.getResources().getConfiguration());
                        int i9 = oplusExtraConfigurationB2 != null ? oplusExtraConfigurationB2.mUserId : 0;
                        zExists = new File(i9 > 0 ? e.f(i9, "data/theme/") : "data/theme/", packageName2).exists();
                    }
                }
                if (!zExists || (configuration.uiMode & 48) == 32) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Exception unused) {
            }
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.couiThemeIdentifier});
        int integer = typedArrayObtainStyledAttributes.getInteger(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        Configuration configuration2 = context.getResources().getConfiguration();
        try {
            Class.forName("android.content.res.OplusBaseConfiguration");
            z11 = true;
        } catch (Exception unused2) {
            z11 = false;
        }
        if (z11) {
            OplusExtraConfiguration oplusExtraConfigurationB3 = b(configuration2);
            if (oplusExtraConfigurationB3 != null) {
                jLongValue2 = oplusExtraConfigurationB3.mMaterialColor;
            } else {
                try {
                    Class<?> cls2 = Class.forName(str);
                    if (cls2.getDeclaredConstructor(null).newInstance(null) != null) {
                        jLongValue2 = ((Long) cls2.getMethod("getMaterialColor", Configuration.class).invoke(null, configuration2)).longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                } catch (Exception e12) {
                    e2.a.c("COUIThemeOverlay", "getCOUITheme e: " + e12);
                }
            }
        } else {
            jLongValue2 = 0;
        }
        int i10 = (int) (65535 & jLongValue2);
        int i11 = (int) (16711680 & jLongValue2);
        int i12 = c;
        boolean z12 = i12 < 12000;
        if (jLongValue2 != 0) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            if (i11 == 131072) {
                int i13 = R$id.coui_global_theme;
                int i14 = R$style.COUIOverlay_Theme_Single_First;
                synchronized (this.f13649a) {
                    this.f13649a.put(i13, i14);
                }
                return;
            }
            if (i11 != 65536) {
                if (i11 == 262144) {
                    resourceId = R$array.coui_theme_arrays_default_patch;
                } else if (i11 != 0 && i11 != 1048576) {
                    i10 = -1;
                    iC = 0;
                } else if (i10 <= 0 || context.getResources() == null) {
                    resourceId = 0;
                } else {
                    Resources resources = context.getResources();
                    if (i12 > 12000) {
                        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R$array.coui_theme_arrays_ids);
                        resourceId = typedArrayObtainTypedArray.length() >= i10 ? typedArrayObtainTypedArray.getResourceId(i10 - 1, 0) : 0;
                        typedArrayObtainTypedArray.recycle();
                    } else {
                        boolean z13 = f13648f;
                        if (i12 == 12000) {
                            int iC2 = c(context, z13 ? "coui_theme_arrays_ids_patch_r" : "coui_theme_arrays_ids_patch_o");
                            if (d && i11 == 1048576) {
                                iC2 = R$array.coui_theme_arrays_ids;
                            }
                            if (iC2 != 0) {
                                TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(iC2);
                                resourceId = typedArrayObtainTypedArray2.length() >= i10 ? typedArrayObtainTypedArray2.getResourceId(i10 - 1, 0) : 0;
                                typedArrayObtainTypedArray2.recycle();
                            } else {
                                resourceId = 0;
                            }
                        } else {
                            int iC3 = c(context, z13 ? "coui_theme_arrays_ids_repatch_r" : "coui_theme_arrays_ids_repatch_o");
                            if (iC3 != 0) {
                                TypedArray typedArrayObtainTypedArray3 = resources.obtainTypedArray(iC3);
                                resourceId = typedArrayObtainTypedArray3.length() >= i10 ? typedArrayObtainTypedArray3.getResourceId(i10 - 1, 0) : 0;
                                typedArrayObtainTypedArray3.recycle();
                            } else {
                                resourceId = 0;
                            }
                        }
                    }
                }
                iC = resourceId;
                i10 = integer - 1;
            } else if (f13647e) {
                iC = c(context, z12 ? "coui_theme_arrays_single_repatch_p" : "coui_theme_arrays_single_patch_p");
            } else {
                iC = R$array.coui_theme_arrays_single;
            }
            if (iC == 0 || i10 == -1) {
                return;
            }
            TypedArray typedArrayObtainTypedArray4 = context.getResources().obtainTypedArray(iC);
            if (typedArrayObtainTypedArray4.length() > i10) {
                int resourceId2 = typedArrayObtainTypedArray4.getResourceId(i10, 0);
                int i15 = R$id.coui_global_theme;
                synchronized (this.f13649a) {
                    this.f13649a.put(i15, resourceId2);
                }
            }
            typedArrayObtainTypedArray4.recycle();
        }
    }
}
