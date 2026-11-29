package com.oplus.cota.querysn;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.widget.TextView;
import androidx.lifecycle.q0;
import com.coui.appcompat.button.COUIButton;
import com.oplus.cota.R;
import java.util.ArrayList;
import ka.i;
import l8.b;
import l8.e;
import r8.g0;
import r8.n0;
import x1.d;
import x9.w;

/* JADX INFO: loaded from: classes.dex */
public final class QuerySnActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5284c;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        g0.a("QuerySerialNumber", "---------- begin of QuerySerialNumber----------");
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f5283b = intent != null ? intent.getStringExtra("pcba") : null;
        Intent intent2 = getIntent();
        this.f5284c = intent2 != null ? intent2.getStringExtra("token") : null;
        g0.a("QuerySerialNumber", "show IndividualStatementDialog");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(new ContextThemeWrapper(this, d.v(this) ? 2131886982 : R.style.Theme_COUI_Main), 2131886409);
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(R.string.check_privacy_link_string));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new e(this));
        b bVar = new b(contextThemeWrapper);
        COUIButton cOUIButton = bVar.f7055c;
        if (cOUIButton != null) {
            cOUIButton.setSingleLine(false);
        }
        COUIButton cOUIButton2 = bVar.f7055c;
        if (cOUIButton2 != null) {
            cOUIButton2.setMaxLines(2);
        }
        TextView textView = bVar.f7053a;
        if (textView != null) {
            textView.setText(contextThemeWrapper.getString(R.string.individual_title));
        }
        TextView textView2 = bVar.f7054b;
        if (textView2 != null) {
            String string = getString(R.string.individual_text, getString(R.string.check_privacy_link_string));
            i.d(string, "getString(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            ra.b bVar2 = new ra.b(((ArrayList) new q0(1, arrayList).f1733b).iterator());
            while (bVar2.f8704b.hasNext()) {
                w wVar = (w) bVar2.next();
                int i7 = wVar.f10716a;
                String str = (String) wVar.f10717b;
                int iP = sa.e.P(string, str, 0, 6);
                spannableStringBuilder.setSpan(new l8.d(contextThemeWrapper, arrayList2, i7), iP, str.length() + iP, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        bVar.d = new n0(this);
        bVar.show();
        this.f5282a = bVar;
    }
}
