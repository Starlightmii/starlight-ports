package r;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import com.oplus.ota.R;
import java.util.WeakHashMap;
import t.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f12690a = null;

    public static int a(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strD = q.d.d(str);
        if (strD != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iMyUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (iMyUid2 == iMyUid && androidx.core.util.b.a(packageName2, packageName)) {
                AppOpsManager appOpsManagerC = q.e.c(context);
                iC = q.e.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                if (iC == 0) {
                    iC = q.e.a(appOpsManagerC, strD, iMyUid, q.e.b(context));
                }
            } else {
                iC = q.d.c((AppOpsManager) q.d.a(context, AppOpsManager.class), strD, packageName);
            }
            if (iC != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static int b(Context context) {
        return d.a(context, R.color.color_black);
    }

    public static ColorStateList c(int i9, Context context) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        t.j jVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        t.k kVar = new t.k(resources, theme);
        synchronized (m.c) {
            try {
                SparseArray sparseArray = (SparseArray) m.f13108b.get(kVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (jVar = (t.j) sparseArray.get(i9)) == null) {
                    colorStateList = null;
                } else {
                    if (jVar.f13104b.equals(resources.getConfiguration())) {
                        if (theme != null || jVar.c != 0) {
                            if (theme == null || jVar.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = jVar.f13103a;
                    }
                    sparseArray.remove(i9);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = m.f13107a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i9, typedValue, true);
        int i10 = typedValue.type;
        if (i10 < 28 || i10 > 31) {
            try {
                colorStateListA = t.b.a(resources, resources.getXml(i9), theme);
            } catch (Exception e3) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e3);
            }
        }
        if (colorStateListA == null) {
            return t.i.b(resources, i9, theme);
        }
        synchronized (m.c) {
            try {
                WeakHashMap weakHashMap = m.f13108b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(kVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(kVar, sparseArray2);
                }
                sparseArray2.append(i9, new t.j(colorStateListA, kVar.f13105a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }
}
