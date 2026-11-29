package com.coui.appcompat.input;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import b5.b;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPathAdapter;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$layout;
import java.util.ArrayList;
import u4.d;
import u4.e;
import v5.a;
import v5.f;

/* JADX INFO: loaded from: classes.dex */
public class COUILockScreenPwdInputView extends COUIInputView {
    public final Rect E;
    public final Path F;
    public final RectF G;
    public View H;
    public int I;
    public int J;
    public OplusOutlineAdapter K;
    public d L;
    public e M;
    public int N;
    public float O;
    public int P;
    public int Q;
    public Bitmap R;
    public Paint S;

    public COUILockScreenPwdInputView(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingBottom() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_bottom);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingEnd() {
        return this.f3279a.getWidth();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_top);
    }

    public int getInputCount() {
        String couiEditTexttNoEllipsisText = this.f3283f.getCouiEditTexttNoEllipsisText();
        if (this.f3283f.getText() == null || couiEditTexttNoEllipsisText.length() <= 0) {
            return 0;
        }
        return couiEditTexttNoEllipsisText.length();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_view;
    }

    public int getMinInputCount() {
        return this.I;
    }

    @Deprecated
    public View getmLockScreenPwdCard() {
        return this.H;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final void l() {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final COUIEditText o(Context context, AttributeSet attributeSet) {
        return this.J == 1 ? new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEditDesktop) : new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEdit);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.J == 1 && f.c(a.MID_END)) {
            int iSave = canvas.save();
            if (this.S == null) {
                Paint paint = new Paint();
                this.S = paint;
                paint.setColor(this.N);
                this.S.setStyle(Paint.Style.STROKE);
                this.S.setStrokeWidth(this.O * 2.0f);
            }
            canvas.drawPath(this.F, this.S);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            canvas.drawBitmap(this.R, 0.0f, 0.0f, (Paint) null);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        RectF rectF = this.G;
        rectF.right = i7;
        rectF.bottom = i10;
        u(rectF);
        if (i7 <= 0 || i10 <= 0 || this.J != 1 || !f.c(a.MID_END)) {
            return;
        }
        e eVar = this.M;
        if (eVar == null) {
            this.M = new e(getWidth(), getHeight());
        } else {
            ArrayList arrayList = eVar.f9648a;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList arrayList2 = eVar.f9649b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        e eVar2 = this.M;
        int i13 = this.P;
        Path path = this.F;
        eVar2.a(32.0f, -8.0f, i13, 20.0f, path);
        this.M.a(8.0f, 2.0f, this.Q, 12.0f, path);
        this.R = this.M.b();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final void r(Context context, AttributeSet attributeSet) {
    }

    @Deprecated
    public void setDefaultInputLockScreenPwdWidth(int i7) {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setEnableInputCount(boolean z10) {
        this.f3281c = z10;
        v();
        k();
    }

    public void setInputType(int i7) {
        if (this.f3282e == i7) {
            return;
        }
        this.f3282e = i7;
        n();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setMaxCount(int i7) {
        this.d = i7;
        v();
        k();
    }

    public void setMinInputCount(int i7) {
        this.I = i7;
    }

    public final void u(RectF rectF) {
        float fHeight = rectF.height() / 2.0f;
        if (this.L == null) {
            this.L = new d(this);
        }
        d dVar = this.L;
        int i7 = dVar.f9645a;
        Path path = this.F;
        if (i7 == 0) {
            path.reset();
            b.a(this.L.f9647c.F, rectF, fHeight);
        } else if (i7 != 1) {
            path.reset();
            path.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CCW);
        } else {
            OplusPathAdapter oplusPathAdapter = dVar.f9646b;
            path.reset();
            oplusPathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, fHeight, fHeight, Path.Direction.CCW);
        }
    }

    public final void v() {
        String couiEditTexttNoEllipsisText = this.f3283f.getCouiEditTexttNoEllipsisText();
        if (this.d <= 0 || this.f3283f.getText() == null) {
            return;
        }
        int length = couiEditTexttNoEllipsisText.length();
        int i7 = this.d;
        if (length > i7) {
            this.f3283f.setText(couiEditTexttNoEllipsisText.subSequence(0, i7));
        }
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_edit_margin);
        this.E = new Rect();
        this.F = new Path();
        this.G = new RectF();
        this.I = 6;
        this.J = 0;
        this.L = null;
        this.N = 0;
    }
}
