package v8;

import android.os.Build;
import android.text.TextUtils;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f13374a = Build.BRAND;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13375b = l.b("ro.product.brand.sub");
    public static volatile int c = -999;
    public static int d = 0;

    public static int a() {
        boolean zHasSystemFeature;
        String str = f13375b;
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(s8.a.c)) {
            return 2;
        }
        String str2 = f13374a;
        if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(s8.a.c)) {
            return 2;
        }
        boolean z10 = false;
        if (TextUtils.isEmpty(str2) || !str2.equalsIgnoreCase(s8.a.f13036b)) {
            try {
                zHasSystemFeature = q8.a.f12647a.getPackageManager().hasSystemFeature(s8.a.f13047o);
            } catch (Exception e3) {
                StringBuilder sb2 = new StringBuilder("isBrandOneplus error = [");
                StringWriter stringWriter = new StringWriter();
                e3.printStackTrace(new PrintWriter(stringWriter));
                sb2.append(stringWriter.toString());
                sb2.append("]");
                d.i("BrandUtils", sb2.toString());
                zHasSystemFeature = false;
            }
        } else {
            zHasSystemFeature = true;
        }
        if (zHasSystemFeature) {
            return 3;
        }
        if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(s8.a.f13035a)) {
            z10 = true;
        }
        return z10 ? 1 : -1;
    }
}
