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
import b3.d;
import c2.e;
import c2.f;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPathAdapter;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class COUILockScreenPwdInputView extends COUIInputView {
    public final Rect K;
    public final Path L;
    public final RectF M;
    public View N;
    public int O;
    public int P;
    public OplusOutlineAdapter Q;
    public e R;
    public f S;
    public int T;
    public float U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Bitmap f3760a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Paint f3761b0;

    public COUILockScreenPwdInputView(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingBottom() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_bottom);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingEnd() {
        return this.f3580a.getWidth();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_top);
    }

    public int getInputCount() {
        String couiEditTexttNoEllipsisText = this.f3583f.getCouiEditTexttNoEllipsisText();
        if (this.f3583f.getText() == null || couiEditTexttNoEllipsisText.length() <= 0) {
            return 0;
        }
        return couiEditTexttNoEllipsisText.length();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_view;
    }

    public int getMinInputCount() {
        return this.O;
    }

    @Deprecated
    public View getmLockScreenPwdCard() {
        return this.N;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final void k() {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final COUIEditText n(Context context, AttributeSet attributeSet) {
        return this.P == 1 ? new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEditDesktop) : new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEdit);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.P == 1 && d.b(d.f2616a)) {
            int iSave = canvas.save();
            if (this.f3761b0 == null) {
                Paint paint = new Paint();
                this.f3761b0 = paint;
                paint.setColor(this.T);
                this.f3761b0.setStyle(Paint.Style.STROKE);
                this.f3761b0.setStrokeWidth(this.U * 2.0f);
            }
            canvas.drawPath(this.L, this.f3761b0);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            canvas.drawBitmap(this.f3760a0, 0.0f, 0.0f, (Paint) null);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        RectF rectF = this.M;
        rectF.right = i9;
        rectF.bottom = i10;
        float fHeight = rectF.height() / 2.0f;
        if (this.R == null) {
            this.R = new e(this);
        }
        e eVar = this.R;
        int i13 = eVar.f2714b;
        Path path = this.L;
        if (i13 == 0) {
            path.reset();
            u4.d.H(((COUILockScreenPwdInputView) this.R.d).L, rectF, fHeight);
        } else if (i13 != 1) {
            path.reset();
            path.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CCW);
        } else {
            OplusPathAdapter oplusPathAdapter = (OplusPathAdapter) eVar.c;
            path.reset();
            oplusPathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, fHeight, fHeight, Path.Direction.CCW);
        }
        if (i9 <= 0 || i10 <= 0 || this.P != 1 || !d.b(d.f2616a)) {
            return;
        }
        f fVar = this.S;
        if (fVar == null) {
            this.S = new f(getWidth(), getHeight());
        } else {
            ArrayList arrayList = fVar.c;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList arrayList2 = (ArrayList) fVar.d;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.S.a(32.0f, -8.0f, this.V, 20.0f, path);
        this.S.a(8.0f, 2.0f, this.W, 12.0f, path);
        this.f3760a0 = this.S.c();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final void q(Context context, AttributeSet attributeSet) {
    }

    @Deprecated
    public void setDefaultInputLockScreenPwdWidth(int i9) {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setEnableInputCount(boolean z10) {
        this.c = z10;
        t();
        h();
    }

    public void setInputType(int i9) {
        if (this.f3582e == i9) {
            return;
        }
        this.f3582e = i9;
        m();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setMaxCount(int i9) {
        this.d = i9;
        t();
        h();
    }

    public void setMinInputCount(int i9) {
        this.O = i9;
    }

    public final void t() {
        String couiEditTexttNoEllipsisText = this.f3583f.getCouiEditTexttNoEllipsisText();
        if (this.d <= 0 || this.f3583f.getText() == null) {
            return;
        }
        int length = couiEditTexttNoEllipsisText.length();
        int i9 = this.d;
        if (length > i9) {
            this.f3583f.setText(couiEditTexttNoEllipsisText.subSequence(0, i9));
        }
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_edit_margin);
        this.K = new Rect();
        this.L = new Path();
        this.M = new RectF();
        this.O = 6;
        this.P = 0;
        this.R = null;
        this.T = 0;
    }
}
