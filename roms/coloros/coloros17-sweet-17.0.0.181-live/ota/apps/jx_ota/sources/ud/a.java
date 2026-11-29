package ud;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f13332a;

    static {
        boolean z10;
        try {
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            z10 = ((Integer) cls.getMethod("getOplusOSVERSION", null).invoke(null, null)).intValue() >= ((Integer) cls.getField("OplusOS_11_3").get(null)).intValue();
        } catch (Exception e3) {
            Log.w("OplusVersionUtils", "isOsVersion_11_3: " + e3.toString());
        }
        f13332a = z10;
    }
}
