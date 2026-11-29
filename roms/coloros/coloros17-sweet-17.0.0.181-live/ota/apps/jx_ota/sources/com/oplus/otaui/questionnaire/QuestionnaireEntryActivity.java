package com.oplus.otaui.questionnaire;

import a2.a0;
import a8.e;
import android.app.ComponentCaller;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.window.area.c;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.R;
import com.oplus.otaui.activity.BaseActivity;
import e9.a;
import hd.g;
import ic.i;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import n8.h;
import n8.l;
import od.b;

/* JADX INFO: loaded from: classes2.dex */
public class QuestionnaireEntryActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Pattern f8293f0 = Pattern.compile("^1[3-9]\\d{9}$");
    public COUIToolbar G;
    public COUICheckBox H;
    public COUITextView I;
    public QuestionnaireEntryActivity J;
    public COUIButton K;
    public ScreenUtil$ScreenType L;
    public RelativeLayout M;
    public RelativeLayout N;
    public RelativeLayout O;
    public RelativeLayout P;
    public RelativeLayout Q;
    public RadioButton R;
    public RadioButton S;
    public RadioButton T;
    public RadioButton U;
    public RadioButton V;
    public COUICardMultiInputView W;
    public COUIEditText X;
    public TextView Y;
    public TextView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public LinearLayout f8294a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public LinearLayout f8295b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public LinearLayout f8296c0;
    public RelativeLayout d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f8297e0;

    public static void s0(View view, int i9) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = i9;
            layoutParams2.gravity = 1;
            view.setLayoutParams(layoutParams2);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams3.width = i9;
            layoutParams3.gravity = 1;
            view.setLayoutParams(layoutParams3);
        }
        view.requestLayout();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.R.setChecked(false);
        this.S.setChecked(false);
        this.T.setChecked(false);
        this.U.setChecked(false);
        this.V.setChecked(false);
        if (view.getId() == R.id.rl_impression_5) {
            this.R.setChecked(true);
            this.f8297e0 = 5;
        } else if (view.getId() == R.id.rl_impression_4) {
            this.S.setChecked(true);
            this.f8297e0 = 4;
        } else if (view.getId() == R.id.rl_impression_3) {
            this.T.setChecked(true);
            this.f8297e0 = 3;
        } else if (view.getId() == R.id.rl_impression_2) {
            this.U.setChecked(true);
            this.f8297e0 = 2;
        } else if (view.getId() == R.id.rl_impression_1) {
            this.V.setChecked(true);
            this.f8297e0 = 1;
        }
        u0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i9 = Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zL = h.L(this);
        boolean zJ = h.J();
        boolean z10 = this.F;
        boolean zO = h.O();
        this.L = a.C(this);
        l.c("QuestionnaireEntryActivity", "onConfigurationChanged, isFlip:" + zJ + ", folderState:" + i9 + ", isFoldedChange:" + z10 + ", isFolded:" + zL + ", isTableDevice:" + zO + ", mScreenType:" + this.L);
        v0();
        if (zJ) {
            l.c("QuestionnaireEntryActivity", "flip device, do not answer onConfigurationChanged");
            return;
        }
        if (i9 == -1 && !zO) {
            l.c("QuestionnaireEntryActivity", "device is not foldable, do not answer onConfigurationChanged");
        } else if (z10 || i9 == 1 || zO) {
            r0(this.L);
        } else {
            l.c("QuestionnaireEntryActivity", "no foldedChange, do not answer onConfigurationChanged");
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SpannableString spannableString;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f8297e0 = bundle.getInt("impression_score", 0);
        }
        setContentView(R.layout.activity_questionnaire_entry);
        a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.ver_toolbar);
        this.G = cOUIToolbar;
        cOUIToolbar.setTitle("");
        this.G.setBackgroundColor(e.v(R.color.new_background_color, this));
        this.G.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        this.G.setNavigationIcon(R.drawable.select_qustion_close);
        m0(this.G);
        this.G.setNavigationOnClickListener(new a0(this, 19));
        ((AppBarLayout) findViewById(R.id.ver_oplusAppBarLayout)).setBackground(null);
        this.J = this;
        g gVarJ = g.j(this);
        gVarJ.getClass();
        l.c("NotificationHelper", "cancel the Ota Questionnaire Notification");
        ((NotificationManager) gVarJ.f9669i).cancel(1987924);
        this.d0 = (RelativeLayout) findViewById(R.id.root);
        this.H = (COUICheckBox) findViewById(R.id.checkbox_policy);
        this.I = (COUITextView) findViewById(R.id.tv_privacy_agreement);
        this.K = (COUIButton) findViewById(R.id.couibutton_participate);
        this.f8296c0 = (LinearLayout) findViewById(R.id.ll_questionnaire_bottom_checkbox);
        this.M = (RelativeLayout) findViewById(R.id.rl_impression_5);
        this.N = (RelativeLayout) findViewById(R.id.rl_impression_4);
        this.O = (RelativeLayout) findViewById(R.id.rl_impression_3);
        this.P = (RelativeLayout) findViewById(R.id.rl_impression_2);
        this.Q = (RelativeLayout) findViewById(R.id.rl_impression_1);
        this.R = (RadioButton) findViewById(R.id.cb_impression_5);
        this.S = (RadioButton) findViewById(R.id.cb_impression_4);
        this.T = (RadioButton) findViewById(R.id.cb_impression_3);
        this.U = (RadioButton) findViewById(R.id.cb_impression_2);
        this.V = (RadioButton) findViewById(R.id.cb_impression_1);
        this.M.setOnClickListener(this);
        this.N.setOnClickListener(this);
        this.O.setOnClickListener(this);
        this.P.setOnClickListener(this);
        this.Q.setOnClickListener(this);
        this.f8294a0 = (LinearLayout) findViewById(R.id.ll_phone);
        if (h.I()) {
            this.f8294a0.setVisibility(8);
        }
        this.W = (COUICardMultiInputView) findViewById(R.id.et_feedback_content);
        COUIEditText cOUIEditText = (COUIEditText) findViewById(R.id.et_phone_content);
        this.X = cOUIEditText;
        if (cOUIEditText != null) {
            cOUIEditText.setHint(getString(R.string.questionnaire_flow_up_return_visit));
        }
        this.Y = (TextView) findViewById(R.id.tv_questionnaire_os_version);
        this.Z = (TextView) findViewById(R.id.tv_phone_error_message);
        this.f8295b0 = (LinearLayout) findViewById(R.id.ll_check);
        this.Y.setText(dc.a.e(String.format(getString(R.string.questionnaire_os), n8.g.m0()), " | ", String.format("Android %S", Build.VERSION.RELEASE)));
        this.X.addTextChangedListener(new a2.h(this, 9));
        this.H.setOnStateChangeListener(new ra.a(this));
        RelativeLayout relativeLayout = this.d0;
        c cVar = new c(this, 13);
        WeakHashMap weakHashMap = t0.f1408a;
        k0.u(relativeLayout, cVar);
        QuestionnaireEntryActivity questionnaireEntryActivity = this.J;
        String string = questionnaireEntryActivity.getString(R.string.questionnaire_check_box_notice);
        String string2 = this.J.getString(R.string.questionnaire_policy);
        String str = String.format(string, string2);
        int iIndexOf = str.indexOf(string2);
        int length = string2.length();
        if (TextUtils.isEmpty(str) || iIndexOf >= str.length()) {
            spannableString = new SpannableString(str);
        } else {
            spannableString = new SpannableString(str);
            int length2 = length + iIndexOf;
            if (length2 > str.length()) {
                length2 = str.length();
            }
            spannableString.setSpan(new ForegroundColorSpan(this.J.getResources().getColor(R.color.spannable_string_color, null)), 0, iIndexOf, 33);
            spannableString.setSpan(new od.a(this, questionnaireEntryActivity), iIndexOf, length2, 33);
        }
        this.I.setText(spannableString);
        this.I.setMovementMethod(LinkMovementMethod.getInstance());
        OplusTrack.getInstance("2002").onCommon(this, "ota_report", "start_questionnaire", null);
        this.L = a.C(this);
        v0();
        r0(this.L);
    }

    public final void onNewIntent(Intent intent, ComponentCaller componentCaller) {
        super.onNewIntent(intent, componentCaller);
        g gVarJ = g.j(this.J);
        gVarJ.getClass();
        l.c("NotificationHelper", "cancel the Ota Questionnaire Notification");
        ((NotificationManager) gVarJ.f9669i).cancel(1987924);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        u0();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("impression_score", this.f8297e0);
    }

    public void participateNow(View view) {
        String strO = "";
        String string = f8293f0.matcher(this.X.getText().toString()).matches() ? this.X.getText().toString() : "";
        String string2 = TextUtils.isEmpty(this.W.getEditText().getText().toString()) ? "" : this.W.getEditText().getText().toString();
        int i9 = this.f8297e0;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("impression_score", String.valueOf(i9));
        if (!TextUtils.isEmpty(string2) && !Objects.equals(string2, "")) {
            arrayMap.put("feedback_content", string2);
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                strO = e.o(string);
            } catch (Exception e3) {
                dc.a.o(e3, new StringBuilder("Encryption error: "), "DcsUtil");
            }
            arrayMap.put("phone_number", strO);
        }
        arrayMap.put("delay_day", String.valueOf(i.f9941f.e(7, "questionnaire_delay_days")));
        OplusTrack.getInstance("2002").onCommon(this, "ota_report", "questionnaire_feedback", arrayMap);
        finish();
    }

    public final void r0(ScreenUtil$ScreenType screenUtil$ScreenType) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.normal_layout_width);
        int i9 = b.f12052a[screenUtil$ScreenType.ordinal()];
        if (i9 == 1) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.normal_layout_width);
        } else if (i9 == 2) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.medium_layout_width);
        } else if (i9 == 3) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.folding_layout_width);
        }
        this.K.setWidth(dimensionPixelSize);
        this.K.requestLayout();
    }

    public final void t0(int i9) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f8296c0.getLayoutParams();
        layoutParams.addRule(10, 0);
        layoutParams.addRule(15, 0);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = i9;
        this.f8296c0.setLayoutParams(layoutParams);
        this.f8296c0.requestLayout();
    }

    public final void u0() {
        this.K.setEnabled(this.f8297e0 != 0 && this.Z.getVisibility() == 4 && this.H.isChecked());
    }

    public final void v0() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_questionnaire);
        if (ScreenUtil$ScreenType.SMALL == a.C(getBaseContext())) {
            s0(this.f8295b0, -1);
            s0(linearLayout, -1);
        } else {
            int iE = n8.g.E(getBaseContext(), a.E(getBaseContext()));
            s0(linearLayout, iE);
            s0(this.f8295b0, iE);
        }
    }
}
