package com.coui.appcompat.searchview;

import a2.y;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.animation.PathInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class COUIHintAnimationLayout extends FrameLayout {
    public static final PathInterpolator B = b0.a.b(0.3f, 0.0f, 0.2f, 1.0f);
    public static final com.coui.appcompat.animation.b C = new com.coui.appcompat.animation.b(0);
    public ColorStateList A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f4575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4576b;
    public m2.a c;
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f4577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f4578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f4580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnimatorSet f4581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObjectAnimator f4582j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObjectAnimator f4583p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObjectAnimator f4584r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ObjectAnimator f4585s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public EditText f4586t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4587u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4588v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4589w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4590y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4591z;

    public COUIHintAnimationLayout(Context context) {
        this(context, null);
    }

    public static void b(COUIHintAnimationLayout cOUIHintAnimationLayout, String str) {
        if (cOUIHintAnimationLayout.f4578f == null) {
            return;
        }
        int i9 = cOUIHintAnimationLayout.f4591z + 1;
        cOUIHintAnimationLayout.f4591z = i9;
        int i10 = cOUIHintAnimationLayout.f4590y;
        if (i10 != -1 && i9 > i10) {
            cOUIHintAnimationLayout.c();
            return;
        }
        cOUIHintAnimationLayout.f4579g = str;
        int measuredHeight = ((cOUIHintAnimationLayout.getMeasuredHeight() - cOUIHintAnimationLayout.f4578f.getLineHeight()) / 2) + cOUIHintAnimationLayout.f4587u;
        if (cOUIHintAnimationLayout.f4580h == null || cOUIHintAnimationLayout.f4581i == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.f4578f, "translationY", 0.0f, -measuredHeight);
            cOUIHintAnimationLayout.f4582j = objectAnimatorOfFloat;
            PathInterpolator pathInterpolator = B;
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.f4578f, "alpha", 1.0f, 0.0f);
            cOUIHintAnimationLayout.f4583p = objectAnimatorOfFloat2;
            com.coui.appcompat.animation.b bVar = C;
            objectAnimatorOfFloat2.setInterpolator(bVar);
            AnimatorSet animatorSet = new AnimatorSet();
            cOUIHintAnimationLayout.f4580h = animatorSet;
            animatorSet.playTogether(cOUIHintAnimationLayout.f4582j, cOUIHintAnimationLayout.f4583p);
            cOUIHintAnimationLayout.f4580h.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.getNextHintTextView(), "translationY", measuredHeight, 0.0f);
            cOUIHintAnimationLayout.f4584r = objectAnimatorOfFloat3;
            objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.getNextHintTextView(), "alpha", 0.0f, 1.0f);
            cOUIHintAnimationLayout.f4585s = objectAnimatorOfFloat4;
            objectAnimatorOfFloat4.setInterpolator(bVar);
            AnimatorSet animatorSet2 = new AnimatorSet();
            cOUIHintAnimationLayout.f4581i = animatorSet2;
            animatorSet2.playTogether(cOUIHintAnimationLayout.f4584r, cOUIHintAnimationLayout.f4585s);
            cOUIHintAnimationLayout.f4581i.setDuration(250L);
            cOUIHintAnimationLayout.f4581i.addListener(new y(cOUIHintAnimationLayout, 7));
        } else {
            cOUIHintAnimationLayout.f4582j.setTarget(cOUIHintAnimationLayout.f4578f);
            cOUIHintAnimationLayout.f4583p.setTarget(cOUIHintAnimationLayout.f4578f);
            cOUIHintAnimationLayout.f4584r.setTarget(cOUIHintAnimationLayout.getNextHintTextView());
            cOUIHintAnimationLayout.f4585s.setTarget(cOUIHintAnimationLayout.getNextHintTextView());
        }
        cOUIHintAnimationLayout.postDelayed(new m2.a(cOUIHintAnimationLayout, 1), 150L);
        cOUIHintAnimationLayout.f4580h.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getNextHintTextView() {
        TextView textView = this.f4578f;
        TextView textView2 = this.d;
        return textView == textView2 ? this.f4577e : textView2;
    }

    public final void c() {
        ArrayList arrayList;
        AnimatorSet animatorSet;
        removeCallbacks(this.c);
        if (!this.f4588v || (arrayList = this.f4575a) == null || arrayList.size() == 0) {
            Log.e("COUIHintAnimationLayout", "pauseHintsAnimation return");
            return;
        }
        AnimatorSet animatorSet2 = this.f4581i;
        if ((animatorSet2 != null && animatorSet2.isRunning()) || ((animatorSet = this.f4580h) != null && animatorSet.isRunning())) {
            this.x = true;
            return;
        }
        this.d.setTranslationY(0.0f);
        this.d.setAlpha(1.0f);
        this.f4577e.setTranslationY(0.0f);
        this.f4577e.setAlpha(1.0f);
        this.f4588v = false;
        if (TextUtils.isEmpty(this.f4579g)) {
            this.d.setVisibility(8);
            this.f4577e.setVisibility(8);
        } else {
            this.f4578f.setText(this.f4579g);
            this.f4578f.setVisibility(0);
            getNextHintTextView().setVisibility(8);
        }
    }

    public TextView getCurrentHintTextView() {
        return this.f4578f;
    }

    public List<String> getHintStrings() {
        return this.f4575a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setHintsAnimation(this.f4575a);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        if (i9 == 0) {
            if (this.f4589w) {
                setHintsAnimation(this.f4575a);
                this.f4589w = false;
                return;
            }
            return;
        }
        if (this.f4588v) {
            c();
            this.f4589w = true;
        }
    }

    public void setCOUIHintAnimationChangeListener(m2.b bVar) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        TextView textView = this.d;
        if (textView != null) {
            textView.setEnabled(z10);
        }
        TextView textView2 = this.f4577e;
        if (textView2 == null) {
            return;
        }
        textView2.setEnabled(z10);
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        this.A = colorStateList;
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.f4577e;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
    }

    public void setHintsAnimation(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f4586t == null) {
            if (!(getChildAt(0) instanceof EditText)) {
                Log.e("COUIHintAnimationLayout", "Before calling this method, you must ensure that there is an edittext object in the container:1, you can call setSearchEditText or add an edittext yourself, refer to COUISearchBar2, you can put an edittext object in xml ( Refer to coui_search_view_animated_support_layout)to use the related functions of this animation container");
                return;
            }
            this.f4586t = (EditText) getChildAt(0);
        }
        if (!TextUtils.isEmpty(this.f4586t.getText().toString())) {
            Log.e("COUIHintAnimationLayout", "Setting hints animation content is invalid when the searchEdittext has a value");
            return;
        }
        if (this.d == null && this.f4577e == null) {
            Context context = getContext();
            int i9 = R$style.Widget_COUI_EditText_SearchViewStyle_HintText;
            this.d = new TextView(new ContextThemeWrapper(context, i9), null);
            this.f4577e = new TextView(new ContextThemeWrapper(getContext(), i9), null);
            this.d.setImportantForAccessibility(2);
            this.f4577e.setImportantForAccessibility(2);
            TextView textView = this.d;
            int i10 = com.support.appcompat.R$style.couiTextAppearanceBodyL;
            textView.setTextAppearance(i10);
            this.f4577e.setTextAppearance(i10);
            ColorStateList colorStateList = this.A;
            if (colorStateList != null) {
                this.d.setTextColor(colorStateList);
                this.f4577e.setTextColor(this.A);
            }
            TextView textView2 = this.d;
            boolean zIsEnabled = isEnabled();
            if (textView2 != null) {
                textView2.setEnabled(zIsEnabled);
            }
            TextView textView3 = this.f4577e;
            boolean zIsEnabled2 = isEnabled();
            if (textView3 != null) {
                textView3.setEnabled(zIsEnabled2);
            }
            this.d.setId(R$id.coui_hint_text_view_first);
            this.f4577e.setId(R$id.coui_hint_text_view_then);
            addView(this.d);
            addView(this.f4577e);
            EditText editText = this.f4586t;
            if (editText != null) {
                setTextSize((int) editText.getTextSize());
            }
        }
        if (this.c == null) {
            this.f4575a = new ArrayList();
            this.c = new m2.a(this, 0);
            this.f4586t.addTextChangedListener(new com.google.android.material.textfield.h(this, 2));
        }
        if (!this.f4575a.equals(list)) {
            this.f4575a.clear();
            this.f4575a.addAll(list);
            this.f4576b = 0;
            this.f4579g = null;
            this.f4591z = 0;
        }
        if (this.f4578f == null) {
            this.f4578f = this.d;
        }
        if (TextUtils.isEmpty(this.f4579g)) {
            this.f4579g = (String) this.f4575a.get(this.f4576b);
        }
        this.f4578f.setText(this.f4579g);
        this.f4578f.setVisibility(0);
        removeCallbacks(this.c);
        this.f4586t.setHint("");
        postDelayed(this.c, 3000L);
        this.f4588v = true;
    }

    public void setRepeatCount(int i9) {
        if (i9 <= 0) {
            Log.e("COUIHintAnimationLayout", "RepeatCount must be greater than zero");
        } else {
            this.f4590y = i9;
        }
    }

    public void setSearchEditText(EditText editText) {
        this.f4586t = editText;
        if (getChildCount() == 0) {
            addView(this.f4586t, new FrameLayout.LayoutParams(-1, -1));
        } else {
            Log.e("COUIHintAnimationLayout", "setSearchEditText() can only be executed once");
        }
    }

    public void setTextSize(int i9) {
        TextView textView = this.d;
        if (textView == null || this.f4577e == null) {
            return;
        }
        float f3 = i9;
        textView.setTextSize(0, f3);
        this.f4577e.setTextSize(0, f3);
    }

    public COUIHintAnimationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4576b = 0;
        this.f4588v = false;
        this.f4589w = false;
        this.x = false;
        this.f4590y = -1;
        this.f4591z = 0;
        this.f4587u = context.getResources().getDimensionPixelSize(R$dimen.coui_search_bar_animation_translate_extra);
    }
}
