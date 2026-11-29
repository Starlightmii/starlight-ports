package com.cos.sweetextras;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ PackageManager b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ j d;

    public u(j jVar, ArrayList arrayList, PackageManager packageManager, Map map) {
        this.d = jVar;
        this.a = arrayList;
        this.b = packageManager;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        SweetExtrasActivity sweetExtrasActivity = this.d.b;
        ScrollView scrollView = new ScrollView(sweetExtrasActivity);
        LinearLayout linearLayout = new LinearLayout(sweetExtrasActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(sweetExtrasActivity.dp(18.0f), sweetExtrasActivity.dp(8.0f), sweetExtrasActivity.dp(18.0f), sweetExtrasActivity.dp(8.0f));
        scrollView.addView(linearLayout);
        String[] strArr = {"Default", "Auto", "Leaf (?)", "Skip (-)"};
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ApplicationInfo applicationInfo = (ApplicationInfo) obj;
            String str = applicationInfo.packageName;
            LinearLayout linearLayout2 = new LinearLayout(sweetExtrasActivity);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(0, sweetExtrasActivity.dp(9.0f), 0, sweetExtrasActivity.dp(9.0f));
            LinearLayout linearLayout3 = new LinearLayout(sweetExtrasActivity);
            linearLayout3.setOrientation(1);
            TextView textView = new TextView(sweetExtrasActivity);
            textView.setText(this.b.getApplicationLabel(applicationInfo));
            textView.setTextSize(14.5f);
            textView.setTextColor(sweetExtrasActivity.mT.onSurface);
            linearLayout3.addView(textView);
            TextView textView2 = new TextView(sweetExtrasActivity);
            textView2.setText(str);
            textView2.setTextSize(11.5f);
            textView2.setTextColor(sweetExtrasActivity.mT.onSurfaceVariant);
            linearLayout3.addView(textView2);
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            Integer num = (Integer) this.c.get(str);
            int iIntValue = num == null ? 0 : num.intValue() + 1;
            String str2 = strArr[iIntValue];
            M3E.Tokens tokens = sweetExtrasActivity.mT;
            if (iIntValue == 0) {
                i = tokens.surfaceContainerHigh;
            } else {
                i = iIntValue == 3 ? tokens.errorContainer : tokens.primaryContainer;
            }
            if (iIntValue == 0) {
                i2 = sweetExtrasActivity.mT.onSurfaceVariant;
            } else {
                i2 = iIntValue == 3 ? sweetExtrasActivity.mT.onErrorContainer : sweetExtrasActivity.mT.onPrimaryContainer;
            }
            TextView textViewMakeChip = sweetExtrasActivity.makeChip(str2, i, i2);
            linearLayout2.addView(textViewMakeChip);
            linearLayout2.setOnClickListener(new t(this, str, textViewMakeChip, strArr));
            linearLayout.addView(linearLayout2);
        }
        new AlertDialog.Builder(sweetExtrasActivity).setTitle("Target Apps (Tap to cycle)").setView(scrollView).setPositiveButton("Save", new o(this, 2)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }
}
