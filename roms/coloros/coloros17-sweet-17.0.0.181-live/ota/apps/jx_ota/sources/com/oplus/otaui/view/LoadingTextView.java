package com.oplus.otaui.view;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.view.b;
import androidx.view.e;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.oplus.ota.R;
import n8.g;
import n8.h;
import p000if.c;
import rd.d;

/* JADX INFO: loaded from: classes2.dex */
public class LoadingTextView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f8304b;
    public TextView c;
    public COUICompProgressIndicator d;

    public LoadingTextView(Context context) {
        super(context);
        this.f8303a = "LoadingTextView";
        a(context);
    }

    public final void a(Context context) {
        TextView textView;
        this.f8304b = context;
        View viewInflate = View.inflate(context, R.layout.view_loading_text, this);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_check_update_message);
        this.d = (COUICompProgressIndicator) viewInflate.findViewById(R.id.coui_loading);
        String string = context.getString(R.string.checking_for_update_no_tail);
        SpannableString spannableString = new SpannableString(e.l(string, " "));
        spannableString.setSpan(new d(this, context), string.length(), string.length() + 1, 33);
        this.c.setText(spannableString);
        if (h.M()) {
            this.d.post(new c(8, this, context));
        } else {
            if (g.W0(context)) {
                this.c.setTextColor(Color.parseColor("#FFFFFF"));
            } else {
                this.c.setTextColor(Color.parseColor("#000000"));
            }
            this.c.setForceDarkAllowed(true);
        }
        if (this.d == null || (textView = this.c) == null) {
            return;
        }
        textView.post(new b(this, 27));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        TextView textView;
        super.onSizeChanged(i9, i10, i11, i12);
        if (this.d == null || (textView = this.c) == null) {
            return;
        }
        textView.post(new b(this, 27));
    }

    public LoadingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8303a = "LoadingTextView";
        a(context);
    }

    public LoadingTextView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8303a = "LoadingTextView";
        a(context);
    }
}
