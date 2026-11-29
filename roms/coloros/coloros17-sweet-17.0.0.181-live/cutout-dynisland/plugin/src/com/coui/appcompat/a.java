package com.coui.appcompat;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.C0642w4;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0571th;
import com.oplus.systemui.plugins.r8.J6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.wrapper.os.UserHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean a = Log.isLoggable("COUIMaterialEffect", 3);
    public static final Uri b = Settings.System.getUriFor("system_material_stroke_enable");
    public static final Uri c = Settings.System.getUriFor("system_material_blur_enable");
    public static final Uri d = Settings.Global.getUriFor("low_power");
    public static final Uri e = Settings.System.getUriFor("super_powersave_mode_state");
    public static final C0642w4 f;
    public static final C0642w4 g;
    public static final ArrayList h;
    public static Context i;
    public static int j;
    public static int k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;

    static {
        Handler handler = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(handler, "handler");
        new C0642w4(handler, 0);
        Handler handler2 = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(handler2, "handler");
        new C0642w4(handler2, 0);
        Handler handler3 = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(handler3, "handler");
        f = new C0642w4(handler3, 1);
        Handler handler4 = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(handler4, "handler");
        g = new C0642w4(handler4, 1);
        h = new ArrayList();
        j = -1;
    }

    public static void a(InterfaceC0571th listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = h;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (((WeakReference) obj).get() == listener) {
                    return;
                }
            }
        }
        arrayList.add(new WeakReference(listener));
        int i3 = k;
        if (i3 == 0) {
            listener.b(1);
            listener.b(2);
            listener.b(4);
            listener.b(8);
            return;
        }
        if ((i3 & 1) == 1) {
            listener.b(1);
            listener.b(8);
        }
        if ((k & 2) == 2) {
            listener.b(2);
            listener.b(4);
        }
    }

    public static int b() {
        int i2 = -1;
        if (j == -1) {
            try {
                Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
                String str = (String) objInvoke;
                if (!TextUtils.isEmpty(str)) {
                    int length = str.length() - 1;
                    int i3 = 0;
                    boolean z = false;
                    while (i3 <= length) {
                        boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i3 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i3++;
                        } else {
                            z = true;
                        }
                    }
                    i2 = Integer.parseInt(str.subSequence(i3, length + 1).toString());
                }
            } catch (Exception e2) {
                Log.e("MaterialStateManager", "getAnimLevelVersion e: " + e2);
                i2 = Integer.MIN_VALUE;
            }
            j = i2;
        }
        return j;
    }

    public static boolean c() {
        int iB = b();
        boolean z = false;
        if (1 <= iB && iB < 3) {
            z = true;
        }
        return !z;
    }

    public static boolean d() {
        return AbstractC0324kl.l(40, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(final InterfaceC0571th listener) {
        int iR;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = h;
        Function1<WeakReference<InterfaceC0571th>, Boolean> predicate = new Function1<WeakReference<InterfaceC0571th>, Boolean>() { // from class: com.coui.appcompat.COUIMaterialStateManager$removeOnMaterialStateChangedListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(WeakReference<InterfaceC0571th> weakReference) {
                WeakReference<InterfaceC0571th> it = weakReference;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.get() == null || it.get() == listener);
            }
        };
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (arrayList == null) {
            Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            J6.Z(TypeIntrinsics.asMutableIterable(arrayList), predicate, true);
            return;
        }
        int iR2 = H6.R(arrayList);
        int i2 = 0;
        if (iR2 >= 0) {
            int i3 = 0;
            while (true) {
                Object obj = arrayList.get(i2);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    if (i3 != i2) {
                        arrayList.set(i3, obj);
                    }
                    i3++;
                }
                if (i2 == iR2) {
                    break;
                } else {
                    i2++;
                }
            }
            i2 = i3;
        }
        if (i2 >= arrayList.size() || i2 > (iR = H6.R(arrayList))) {
            return;
        }
        while (true) {
            arrayList.remove(iR);
            if (iR == i2) {
                return;
            } else {
                iR--;
            }
        }
    }

    public static void f() {
        boolean z;
        Context context = i;
        if (context != null) {
            String strU = AbstractC0324kl.u(context.getContentResolver(), "com.oplus.appcompat.texture_effect.Enable", "boolean");
            if (TextUtils.isEmpty(strU)) {
                Log.e("AppFeatureProviderUtils", "getBoolean: getStringForFeature return null");
                z = false;
            } else {
                z = Boolean.parseBoolean(strU);
            }
            l = z;
        }
    }

    public static void g(int i2) {
        Context context = i;
        if (context != null) {
            if ((i2 & 512) == 512) {
                p = false;
                if (AbstractC0324kl.l(27, 11)) {
                    int iMyUserId = UserHandle.myUserId();
                    int i3 = UserHandle.USER_SYSTEM;
                    if (iMyUserId == i3) {
                        try {
                            p = com.oplus.wrapper.provider.Settings.System.getIntForUser(context.getContentResolver(), "super_powersave_mode_state", 0, i3) == 1;
                        } catch (SecurityException e2) {
                            Log.e("MaterialStateManager", "updatePowerState: permission denied for current user, fallback to default state.", e2);
                        }
                    }
                }
            }
            if ((i2 & 256) == 256) {
                o = Settings.Global.getInt(context.getContentResolver(), "low_power", 0) == 1;
            }
        }
    }

    public static void h(Context context, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c()) {
            Log.w("MaterialStateManager", "Animate level " + b() + " lower than MID END. Material effect disabled.");
            return;
        }
        if (!d()) {
            Log.w("MaterialStateManager", "Version check failed.");
            return;
        }
        if (i == null) {
            i = context;
            f();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = (!context.getResources().getBoolean(R.bool.coui_blur_enable)) | context.getResources().getBoolean(R.bool.is_immersive_theme);
        q = !z2;
        if (z2) {
            Log.w("MaterialStateManager", "Theme check failed.");
            z = true;
        } else {
            z = false;
        }
        if (o || p) {
            Log.w("MaterialStateManager", "Low power mode, check failed.");
            z = true;
        }
        int i3 = i2 & 1;
        ArrayList arrayList = h;
        if (i3 == 1) {
            boolean z3 = !z && Settings.System.getInt(context.getContentResolver(), "system_material_stroke_enable", 0) == 1;
            if (z3 != n) {
                n = z3;
                boolean z4 = l && AbstractC0324kl.l(40, 12);
                for (WeakReference weakReference : L6.r0(arrayList)) {
                    InterfaceC0571th interfaceC0571th = (InterfaceC0571th) weakReference.get();
                    if (interfaceC0571th == null) {
                        arrayList.remove(weakReference);
                    } else {
                        interfaceC0571th.b(1);
                        if (z4) {
                            interfaceC0571th.b(8);
                        }
                    }
                }
            }
        }
        if ((i2 & 2) == 2) {
            boolean z5 = !z && Settings.System.getInt(context.getContentResolver(), "system_material_blur_enable", 0) == 1;
            if (z5 != m) {
                m = z5;
                boolean z6 = l;
                for (WeakReference weakReference2 : L6.r0(arrayList)) {
                    InterfaceC0571th interfaceC0571th2 = (InterfaceC0571th) weakReference2.get();
                    if (interfaceC0571th2 == null) {
                        arrayList.remove(weakReference2);
                    } else {
                        interfaceC0571th2.b(2);
                        if (z6) {
                            interfaceC0571th2.b(4);
                        }
                    }
                }
            }
        }
        if (a) {
            StringBuilder sb = new StringBuilder("stroke enable=");
            sb.append(n);
            sb.append("\nblur enable=");
            sb.append(m);
            sb.append("\nspot light enable=");
            sb.append(m && l);
            sb.append("\ncaustic shadow enable=");
            sb.append(n && l);
            sb.append("\nlowPower=");
            sb.append(o);
            sb.append("\nsuperSavePower=");
            sb.append(p);
            sb.append("\ncontext=");
            sb.append(i);
            sb.append("\nfeature=");
            sb.append(l);
            sb.append("\nversionCheck=");
            sb.append(d());
            sb.append("\ncurrentAnimLevel=");
            sb.append(j);
            sb.append("\nglobalThemeCheck=");
            sb.append(q);
            sb.append("\nregisteredFlags=");
            sb.append(k);
            sb.append("\nlisteners:[\n");
            for (WeakReference weakReference3 : L6.r0(arrayList)) {
                InterfaceC0571th interfaceC0571th3 = (InterfaceC0571th) weakReference3.get();
                if (interfaceC0571th3 == null) {
                    arrayList.remove(weakReference3);
                } else {
                    sb.append((CharSequence) interfaceC0571th3.a());
                    sb.append("\n");
                }
            }
            sb.append("]");
            Log.i("MaterialStateManager", sb.toString());
        }
    }
}
