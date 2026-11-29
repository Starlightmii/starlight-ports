package d5;

import android.os.Bundle;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5447b = false;

    public g(boolean z10) {
        a(z10);
    }

    public final void a(boolean z10) {
        if (!z10 || !pa.d.a(34, 10)) {
            this.f5446a = false;
            return;
        }
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if (dynamicFrameRateType == 1 || dynamicFrameRateType == 2) {
            this.f5446a = true;
        }
    }

    public final void b(boolean z10) {
        if (!this.f5446a) {
            w4.a.a("COUlFrameRateHelper", "SetFrameRate not success, mSupportRateVSdk is false");
            return;
        }
        if (this.f5447b != z10) {
            DynamicFrameRateManager.setFrameRate(this, 10102, z10 ? -1 : -2, (Bundle) null);
            w4.a.a("COUlFrameRateHelper", "setFrameRate isStart:" + z10);
            this.f5447b = z10;
        }
    }
}
