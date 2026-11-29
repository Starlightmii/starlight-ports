package jf;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.window.embedding.ActivityEmbeddingController;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f10539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f10540b;
    public c c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f10541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f10542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f10543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f10544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f10545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FeedbackActivity f10546j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OnBackInvokedCallback f10547p;

    public e(FeedbackActivity feedbackActivity) {
        super(feedbackActivity);
        this.f10546j = feedbackActivity;
    }

    public static void a(TextView textView, int i9) {
        if (textView == null) {
            LogUtil.w("FeedbackDialog", "setGradientDrawableBackgroundColor: view is null");
            return;
        }
        Drawable background = textView.getBackground();
        if (background == null) {
            LogUtil.w("FeedbackDialog", "setGradientDrawableBackgroundColor: background is null");
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i9);
        } else {
            LogUtil.w("FeedbackDialog", "setGradientDrawableBackgroundColor: expected GradientDrawable");
        }
    }

    public final void b(FeedbackActivity feedbackActivity, int i9) {
        LogUtil.d("FeedbackDialog", "adjustDialogStyle: screenWidthDp=" + i9);
        Window window = getWindow();
        if (window == null) {
            LogUtil.e("FeedbackDialog", "adjustDialogStyle: dialogWindow is null");
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (i9 >= 640) {
            Context context = getContext();
            attributes.width = context != null ? (int) ((context.getResources().getDisplayMetrics().density * 392.0f) + 0.5f) : 0;
        } else if (i9 > 0) {
            Context context2 = getContext();
            attributes.width = context2 != null ? (int) ((i9 * context2.getResources().getDisplayMetrics().density) + 0.5f) : 0;
        } else {
            attributes.width = -1;
        }
        attributes.y = (-e9.a.t(feedbackActivity)) / 2;
        window.setAttributes(attributes);
        window.setDimAmount(0.2f);
        LogUtil.d("FeedbackDialog", "adjustDialogStyle: dialogWidth=" + attributes.width + ", y=" + attributes.y);
    }

    public final void c(boolean z10) {
        int color;
        Resources resources = this.f10546j.getResources();
        int color2 = resources.getColor(R.color.feedback_text_primary_color_dark);
        int color3 = resources.getColor(R.color.feedback_text_primary_color_light);
        int color4 = resources.getColor(R.color.feedback_text_secondary_color_dark);
        int color5 = resources.getColor(R.color.feedback_text_secondary_color_light);
        CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        if (!e9.a.u() || feedbacka.f4902a == -1) {
            LogUtil.d("FeedbackHelper", "in LightMode, use themeColor: " + feedbacka.feedbackz);
            color = feedbacka.feedbackz;
        } else {
            LogUtil.d("FeedbackHelper", "in NightMode, use DarkThemeColor: " + feedbacka.f4902a);
            color = feedbacka.f4902a;
        }
        if (color == -1) {
            color = resources.getColor(R.color.theme_color_default);
        }
        a(this.f10545i, color);
        if (z10) {
            LinearLayout linearLayout = this.f10541e;
            Drawable drawable = getContext().getDrawable(R.drawable.fb_dialog_builder_bg_night);
            Drawable background = linearLayout.getBackground();
            if (background != null && drawable != background) {
                try {
                    linearLayout.getBackground().setCallback(null);
                } catch (Exception unused) {
                    LogUtil.e("FbUtils", "FeedbackDialogFragment bg drawable Exception");
                }
            }
            linearLayout.setBackground(drawable);
            this.f10542f.setTextColor(color2);
            this.f10543g.setTextColor(color4);
            this.f10544h.setTextColor(color2);
            a(this.f10544h, resources.getColor(R.color.fb_dialog_negative_bg_color_night));
            return;
        }
        LinearLayout linearLayout2 = this.f10541e;
        Drawable drawable2 = getContext().getDrawable(R.drawable.fb_dialog_builder_bg_light);
        Drawable background2 = linearLayout2.getBackground();
        if (background2 != null && drawable2 != background2) {
            try {
                linearLayout2.getBackground().setCallback(null);
            } catch (Exception unused2) {
                LogUtil.e("FbUtils", "FeedbackDialogFragment bg drawable Exception");
            }
        }
        linearLayout2.setBackground(drawable2);
        this.f10542f.setTextColor(color3);
        this.f10543g.setTextColor(color5);
        this.f10544h.setTextColor(color3);
        a(this.f10544h, resources.getColor(R.color.fb_dialog_negative_bg_color_light));
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        LogUtil.d("FeedbackDialog", "onBackPressed");
        LogUtil.d("FeedbackDialog", "backEvent: listener=" + this.d);
        b bVar = this.d;
        if (bVar != null) {
            bVar.feedbacka();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        boolean zA;
        super.onCreate(bundle);
        final int i9 = 1;
        requestWindowFeature(1);
        final int i10 = 0;
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.feedback_alert_dialog);
        this.f10541e = (LinearLayout) findViewById(R.id.rl_bg);
        Window window = getWindow();
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            zA = false;
        } else {
            try {
                zA = ActivityEmbeddingController.a(ownerActivity).f2468a.a(ownerActivity);
            } catch (Exception e3) {
                LogUtil.e("FbUtils", "isActivityEmbedded error: " + e3.getMessage(), e3);
                zA = false;
            }
        }
        LogUtil.d("FeedbackDialog", "isActivityEmbedded: " + zA);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            String str = kf.a.f10838a;
            FeedbackActivity feedbackActivity = this.f10546j;
            if (feedbackActivity == null) {
                window.setGravity(80);
                if (zA) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f10541e.getLayoutParams();
                    layoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.dialog_bottom_space);
                    this.f10541e.setLayoutParams(layoutParams);
                }
            } else {
                int i11 = feedbackActivity.getResources().getConfiguration().screenWidthDp;
                int i12 = feedbackActivity.getResources().getConfiguration().screenHeightDp;
                boolean z10 = i11 > 840 && i12 > 480;
                boolean z11 = i12 > 840 && i11 > 600;
                if (z10 || z11) {
                    window.setGravity(17);
                } else {
                    window.setGravity(80);
                    if (zA) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f10541e.getLayoutParams();
                        layoutParams2.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.dialog_bottom_space);
                        this.f10541e.setLayoutParams(layoutParams2);
                    }
                }
            }
            if (zA) {
                window.addFlags(512);
            }
        }
        this.f10542f = (TextView) findViewById(R.id.tv_title);
        this.f10543g = (TextView) findViewById(R.id.tv_content);
        this.f10544h = (TextView) findViewById(R.id.tv_negative);
        this.f10545i = (TextView) findViewById(R.id.tv_positive);
        Bundle bundle2 = this.f10539a;
        if (bundle2 != null) {
            String string = bundle2.getString("TITLE", "");
            if (TextUtils.isEmpty(string)) {
                this.f10542f.setVisibility(8);
            } else {
                this.f10542f.setVisibility(0);
                this.f10542f.setText(string);
            }
            String string2 = bundle2.getString("MESSAGE", "");
            if (TextUtils.isEmpty(string2)) {
                this.f10543g.setVisibility(8);
            } else {
                this.f10543g.setVisibility(0);
                this.f10543g.setText(string2);
            }
            String string3 = bundle2.getString("POSITIVE", "");
            if (TextUtils.isEmpty(string3)) {
                this.f10545i.setVisibility(8);
            } else {
                this.f10545i.setVisibility(0);
                this.f10545i.setText(string3);
            }
            String string4 = bundle2.getString("NEGATIVE", "");
            if (TextUtils.isEmpty(string4)) {
                this.f10544h.setVisibility(8);
            } else {
                this.f10544h.setVisibility(0);
                this.f10544h.setText(string4);
            }
        }
        if (this.f10544h.getVisibility() == 0 && this.c != null) {
            this.f10544h.setOnClickListener(new View.OnClickListener(this) { // from class: jf.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ e f10538b;

                {
                    this.f10538b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            e eVar = this.f10538b;
                            c cVar = eVar.c;
                            if (cVar != null) {
                                cVar.feedbacka();
                            }
                            eVar.dismiss();
                            break;
                        default:
                            e eVar2 = this.f10538b;
                            d dVar = eVar2.f10540b;
                            if (dVar != null) {
                                dVar.feedbacka();
                            }
                            eVar2.dismiss();
                            break;
                    }
                }
            });
        }
        if (this.f10545i.getVisibility() == 0 && this.f10540b != null) {
            this.f10545i.setOnClickListener(new View.OnClickListener(this) { // from class: jf.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ e f10538b;

                {
                    this.f10538b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i9) {
                        case 0:
                            e eVar = this.f10538b;
                            c cVar = eVar.c;
                            if (cVar != null) {
                                cVar.feedbacka();
                            }
                            eVar.dismiss();
                            break;
                        default:
                            e eVar2 = this.f10538b;
                            d dVar = eVar2.f10540b;
                            if (dVar != null) {
                                dVar.feedbacka();
                            }
                            eVar2.dismiss();
                            break;
                    }
                }
            });
        }
        setOnCancelListener(new ae.b(this));
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        LogUtil.d("FeedbackDialog", "onStart");
        if (this.f10547p == null) {
            this.f10547p = df.a.a(new androidx.view.b(this, 25));
        }
        df.a.b(getOnBackInvokedDispatcher(), 0, this.f10547p);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        LogUtil.d("FeedbackDialog", "onStop: mOnBackInvokedCallback=" + this.f10547p);
        if (this.f10547p != null) {
            df.a.c(getOnBackInvokedDispatcher(), this.f10547p);
        }
    }
}
