package com.oplus.systemui.plugins.r8;

import android.os.Bundle;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.w5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0643w5 {
    public boolean b = false;
    public boolean a = false;

    public final void a(boolean z) {
        if (!z || !AbstractC0423o8.f(34, 10)) {
            this.a = false;
            return;
        }
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if (dynamicFrameRateType == 1 || dynamicFrameRateType == 2) {
            this.a = true;
        }
    }

    public final void b(boolean z) {
        if (!this.a) {
            AbstractC0586u4.a("COUlFrameRateHelper", "SetFrameRate not success, mSupportRateVSdk is false");
            return;
        }
        if (this.b != z) {
            DynamicFrameRateManager.setFrameRate(this, 10102, z ? -1 : -2, (Bundle) null);
            AbstractC0586u4.a("COUlFrameRateHelper", "setFrameRate isStart:" + z);
            this.b = z;
        }
    }
}
