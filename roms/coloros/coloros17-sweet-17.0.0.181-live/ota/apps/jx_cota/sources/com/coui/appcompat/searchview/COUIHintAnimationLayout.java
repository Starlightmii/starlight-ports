package com.coui.appcompat.searchview;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.animation.Interpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$style;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class COUIHintAnimationLayout extends FrameLayout {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Interpolator f3776u = k0.a.b(0.3f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final x3.b f3777v = new x3.b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f3778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f5.a f3780c;
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f3781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f3782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f3784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnimatorSet f3785i;
    public ObjectAnimator j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObjectAnimator f3786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ObjectAnimator f3787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ObjectAnimator f3788m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public EditText f3789n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3794s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3795t;

    public COUIHintAnimationLayout(Context context) {
        this(context, null);
    }

    public static void b(COUIHintAnimationLayout cOUIHintAnimationLayout, String str) {
        if (cOUIHintAnimationLayout.f3782f == null) {
            return;
        }
        int i7 = cOUIHintAnimationLayout.f3795t + 1;
        cOUIHintAnimationLayout.f3795t = i7;
        int i10 = cOUIHintAnimationLayout.f3794s;
        if (i10 != -1 && i7 > i10) {
            cOUIHintAnimationLayout.c();
            return;
        }
        cOUIHintAnimationLayout.f3783g = str;
        int measuredHeight = ((cOUIHintAnimationLayout.getMeasuredHeight() - cOUIHintAnimationLayout.f3782f.getLineHeight()) / 2) + cOUIHintAnimationLayout.f3790o;
        if (cOUIHintAnimationLayout.f3784h == null || cOUIHintAnimationLayout.f3785i == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.f3782f, "translationY", 0.0f, -measuredHeight);
            cOUIHintAnimationLayout.j = objectAnimatorOfFloat;
            Interpolator interpolator = f3776u;
            objectAnimatorOfFloat.setInterpolator(interpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.f3782f, "alpha", 1.0f, 0.0f);
            cOUIHintAnimationLayout.f3786k = objectAnimatorOfFloat2;
            x3.b bVar = f3777v;
            objectAnimatorOfFloat2.setInterpolator(bVar);
            AnimatorSet animatorSet = new AnimatorSet();
            cOUIHintAnimationLayout.f3784h = animatorSet;
            animatorSet.playTogether(cOUIHintAnimationLayout.j, cOUIHintAnimationLayout.f3786k);
            cOUIHintAnimationLayout.f3784h.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.getNextHintTextView(), "translationY", measuredHeight, 0.0f);
            cOUIHintAnimationLayout.f3787l = objectAnimatorOfFloat3;
            objectAnimatorOfFloat3.setInterpolator(interpolator);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cOUIHintAnimationLayout.getNextHintTextView(), "alpha", 0.0f, 1.0f);
            cOUIHintAnimationLayout.f3788m = objectAnimatorOfFloat4;
            objectAnimatorOfFloat4.setInterpolator(bVar);
            AnimatorSet animatorSet2 = new AnimatorSet();
            cOUIHintAnimationLayout.f3785i = animatorSet2;
            animatorSet2.playTogether(cOUIHintAnimationLayout.f3787l, cOUIHintAnimationLayout.f3788m);
            cOUIHintAnimationLayout.f3785i.setDuration(250L);
            cOUIHintAnimationLayout.f3785i.addListener(new androidx.appcompat.widget.d(7, cOUIHintAnimationLayout));
        } else {
            cOUIHintAnimationLayout.j.setTarget(cOUIHintAnimationLayout.f3782f);
            cOUIHintAnimationLayout.f3786k.setTarget(cOUIHintAnimationLayout.f3782f);
            cOUIHintAnimationLayout.f3787l.setTarget(cOUIHintAnimationLayout.getNextHintTextView());
            cOUIHintAnimationLayout.f3788m.setTarget(cOUIHintAnimationLayout.getNextHintTextView());
        }
        cOUIHintAnimationLayout.postDelayed(new f5.a(cOUIHintAnimationLayout, 1), 150L);
        cOUIHintAnimationLayout.f3784h.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getNextHintTextView() {
        TextView textView = this.f3782f;
        TextView textView2 = this.d;
        return textView == textView2 ? this.f3781e : textView2;
    }

    public final void c() {
        ArrayList arrayList;
        AnimatorSet animatorSet;
        removeCallbacks(this.f3780c);
        if (!this.f3791p || (arrayList = this.f3778a) == null || arrayList.size() == 0) {
            Log.e("COUIHintAnimationLayout", "pauseHintsAnimation return");
            return;
        }
        AnimatorSet animatorSet2 = this.f3785i;
        if ((animatorSet2 != null && animatorSet2.isRunning()) || ((animatorSet = this.f3784h) != null && animatorSet.isRunning())) {
            this.f3793r = true;
            return;
        }
        this.d.setTranslationY(0.0f);
        this.d.setAlpha(1.0f);
        this.f3781e.setTranslationY(0.0f);
        this.f3781e.setAlpha(1.0f);
        this.f3791p = false;
        if (TextUtils.isEmpty(this.f3783g)) {
            this.d.setVisibility(8);
            this.f3781e.setVisibility(8);
        } else {
            this.f3782f.setText(this.f3783g);
            this.f3782f.setVisibility(0);
            getNextHintTextView().setVisibility(8);
        }
    }

    public TextView getCurrentHintTextView() {
        return this.f3782f;
    }

    public List<String> getHintStrings() {
        return this.f3778a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setHintsAnimation(this.f3778a);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (i7 == 0) {
            if (this.f3792q) {
                setHintsAnimation(this.f3778a);
                this.f3792q = false;
                return;
            }
            return;
        }
        if (this.f3791p) {
            c();
            this.f3792q = true;
        }
    }

    public void setCOUIHintAnimationChangeListener(f5.b bVar) {
    }

    public void setHintsAnimation(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f3789n == null) {
            if (!(getChildAt(0) instanceof EditText)) {
                Log.e("COUIHintAnimationLayout", "Before calling this method, you must ensure that there is an edittext object in the container:1, you can call setSearchEditText or add an edittext yourself, refer to COUISearchBar2, you can put an edittext object in xml ( Refer to coui_search_view_animated_support_layout)to use the related functions of this animation container");
                return;
            }
            this.f3789n = (EditText) getChildAt(0);
        }
        if (!TextUtils.isEmpty(this.f3789n.getText().toString())) {
            Log.e("COUIHintAnimationLayout", "Setting hints animation content is invalid when the searchEdittext has a value");
            return;
        }
        if (this.d == null && this.f3781e == null) {
            Context context = getContext();
            int i7 = R$style.Widget_COUI_EditText_SearchViewStyle_HintText;
            this.d = new TextView(new ContextThemeWrapper(context, i7), null);
            this.f3781e = new TextView(new ContextThemeWrapper(getContext(), i7), null);
            this.d.setImportantForAccessibility(2);
            this.f3781e.setImportantForAccessibility(2);
            TextView textView = this.d;
            int i10 = com.support.appcompat.R$style.couiTextAppearanceBodyL;
            textView.setTextAppearance(i10);
            this.f3781e.setTextAppearance(i10);
            TextView textView2 = this.d;
            Context context2 = getContext();
            int i11 = R$attr.couiColorLabelSecondary;
            textView2.setTextColor(x1.j.d(context2, i11));
            this.f3781e.setTextColor(x1.j.d(getContext(), i11));
            this.d.setId(R$id.coui_hint_text_view_first);
            this.f3781e.setId(R$id.coui_hint_text_view_then);
            addView(this.d);
            addView(this.f3781e);
        }
        if (this.f3780c == null) {
            this.f3778a = new ArrayList();
            this.f3780c = new f5.a(this, 0);
            this.f3789n.addTextChangedListener(new com.google.android.material.textfield.j(2, this));
        }
        if (!this.f3778a.equals(list)) {
            this.f3778a.clear();
            this.f3778a.addAll(list);
        }
        if (this.f3782f == null) {
            this.f3782f = this.d;
        }
        if (TextUtils.isEmpty(this.f3783g)) {
            this.f3783g = (String) this.f3778a.get(this.f3779b);
        }
        this.f3782f.setText(this.f3783g);
        this.f3782f.setVisibility(0);
        removeCallbacks(this.f3780c);
        this.f3789n.setHint("");
        postDelayed(this.f3780c, 3000L);
        this.f3791p = true;
    }

    public void setRepeatCount(int i7) {
        if (i7 <= 0) {
            Log.e("COUIHintAnimationLayout", "RepeatCount must be greater than zero");
        } else {
            this.f3794s = i7;
        }
    }

    public void setSearchEditText(EditText editText) {
        this.f3789n = editText;
        if (getChildCount() == 0) {
            addView(this.f3789n, new FrameLayout.LayoutParams(-1, -1));
        } else {
            Log.e("COUIHintAnimationLayout", "setSearchEditText() can only be executed once");
        }
    }

    public void setTextSize(int i7) {
        TextView textView = this.d;
        if (textView == null || this.f3781e == null) {
            return;
        }
        float f2 = i7;
        textView.setTextSize(0, f2);
        this.f3781e.setTextSize(0, f2);
    }

    public COUIHintAnimationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3779b = 0;
        this.f3791p = false;
        this.f3792q = false;
        this.f3793r = false;
        this.f3794s = -1;
        this.f3795t = 0;
        this.f3790o = context.getResources().getDimensionPixelSize(R$dimen.coui_search_bar_animation_translate_extra);
    }
}
