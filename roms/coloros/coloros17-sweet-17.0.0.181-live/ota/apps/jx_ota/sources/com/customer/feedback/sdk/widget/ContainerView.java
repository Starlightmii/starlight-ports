package com.customer.feedback.sdk.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.core.view.z;
import c2.b;
import com.coui.appcompat.poplist.w;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import e9.a;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ContainerView extends RelativeLayout {
    public RelativeLayout feedbacka;
    public RelativeLayout feedbackb;
    public TextView feedbackc;
    public TextView feedbackd;

    /* JADX INFO: renamed from: feedbacke, reason: collision with root package name */
    public ProgressBar f4911feedbacke;

    /* JADX INFO: renamed from: feedbackf, reason: collision with root package name */
    public TextView f4912feedbackf;
    public int feedbackg;

    /* JADX INFO: renamed from: feedbackh, reason: collision with root package name */
    public WebView f4913feedbackh;
    public ImageView feedbacki;
    public View feedbackj;
    public TextView feedbackk;
    public ImageView feedbackl;
    public View.OnClickListener feedbackm;
    public final int feedbackn;
    public final int feedbacko;
    public boolean feedbackp;
    public boolean feedbackq;
    public View feedbackr;

    public ContainerView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean feedbacka(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setContainerBackground(boolean z10) {
        int i9 = this.feedbackg;
        if (i9 == 0) {
            if (z10) {
                setBackgroundColor(this.feedbackn);
                return;
            } else {
                setBackgroundColor(this.feedbacko);
                return;
            }
        }
        if (i9 != 1) {
            if (i9 != 2) {
                LogUtil.d("ContainerView", "set by page self");
                return;
            } else if (z10) {
                setBackgroundColor(-16777216);
                return;
            } else {
                setBackgroundColor(-1);
                return;
            }
        }
        WebView webView = this.f4913feedbackh;
        if (webView == null) {
            return;
        }
        if (z10) {
            webView.setBackgroundColor(this.feedbackn);
        } else {
            webView.setBackgroundColor(this.feedbacko);
        }
    }

    public final void feedbackb(boolean z10) {
        if (!z10) {
            this.feedbackj.setVisibility(8);
            setPadding(getPaddingStart(), a.t(getContext()), getPaddingEnd(), getPaddingBottom());
        } else {
            this.feedbackj.setVisibility(0);
            setPadding(getPaddingStart(), 0, getPaddingEnd(), getPaddingBottom());
            this.feedbackj.setPadding(0, a.t(getContext()), 0, 0);
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void feedbackc(boolean z10) {
        boolean zB = kf.a.b(getContext());
        if (z10) {
            Drawable drawable = getContext().getDrawable(R.drawable.fb_anim_dark);
            Rect bounds = this.f4911feedbacke.getIndeterminateDrawable().getBounds();
            this.f4911feedbacke.setIndeterminateDrawable(drawable);
            this.f4911feedbacke.getIndeterminateDrawable().setBounds(bounds);
            TextView textView = this.f4912feedbackf;
            Resources resources = getResources();
            int i9 = R.color.feedback_text_secondary_color_dark;
            textView.setTextColor(resources.getColor(i9));
            this.feedbacka.setBackgroundColor(this.feedbackn);
            Drawable drawable2 = getContext().getDrawable(R.drawable.fb_no_network_night);
            LogUtil.d("ContainerView", "noNetworkAnim()");
            ImageView imageView = this.feedbacki;
            if (imageView != null) {
                if (drawable2 == null) {
                    imageView.setImageDrawable(getContext().getDrawable(R.drawable.fb_no_network_light));
                } else {
                    imageView.setImageDrawable(drawable2);
                    Object drawable3 = this.feedbacki.getDrawable();
                    if (drawable3 instanceof Animatable) {
                        ((Animatable) drawable3).start();
                    }
                }
            }
            this.feedbackb.setBackgroundColor(this.feedbackn);
            TextView textView2 = this.feedbackc;
            Resources resources2 = getResources();
            int i10 = R.color.feedback_text_primary_color_dark;
            textView2.setTextColor(resources2.getColor(i10));
            this.feedbackd.setTextColor(getResources().getColor(i9));
            this.feedbackl.setImageResource(zB ? R.drawable.fb_night_ic_back_new : R.drawable.fb_night_ic_back);
            this.feedbackj.setBackgroundColor(this.feedbackn);
            this.feedbackk.setTextColor(getResources().getColor(i10));
        } else {
            Drawable drawable4 = getContext().getDrawable(R.drawable.fb_anim);
            Rect bounds2 = this.f4911feedbacke.getIndeterminateDrawable().getBounds();
            this.f4911feedbacke.setIndeterminateDrawable(drawable4);
            this.f4911feedbacke.getIndeterminateDrawable().setBounds(bounds2);
            TextView textView3 = this.f4912feedbackf;
            Resources resources3 = getResources();
            int i11 = R.color.feedback_text_secondary_color_light;
            textView3.setTextColor(resources3.getColor(i11));
            this.feedbacka.setBackgroundColor(this.feedbacko);
            Context context = getContext();
            int i12 = R.drawable.fb_no_network_light;
            Drawable drawable5 = context.getDrawable(i12);
            LogUtil.d("ContainerView", "noNetworkAnim()");
            ImageView imageView2 = this.feedbacki;
            if (imageView2 != null) {
                if (drawable5 == null) {
                    imageView2.setImageDrawable(getContext().getDrawable(i12));
                } else {
                    imageView2.setImageDrawable(drawable5);
                    Object drawable6 = this.feedbacki.getDrawable();
                    if (drawable6 instanceof Animatable) {
                        ((Animatable) drawable6).start();
                    }
                }
            }
            this.feedbackb.setBackgroundColor(this.feedbacko);
            TextView textView4 = this.feedbackc;
            Resources resources4 = getResources();
            int i13 = R.color.feedback_text_primary_color_light;
            textView4.setTextColor(resources4.getColor(i13));
            this.feedbackd.setTextColor(getResources().getColor(i11));
            this.feedbackl.setImageResource(zB ? R.drawable.fb_light_ic_back_new : R.drawable.fb_light_ic_back);
            this.feedbackj.setBackgroundColor(this.feedbacko);
            this.feedbackk.setTextColor(getResources().getColor(i13));
        }
        this.feedbackp = z10;
        setContainerBackground(z10);
    }

    @SuppressLint({"ScreencaptureDetector"})
    public WebView getContentView() {
        return this.f4913feedbackh;
    }

    public int getCurrentShowViewType() {
        return this.feedbackg;
    }

    public void setBackClick(View.OnClickListener onClickListener) {
        this.feedbackm = onClickListener;
    }

    public void setNavigationBarBackground(int i9) {
        if (this.feedbackr != null) {
            LogUtil.i("ContainerView", "setNavigationBarBackground = " + i9);
            this.feedbackr.setBackgroundColor(i9);
        }
    }

    public void setNavigationBarViewHeight(int i9) {
        if (this.feedbackr != null) {
            LogUtil.i("ContainerView", "setNavigationBarViewHeight = " + i9);
            ViewGroup.LayoutParams layoutParams = this.feedbackr.getLayoutParams();
            layoutParams.height = i9;
            this.feedbackr.setLayoutParams(layoutParams);
        }
    }

    public void setReloadListener(View.OnClickListener onClickListener) {
        this.feedbackb.setOnClickListener(onClickListener);
    }

    public void setTitle(String str) {
        this.feedbackk.setText(str);
    }

    public ContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void feedbacka() {
        Context context = getContext();
        Context context2 = feedbacka.feedbacku;
        if (context2 != null) {
            this.f4913feedbackh = new WebView(context2);
        } else {
            this.f4913feedbackh = new WebView(context);
        }
        setBackgroundColor(0);
        setClickable(true);
        this.f4913feedbackh.setBackgroundColor(0);
        feedbacka(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, 0);
        layoutParams.addRule(12);
        View view = new View(context);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        view.setLayoutParams(layoutParams);
        this.feedbackr = view;
        addView(view);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(3, R.id.feedback_main_title);
        layoutParams2.addRule(2, this.feedbackr.getId());
        addView(this.f4913feedbackh, 0, layoutParams2);
        addView(View.inflate(context, R.layout.feedback_error_view, null), 0, layoutParams2);
        View viewInflate = View.inflate(context, R.layout.feedback_loading_view, null);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(2, this.feedbackr.getId());
        addView(viewInflate, 0, layoutParams3);
        this.feedbackb = (RelativeLayout) findViewById(R.id.error_rl);
        this.feedbackc = (TextView) findViewById(R.id.tv_hint);
        this.feedbackd = (TextView) findViewById(R.id.tv_hint1);
        this.feedbacka = (RelativeLayout) findViewById(R.id.rl_loading);
        this.f4911feedbacke = (ProgressBar) findViewById(R.id.pb_loading);
        this.f4912feedbackf = (TextView) findViewById(R.id.tv_loading);
        this.feedbacki = (ImageView) findViewById(R.id.iv_no_network);
        WebView webView = this.f4913feedbackh;
        z zVar = new z(11);
        WeakHashMap weakHashMap = t0.f1408a;
        k0.u(webView, zVar);
    }

    public ContainerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.feedbackg = 0;
        this.feedbackn = feedbacka.feedbackb();
        this.feedbacko = getContext().getResources().getColor(R.color.feedback_background_color);
        this.feedbackp = false;
        this.feedbackq = true;
        feedbacka();
    }

    public final void feedbacka(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.feedback_main_title, (ViewGroup) this, false);
        this.feedbackj = viewInflate;
        viewInflate.findViewById(R.id.iv_main_back_container).setOnClickListener(new b(this, 3));
        this.feedbackl = (ImageView) this.feedbackj.findViewById(R.id.iv_main_back);
        this.feedbackk = (TextView) this.feedbackj.findViewById(R.id.tv_main_title);
        feedbackb(false);
        this.feedbackj.setOnTouchListener(new w(2));
        addView(this.feedbackj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void feedbacka(View view) {
        View.OnClickListener onClickListener = this.feedbackm;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public final void feedbacka(boolean z10) {
        if (z10) {
            this.feedbacka.setVisibility(0);
            setPadding(getPaddingStart(), 0, getPaddingEnd(), getPaddingBottom());
            this.feedbacka.setPadding(0, a.t(getContext()), 0, a.r(getContext()));
        } else {
            this.feedbacka.setVisibility(8);
            setPadding(getPaddingStart(), a.t(getContext()), getPaddingEnd(), getPaddingBottom());
        }
    }

    public final void feedbacka(int i9) {
        LogUtil.d("ContainerView", "switchView:" + i9);
        this.feedbackg = i9;
        setContainerBackground(this.feedbackp);
        if (i9 == 0) {
            feedbackb(false);
            this.f4913feedbackh.setVisibility(8);
            this.feedbackb.setVisibility(8);
            feedbacka(true);
            this.f4912feedbackf.setText(getResources().getString(R.string.fb_start_loading));
            return;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                return;
            }
            this.feedbackb.setVisibility(0);
            this.f4913feedbackh.setVisibility(8);
            feedbacka(false);
            feedbackb(true);
            setTitle(getResources().getString(R.string.feedback_app_name));
            this.feedbackc.setText(getResources().getString(R.string.no_network_connect_str));
            this.feedbackd.setText(getResources().getString(R.string.check_network_settings));
            return;
        }
        this.feedbackb.setVisibility(8);
        feedbacka(false);
        if (this.feedbackj.getVisibility() == 0) {
            setPadding(getPaddingStart(), 0, getPaddingEnd(), getPaddingBottom());
            this.feedbackj.setBackground(getBackground());
        } else {
            setPadding(getPaddingStart(), this.feedbackq ? a.t(getContext()) : 0, getPaddingEnd(), getPaddingBottom());
        }
        if (this.f4913feedbackh.getVisibility() != 0) {
            this.f4913feedbackh.setVisibility(0);
        }
    }
}
