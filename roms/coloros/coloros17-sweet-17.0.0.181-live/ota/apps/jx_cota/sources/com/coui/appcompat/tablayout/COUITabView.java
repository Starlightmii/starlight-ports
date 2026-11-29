package com.coui.appcompat.tablayout;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.b;
import androidx.appcompat.widget.x3;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.google.android.material.datepicker.u;
import com.support.reddot.R$plurals;
import com.support.reddot.R$string;
import com.support.tablayout.R$layout;
import i0.o0;
import java.util.WeakHashMap;
import l5.a;
import l5.c;
import p5.f;
import pa.d;
import z.h;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public class COUITabView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f4012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f4013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f4014c;
    public ImageView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public COUIHintRedDot f4015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f4016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f4017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f4018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f4019i;
    public final c j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4022m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final COUITabLayout f4023n;

    public COUITabView(Context context, COUITabLayout cOUITabLayout) {
        super(context);
        RectF rectF = new RectF();
        this.f4012a = rectF;
        this.f4021l = 1;
        this.f4023n = cOUITabLayout;
        if (cOUITabLayout.I != 0) {
            Resources resources = context.getResources();
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = n.f10869a;
            Drawable drawableA = h.a(resources, cOUITabLayout.I, theme);
            WeakHashMap weakHashMap = o0.f6329a;
            setBackground(drawableA);
        }
        int tabPaddingStart = cOUITabLayout.getTabPaddingStart();
        int tabPaddingTop = cOUITabLayout.getTabPaddingTop();
        int tabPaddingEnd = cOUITabLayout.getTabPaddingEnd();
        int tabPaddingBottom = cOUITabLayout.getTabPaddingBottom();
        WeakHashMap weakHashMap2 = o0.f6329a;
        setPaddingRelative(tabPaddingStart, tabPaddingTop, tabPaddingEnd, tabPaddingBottom);
        setGravity(17);
        setOrientation(0);
        setClickable(true);
        setDefaultFocusHighlightEnabled(false);
        a aVar = new a(getContext(), 1);
        this.f4019i = aVar;
        float f2 = 8;
        float fRound = Math.round(getResources().getDisplayMetrics().density * f2);
        float fRound2 = Math.round(getResources().getDisplayMetrics().density * f2);
        aVar.f6965q = rectF;
        aVar.f6961m = fRound;
        aVar.f6962n = fRound2;
        a aVar2 = this.f4019i;
        aVar2.f6958i = false;
        aVar2.f6963o = 0.0f;
        c cVar = new c(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.f4019i});
        this.j = cVar;
        super.setBackground(cVar);
        setForceDarkAllowed(false);
        this.f4020k = R$plurals.red_dot_with_number_description;
    }

    public final void a() {
        f fVar = this.f4013b;
        u uVar = null;
        View view = fVar != null ? fVar.f8211g : null;
        boolean z10 = false;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
                addView(view, 0, new ViewGroup.LayoutParams(-2, -2));
            }
            this.f4016f = view;
            TextView textView = this.f4014c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.d.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f4017g = textView2;
            if (textView2 != null) {
                this.f4021l = textView2.getMaxLines();
            }
            this.f4018h = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view2 = this.f4016f;
            if (view2 != null) {
                removeView(view2);
                this.f4016f = null;
            }
            this.f4017g = null;
            this.f4018h = null;
        }
        if (this.f4016f == null) {
            if (this.d == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.coui_tab_layout_icon, (ViewGroup) this, false);
                addView(imageView2, 0);
                this.d = imageView2;
            }
            TextView textView3 = this.f4014c;
            COUITabLayout cOUITabLayout = this.f4023n;
            if (textView3 == null) {
                TextView textView4 = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.coui_tab_layout_text, (ViewGroup) this, false);
                this.f4014c = textView4;
                addView(textView4);
                TextView textView5 = this.f4014c;
                int i7 = cOUITabLayout.Q;
                int i10 = cOUITabLayout.R;
                int i11 = cOUITabLayout.S;
                int i12 = cOUITabLayout.T;
                WeakHashMap weakHashMap = o0.f6329a;
                textView5.setPaddingRelative(i7, i10, i11, i12);
                this.f4021l = this.f4014c.getMaxLines();
                TextView textView6 = this.f4014c;
                boolean z11 = fVar != null && fVar.a();
                if (textView6 != null) {
                    if (d.l() < 12) {
                        textView6.getPaint().setFakeBoldText(z11);
                    } else {
                        textView6.setTypeface(z11 ? Typeface.create("sans-serif-medium", 0) : Typeface.DEFAULT);
                    }
                }
            }
            COUIHintRedDot cOUIHintRedDot = this.f4015e;
            if (cOUIHintRedDot != null) {
                uVar = new u();
                uVar.f4482a = cOUIHintRedDot.getPointMode();
                uVar.f4483b = cOUIHintRedDot.getPointNumber();
                uVar.f4484c = cOUIHintRedDot.getPointText();
                removeView(this.f4015e);
            }
            this.f4015e = new COUIHintRedDot(getContext());
            this.f4015e.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            addView(this.f4015e);
            if (uVar != null) {
                COUIHintRedDot cOUIHintRedDot2 = this.f4015e;
                cOUIHintRedDot2.setPointMode(uVar.f4482a);
                cOUIHintRedDot2.setPointNumber(uVar.f4483b);
                cOUIHintRedDot2.setPointText((String) uVar.f4484c);
            }
            this.f4014c.setTextSize(0, cOUITabLayout.getTabTextSize());
            if (fVar == null || !fVar.a()) {
                this.f4014c.setTypeface(cOUITabLayout.W);
            } else {
                this.f4014c.setTypeface(cOUITabLayout.V);
            }
            this.f4014c.setIncludeFontPadding(false);
            ColorStateList colorStateList = cOUITabLayout.U;
            if (colorStateList != null) {
                this.f4014c.setTextColor(colorStateList);
            }
            b(this.f4014c, this.d);
        } else {
            if (this.f4014c == null) {
                this.f4014c = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.coui_tab_layout_text, (ViewGroup) this, false);
            }
            TextView textView7 = this.f4017g;
            if (textView7 != null || this.f4018h != null) {
                b(textView7, this.f4018h);
            }
        }
        if (fVar != null && fVar.a()) {
            z10 = true;
        }
        setSelected(z10);
    }

    public final void b(TextView textView, ImageView imageView) {
        f fVar = this.f4013b;
        Drawable drawable = fVar != null ? fVar.f8208c : null;
        CharSequence charSequence = fVar != null ? fVar.d : null;
        CharSequence charSequence2 = fVar != null ? fVar.f8209e : null;
        int iRound = 0;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
            imageView.setContentDescription(charSequence2);
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (zIsEmpty) {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            } else {
                CharSequence text = textView.getText();
                textView.setText(charSequence);
                textView.setVisibility(0);
                COUITabLayout cOUITabLayout = this.f4023n;
                boolean z10 = cOUITabLayout.f3988b0;
                COUISlidingTabStrip cOUISlidingTabStrip = cOUITabLayout.J;
                if (z10) {
                    if (cOUISlidingTabStrip != null) {
                        cOUITabLayout.f3988b0 = false;
                        cOUISlidingTabStrip.requestLayout();
                    }
                } else if (!charSequence.equals(text)) {
                    cOUISlidingTabStrip.post(new b(16, this));
                }
                textView.setMaxLines(this.f4021l);
                setVisibility(0);
            }
            textView.setContentDescription(charSequence2);
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (!zIsEmpty && imageView.getVisibility() == 0) {
                iRound = Math.round(getResources().getDisplayMetrics().density * 8);
            }
            if (iRound != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iRound;
                imageView.requestLayout();
            }
        }
        x3.a(this, zIsEmpty ? charSequence2 : null);
    }

    public COUIHintRedDot getHintRedDot() {
        return this.f4015e;
    }

    public boolean getSelectedByClick() {
        return this.f4022m;
    }

    public f getTab() {
        return this.f4013b;
    }

    public TextView getTextView() {
        return this.f4014c;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(androidx.appcompat.app.b.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        TextView textView;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(androidx.appcompat.app.b.class.getName());
        accessibilityNodeInfo.setCollectionItemInfo(j0.f.a(0, 1, this.f4013b.f8210f, 1, isSelected()).f6406a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j0.b.f6395g.f6403a);
        }
        CharSequence text = this.f4013b.f8209e;
        if (this.f4016f == null && ((text == null || text == "") && (textView = this.f4014c) != null)) {
            text = textView.getText();
        }
        if (this.f4015e.getPointMode() == 1 || this.f4015e.getPointMode() == 4) {
            text = ((Object) text) + "," + getResources().getString(R$string.red_dot_description);
        }
        if (this.f4015e.getPointMode() == 2 || this.f4015e.getPointMode() == 5) {
            String quantityString = "," + getResources().getString(R$string.red_dot_description);
            String pointText = this.f4015e.getPointText();
            Integer numValueOf = null;
            if (pointText != null && !pointText.trim().isEmpty()) {
                try {
                    numValueOf = Integer.valueOf(pointText.trim());
                } catch (Exception unused) {
                }
            }
            if (numValueOf != null) {
                quantityString = getResources().getQuantityString(this.f4020k, numValueOf.intValue(), numValueOf);
            }
            text = ((Object) text) + "," + quantityString;
        }
        accessibilityNodeInfo.setContentDescription(text);
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.google.android.material.R$string.item_view_role_description));
        if (isSelected()) {
            return;
        }
        accessibilityNodeInfo.setStateDescription(getContext().getResources().getString(com.support.appcompat.R$string.coui_accessibility_unselected));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.f4012a.set(0.0f, 0.0f, i7, i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (motionEvent.getAction() == 0) {
                COUITabLayout cOUITabLayout = this.f4023n;
                if (cOUITabLayout.f3992g0) {
                    f fVar = cOUITabLayout.P;
                    if (fVar != null && fVar.f8207b != this) {
                        performHapticFeedback(302);
                    }
                    this.j.e(true);
                }
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.j.e(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f4013b == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.f4023n.f3989c0 = false;
        this.f4022m = true;
        f fVar = this.f4013b;
        COUITabLayout cOUITabLayout = fVar.f8206a;
        if (cOUITabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
        }
        cOUITabLayout.n(fVar, true);
        this.f4022m = false;
        return true;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.j;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.f(new ColorDrawable(0));
        } else {
            cVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        TextView textView = this.f4014c;
        if (textView != null) {
            textView.setEnabled(z10);
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setEnabled(z10);
        }
        View view = this.f4016f;
        if (view != null) {
            view.setEnabled(z10);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        TextView textView;
        boolean z11 = isSelected() != z10;
        super.setSelected(z10);
        if (z11 && (textView = this.f4014c) != null) {
            COUITabLayout cOUITabLayout = this.f4023n;
            if (z10) {
                textView.setTypeface(cOUITabLayout.V);
            } else {
                textView.setTypeface(cOUITabLayout.W);
            }
        }
        TextView textView2 = this.f4014c;
        if (textView2 != null) {
            textView2.setForceDarkAllowed(!z10);
        }
        TextView textView3 = this.f4014c;
        if (textView3 != null) {
            textView3.setSelected(z10);
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setSelected(z10);
        }
        View view = this.f4016f;
        if (view != null) {
            view.setSelected(z10);
        }
    }

    public void setTab(f fVar) {
        if (fVar != this.f4013b) {
            this.f4013b = fVar;
            a();
        }
    }
}
