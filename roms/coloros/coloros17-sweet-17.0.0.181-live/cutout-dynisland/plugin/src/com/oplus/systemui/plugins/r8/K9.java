package com.oplus.systemui.plugins.r8;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class K9 extends AbstractC0591u9 {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public K9(EditText editText) {
        this.b = new WeakReference(editText);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0591u9
    public void a() {
        switch (this.a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.e();
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0591u9
    public final void b() {
        switch (this.a) {
            case 0:
                L9.a((EditText) this.b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.e();
                }
                break;
        }
    }

    public K9(SwitchCompat switchCompat) {
        this.b = new WeakReference(switchCompat);
    }
}
