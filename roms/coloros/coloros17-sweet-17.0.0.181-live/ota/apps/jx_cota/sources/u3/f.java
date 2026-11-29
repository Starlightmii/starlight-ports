package u3;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.coui.appcompat.effect.R$bool;
import com.oplus.wrapper.os.UserHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import x1.b0;
import x9.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Context f9596k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f9598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f9599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9600o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f9601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f9602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f9603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f9604s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f9588a = Log.isLoggable("COUIMaterialEffect", 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f9589b = Settings.System.getUriFor("system_material_stroke_enable");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uri f9590c = Settings.System.getUriFor("system_material_blur_enable");
    public static final Uri d = Settings.Global.getUriFor("low_power");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f9591e = Settings.System.getUriFor("super_powersave_mode_state");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f4.a f9592f = new f4.a(new Handler(Looper.getMainLooper()), 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f4.a f9593g = new f4.a(new Handler(Looper.getMainLooper()), 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f4.a f9594h = new f4.a(new Handler(Looper.getMainLooper()), 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f4.a f9595i = new f4.a(new Handler(Looper.getMainLooper()), 3);
    public static final ArrayList j = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f9597l = -1;

    public static void a(l lVar) {
        ArrayList arrayList = j;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                if (((WeakReference) obj).get() == lVar) {
                    return;
                }
            }
        }
        arrayList.add(new WeakReference(lVar));
        int i10 = f9598m;
        if (i10 == 0) {
            lVar.onMaterialStateChange(1, f9601p);
            lVar.onMaterialStateChange(2, f9600o);
            lVar.onMaterialStateChange(4, f9600o);
        } else {
            if ((i10 & 1) == 1) {
                lVar.onMaterialStateChange(1, f9601p);
            }
            if ((f9598m & 2) == 2) {
                lVar.onMaterialStateChange(2, f9600o);
                lVar.onMaterialStateChange(4, f9600o);
            }
        }
    }

    public static int b() {
        int i7 = -1;
        if (f9597l == -1) {
            try {
                Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
                ka.i.c(objInvoke, "null cannot be cast to non-null type kotlin.String");
                String str = (String) objInvoke;
                if (!TextUtils.isEmpty(str)) {
                    int length = str.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = ka.i.f(str.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    i7 = Integer.parseInt(str.subSequence(i10, length + 1).toString());
                }
            } catch (Exception e10) {
                Log.e("MaterialStateManager", "getAnimLevelVersion e: " + e10);
                i7 = Integer.MIN_VALUE;
            }
            f9597l = i7;
        }
        return f9597l;
    }

    public static boolean c() {
        int iB = b();
        boolean z10 = false;
        if (1 <= iB && iB < 3) {
            z10 = true;
        }
        return !z10;
    }

    public static boolean d() {
        return k.a(40, 2);
    }

    public static void e(Context context) {
        if (c()) {
            Log.e("MaterialStateManager", "Animate level " + b() + " lower than MID END. Material effect disabled.");
            return;
        }
        f9596k = context.getApplicationContext();
        g();
        if ((f9598m & CpioConstants.C_IRUSR) != 256) {
            context.getContentResolver().registerContentObserver(d, false, f9594h);
            h(CpioConstants.C_IRUSR);
            f9598m |= CpioConstants.C_IRUSR;
        }
        if ((f9598m & 512) != 512) {
            context.getContentResolver().registerContentObserver(f9591e, false, f9595i);
            h(512);
            f9598m |= 512;
        }
        if ((f9598m & 1) == 0) {
            context.getContentResolver().registerContentObserver(f9589b, false, f9593g);
            i(context, 1);
            f9598m |= 1;
        }
        if ((f9598m & 2) == 0) {
            context.getContentResolver().registerContentObserver(f9590c, false, f9592f);
            i(context, 2);
            f9598m |= 2;
        }
    }

    public static void f(l lVar) {
        int iW;
        ka.i.e(lVar, "listener");
        ArrayList arrayList = j;
        kotlinx.coroutines.sync.h hVar = new kotlinx.coroutines.sync.h(2, lVar);
        ka.i.e(arrayList, "<this>");
        int i7 = 0;
        pa.g it = new pa.h(0, m.w(arrayList), 1).iterator();
        while (it.f8310c) {
            int iA = it.a();
            Object obj = arrayList.get(iA);
            if (!((Boolean) hVar.invoke(obj)).booleanValue()) {
                if (i7 != iA) {
                    arrayList.set(i7, obj);
                }
                i7++;
            }
        }
        if (i7 >= arrayList.size() || i7 > (iW = m.w(arrayList))) {
            return;
        }
        while (true) {
            arrayList.remove(iW);
            if (iW == i7) {
                return;
            } else {
                iW--;
            }
        }
    }

    public static void g() {
        boolean z10;
        Context context = f9596k;
        if (context != null) {
            String strS = b0.s(context.getContentResolver(), "com.oplus.appcompat.texture_effect.Enable", "boolean");
            if (strS == null) {
                Log.e("AppFeatureProviderUtils", "getBoolean: getStringForFeature return null");
                z10 = false;
            } else {
                z10 = Boolean.parseBoolean(strS);
            }
            f9599n = z10;
        }
    }

    public static void h(int i7) {
        Context context = f9596k;
        if (context != null) {
            if ((i7 & 512) == 512) {
                f9603r = com.oplus.wrapper.provider.Settings.System.getIntForUser(context.getContentResolver(), "super_powersave_mode_state", 0, UserHandle.USER_SYSTEM) == 1;
            }
            if ((i7 & CpioConstants.C_IRUSR) == 256) {
                f9602q = Settings.Global.getInt(context.getContentResolver(), "low_power", 0) == 1;
            }
        }
    }

    public static void i(Context context, int i7) {
        boolean z10;
        if (c()) {
            Log.w("MaterialStateManager", "Animate level " + b() + " lower than MID END. Material effect disabled.");
            return;
        }
        if (!d()) {
            Log.w("MaterialStateManager", "Version check failed.");
            return;
        }
        if (f9596k == null) {
            f9596k = context.getApplicationContext();
            g();
        }
        if (!f9599n) {
            Log.w("MaterialStateManager", "Feature check failed.");
            return;
        }
        boolean z11 = context.getResources().getBoolean(R$bool.coui_blur_enable);
        f9604s = z11;
        if (z11) {
            z10 = false;
        } else {
            Log.w("MaterialStateManager", "Theme check failed.");
            z10 = true;
        }
        if (f9602q || f9603r) {
            Log.w("MaterialStateManager", "Low power mode, check failed.");
            z10 = true;
        }
        int i10 = i7 & 1;
        ArrayList arrayList = j;
        if (i10 == 1) {
            boolean z12 = !z10 && Settings.System.getInt(context.getContentResolver(), "system_material_stroke_enable", 0) == 1;
            if (z12 != f9601p) {
                f9601p = z12;
                Iterator it = arrayList.iterator();
                ka.i.d(it, "iterator(...)");
                while (it.hasNext()) {
                    l lVar = (l) ((WeakReference) it.next()).get();
                    if (lVar == null) {
                        it.remove();
                    } else {
                        lVar.onMaterialStateChange(1, z12);
                    }
                }
            }
        }
        if ((i7 & 2) == 2) {
            boolean z13 = !z10 && Settings.System.getInt(context.getContentResolver(), "system_material_blur_enable", 0) == 1;
            if (z13 != f9600o) {
                f9600o = z13;
                Iterator it2 = arrayList.iterator();
                ka.i.d(it2, "iterator(...)");
                while (it2.hasNext()) {
                    l lVar2 = (l) ((WeakReference) it2.next()).get();
                    if (lVar2 == null) {
                        it2.remove();
                    } else {
                        lVar2.onMaterialStateChange(2, z13);
                        lVar2.onMaterialStateChange(4, z13);
                    }
                }
            }
        }
        if (f9588a) {
            StringBuilder sb = new StringBuilder("stroke enable=");
            sb.append(f9601p);
            sb.append("\nblur enable=");
            sb.append(f9600o);
            sb.append("\nlowPower=");
            sb.append(f9602q);
            sb.append("\nsuperSavePower=");
            sb.append(f9603r);
            sb.append("\ncontext=");
            sb.append(f9596k);
            sb.append("\nfeature=");
            sb.append(f9599n);
            sb.append("\nversionCheck=");
            sb.append(d());
            sb.append("\ncurrentAnimLevel=");
            sb.append(f9597l);
            sb.append("\nglobalThemeCheck=");
            sb.append(f9604s);
            sb.append("\nregisteredFlags=");
            sb.append(f9598m);
            sb.append("\nlisteners:[\n");
            Iterator it3 = arrayList.iterator();
            ka.i.d(it3, "iterator(...)");
            while (it3.hasNext()) {
                l lVar3 = (l) ((WeakReference) it3.next()).get();
                if (lVar3 == null) {
                    it3.remove();
                } else {
                    sb.append(lVar3.onDump());
                    sb.append(StringUtils.LF);
                }
            }
            sb.append("]");
            Log.i("MaterialStateManager", sb.toString());
        }
    }
}
