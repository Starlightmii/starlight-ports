package com.oplus.otaui.enterprise.ui;

import a2.a0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.ota.R;
import db.d;
import j8.b;
import java.util.ArrayList;
import ld.h;

/* JADX INFO: loaded from: classes2.dex */
public class VerificationCodeInput extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f8286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f8287b;
    public final Drawable c;
    public h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f8289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EditText f8290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f8291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8292i;

    public VerificationCodeInput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8286a = null;
        this.f8287b = null;
        this.c = null;
        ArrayList arrayList = new ArrayList();
        this.f8288e = arrayList;
        this.f8292i = false;
        this.f8291h = context;
        LayoutInflater.from(context).inflate(R.layout.enterprise_verify_code_layout, this);
        this.f8286a = getResources().getDrawable(R.drawable.verification_edit_bg_focus);
        this.f8287b = getResources().getDrawable(R.drawable.verification_edit_bg_normal);
        this.c = getResources().getDrawable(R.drawable.verification_edit_bg_red);
        EditText editText = (EditText) findViewById(R.id.edit_text);
        this.f8290g = editText;
        editText.addTextChangedListener(new a2.h(this, 6));
        arrayList.add((TextView) findViewById(R.id.input1));
        arrayList.add((TextView) findViewById(R.id.input2));
        arrayList.add((TextView) findViewById(R.id.input3));
        arrayList.add((TextView) findViewById(R.id.input4));
        arrayList.add((TextView) findViewById(R.id.input5));
        arrayList.add((TextView) findViewById(R.id.input6));
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ((TextView) arrayList.get(i9)).setBackground(this.f8287b);
            ((TextView) arrayList.get(i9)).setOnClickListener(new a0(this, 17));
        }
        ((TextView) arrayList.get(0)).setBackground(this.f8286a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVerifyCode(String str) {
        ArrayList arrayList;
        Drawable drawable;
        Handler handler;
        int i9 = 0;
        while (true) {
            arrayList = this.f8288e;
            int size = arrayList.size();
            drawable = this.f8287b;
            if (i9 >= size) {
                break;
            }
            ((TextView) arrayList.get(i9)).setBackground(drawable);
            ((TextView) arrayList.get(i9)).setText("");
            i9++;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            ((TextView) arrayList.get(i10)).setText("" + str.charAt(i10));
            ((TextView) arrayList.get(i10)).setBackground(drawable);
        }
        Drawable drawable2 = this.f8286a;
        if (length == 0) {
            ((TextView) arrayList.get(0)).setBackground(drawable2);
        } else if (length == arrayList.size()) {
            ((TextView) arrayList.get(length - 1)).setBackground(drawable2);
        } else {
            ((TextView) arrayList.get(length)).setBackground(drawable2);
        }
        b bVar = (b) this.d;
        bVar.getClass();
        EnterpriseEntryActivity.Q = str;
        int length2 = str.length();
        EnterpriseEntryActivity enterpriseEntryActivity = (EnterpriseEntryActivity) bVar.f10401b;
        if (length2 == 6) {
            enterpriseEntryActivity.L.setEnabled(true);
        } else {
            enterpriseEntryActivity.L.setEnabled(false);
        }
        if (!this.f8292i || (handler = this.f8289f) == null) {
            return;
        }
        handler.sendEmptyMessage(Const.STEP_CHECK_UPDATE_FAILED);
    }

    public final void b() {
        this.f8290g.requestFocus();
        this.f8290g.post(new d(this, 21));
    }

    public void setHandler(Handler handler) {
        this.f8289f = handler;
    }

    public void setOnVerifyCodeChangeListener(h hVar) {
        this.d = hVar;
    }
}
