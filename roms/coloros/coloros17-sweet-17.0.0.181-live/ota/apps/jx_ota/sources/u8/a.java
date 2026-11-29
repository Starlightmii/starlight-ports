package u8;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13286b;

    public a(boolean z10) {
        this.f13286b = false;
        a(z10);
    }

    public static a b() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        a aVar = new a();
                        aVar.f13285a = false;
                        aVar.f13286b = false;
                        c = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public void a(boolean z10) {
        if (!z10 || !s4.a.g(34, 10)) {
            this.f13285a = false;
            return;
        }
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if (dynamicFrameRateType == 1 || dynamicFrameRateType == 2) {
            this.f13285a = true;
        }
    }

    public void c(Context context) {
        if (this.f13285a || context == null) {
            return;
        }
        context.getApplicationContext();
        Log.i("DRS-LOG", "init logger");
        this.f13285a = true;
    }

    public void d(int i9, String str, String str2) {
        if (this.f13286b) {
            if (str2 == null) {
                str2 = "";
            }
            if (i9 == 1) {
                Log.v(str, str2);
                return;
            }
            if (i9 == 3) {
                Log.i(str, str2);
                return;
            }
            if (i9 == 4) {
                Log.w(str, str2);
            } else if (i9 != 5) {
                Log.d(str, str2);
            } else {
                Log.e(str, str2);
            }
        }
    }

    public void e(boolean z10) {
        if (!this.f13285a) {
            e2.a.a("COUlFrameRateHelper", "SetFrameRate not success, mSupportRateVSdk is false");
            return;
        }
        if (this.f13286b != z10) {
            DynamicFrameRateManager.setFrameRate(this, 10102, z10 ? -1 : -2, (Bundle) null);
            e2.a.a("COUlFrameRateHelper", "setFrameRate isStart:" + z10);
            this.f13286b = z10;
        }
    }

    public a(boolean z10, boolean z11) {
        this.f13285a = z10;
        this.f13286b = z11;
    }
}
