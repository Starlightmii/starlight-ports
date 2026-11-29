package com.cos.sweetextras;

import android.view.View;
import android.widget.TextView;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t implements View.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ u d;

    public t(u uVar, String str, TextView textView, String[] strArr) {
        this.d = uVar;
        this.a = str;
        this.b = textView;
        this.c = strArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        u uVar = this.d;
        Map map = uVar.c;
        String str = this.a;
        Integer num = (Integer) map.get(str);
        int iIntValue = ((num == null ? 0 : num.intValue() + 1) + 1) % 4;
        if (iIntValue == 0) {
            uVar.c.remove(str);
        } else {
            uVar.c.put(str, Integer.valueOf(iIntValue - 1));
        }
        String str2 = this.c[iIntValue];
        TextView textView = this.b;
        textView.setText(str2);
        SweetExtrasActivity sweetExtrasActivity = uVar.d.b;
        M3E.Tokens tokens = sweetExtrasActivity.mT;
        if (iIntValue == 0) {
            i = tokens.surfaceContainerHigh;
        } else {
            i = iIntValue == 3 ? tokens.errorContainer : tokens.primaryContainer;
        }
        textView.setBackground(M3E.pillBg(sweetExtrasActivity, i, 0, 0, 0.0f));
        M3E.Tokens tokens2 = uVar.d.b.mT;
        if (iIntValue == 0) {
            i2 = tokens2.onSurfaceVariant;
        } else {
            i2 = iIntValue == 3 ? tokens2.onErrorContainer : tokens2.onPrimaryContainer;
        }
        textView.setTextColor(i2);
    }
}
