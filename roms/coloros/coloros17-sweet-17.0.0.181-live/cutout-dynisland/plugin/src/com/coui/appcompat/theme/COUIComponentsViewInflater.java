package com.coui.appcompat.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.systemui.plugins.r8.C0138e2;
import com.oplus.systemui.plugins.r8.C0531s5;

/* JADX INFO: loaded from: classes2.dex */
public class COUIComponentsViewInflater extends C0138e2 {
    @Override // com.oplus.systemui.plugins.r8.C0138e2
    public AppCompatTextView createTextView(Context context, AttributeSet attributeSet) {
        return new C0531s5(context, attributeSet);
    }
}
