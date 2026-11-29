package com.oplus.otaui.activity;

import a2.a0;
import aa.e;
import android.app.FragmentTransaction;
import android.content.ContentResolver;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.view.b;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.ota.R;
import com.oplus.ota.opex.h;
import com.oplus.otaui.activity.fragment.opex.FragmentOpexLoading;
import dc.a;
import ic.f;
import java.text.DecimalFormat;
import jd.c0;
import jd.d0;
import jd.e0;
import jd.f0;
import jd.m;
import n8.g;
import n8.i;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OpexUpdateActivity extends BaseActivity {
    public static final /* synthetic */ int V = 0;
    public OpexUpdateActivity G;
    public COUIToolbar H;
    public AppBarLayout I;
    public RelativeLayout J;
    public View K;
    public View L;
    public TextView M;
    public TextView N;
    public COUIInstallLoadProgress O;
    public EffectiveAnimationView P;
    public FragmentOpexLoading Q;
    public m R;
    public h S;
    public Handler T;
    public final b U = new b(this, 24);

    public static void r0(OpexUpdateActivity opexUpdateActivity) {
        opexUpdateActivity.L.setVisibility(8);
        opexUpdateActivity.M.setVisibility(8);
        opexUpdateActivity.P.setVisibility(8);
        opexUpdateActivity.O.setVisibility(0);
        opexUpdateActivity.K.setVisibility(0);
        opexUpdateActivity.h(false);
        View viewFindViewById = opexUpdateActivity.findViewById(R.id.scroll_view_error);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = opexUpdateActivity.findViewById(R.id.scroll_content_container);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        View viewFindViewById3 = opexUpdateActivity.findViewById(R.id.fragment_place);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
    }

    public static float s0(JSONObject jSONObject) {
        try {
            return ((jSONObject.getLong("opexDownloadSize") * 1.0f) / jSONObject.getLong("opexTotalSize")) * 100.0f;
        } catch (Exception e3) {
            a.o(e3, new StringBuilder("getOpexDownloadPercent failed, error:"), "OpexUpdateActivity");
            return 0.0f;
        }
    }

    public static String t0(JSONObject jSONObject) {
        try {
            long j2 = jSONObject.getLong("opexTotalSize");
            return new DecimalFormat("0.0").format(j2 / 1048576.0f) + "MB";
        } catch (Exception e3) {
            a.o(e3, new StringBuilder("getOpexTotalSize failed, error:"), "OpexUpdateActivity");
            return "";
        }
    }

    public static String u0(JSONObject jSONObject) {
        try {
            return n8.h.w(f.f9938f.e(0, "local_opex_num") + jSONObject.getInt("opexNum"));
        } catch (Exception e3) {
            a.o(e3, new StringBuilder("getOpexVer failed, error:"), "OpexUpdateActivity");
            return "";
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        l.c("OpexUpdateActivity", "onOptionsItemSelected: action back");
        super.finish();
    }

    public final void h(boolean z10) {
        if (!z10) {
            Handler handler = this.T;
            if (handler != null) {
                handler.removeCallbacks(this.U);
            }
            FragmentOpexLoading fragmentOpexLoading = this.Q;
            if (fragmentOpexLoading != null && fragmentOpexLoading.isAdded()) {
                l.c("OpexUpdateActivity", "try to dismissFragment ....FragmentOpexLoading{}");
                FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentOpexLoading);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            View viewFindViewById = findViewById(R.id.fragment_place);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            }
            return;
        }
        if (isFinishing()) {
            Handler handler2 = this.T;
            if (handler2 != null) {
                handler2.removeCallbacks(this.U);
            }
            l.c("OpexUpdateActivity", "activity is finishing...");
            return;
        }
        View viewFindViewById2 = findViewById(R.id.fragment_place);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        FragmentOpexLoading fragmentOpexLoading2 = this.Q;
        if (fragmentOpexLoading2 != null && !fragmentOpexLoading2.isAdded()) {
            l.c("OpexUpdateActivity", "try to showFragment ....FragmentOpexLoading{}");
            FragmentTransaction fragmentTransactionBeginTransaction2 = getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.replace(R.id.fragment_place, fragmentOpexLoading2);
            fragmentTransactionBeginTransaction2.show(fragmentOpexLoading2);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
        Handler handler3 = this.T;
        if (handler3 != null) {
            handler3.postDelayed(this.U, 10000L);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y0(this.G);
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.opex_update_activity);
        this.G = this;
        TextView textView = (TextView) findViewById(R.id.info_nowifi);
        this.M = textView;
        textView.setVisibility(8);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(R.id.img);
        this.P = effectiveAnimationView;
        effectiveAnimationView.setVisibility(8);
        this.Q = new FragmentOpexLoading();
        this.T = new Handler(Looper.getMainLooper());
        this.K = findViewById(R.id.opex_has_update_layout);
        this.L = findViewById(R.id.opex_no_update_layout);
        this.O = (COUIInstallLoadProgress) findViewById(R.id.opex_install_progress);
        this.N = (TextView) findViewById(R.id.opex_version_info);
        m mVar = new m(this, new Handler(), 2);
        this.R = mVar;
        OpexUpdateActivity opexUpdateActivity = this.G;
        mVar.f10479b = opexUpdateActivity;
        ContentResolver contentResolver = opexUpdateActivity.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.System.getUriFor("DarkMode_BackgroundMaxL_System"), false, mVar);
        }
        if (h.f8058f == null) {
            synchronized (h.class) {
                try {
                    if (h.f8058f == null) {
                        h.f8058f = new h(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        h hVar = h.f8058f;
        this.S = hVar;
        hVar.f8061e = this;
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.O;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setOnClickListener(new e0(this, 0));
        }
        e9.a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.ver_toolbar);
        this.H = cOUIToolbar;
        cOUIToolbar.setTitle(R.string.opex_upgrade);
        this.H.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        this.H.setNavigationIcon(R.drawable.coui_back_arrow);
        this.H.setNavigationOnClickListener(new a0(this, 14));
        m0(this.H);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.ver_oplusAppBarLayout);
        this.I = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.I.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (viewFindViewById != null && getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        this.J = (RelativeLayout) findViewById(R.id.root);
        if (i.c(this.G)) {
            k0();
            this.J.post(new c0(this, 4));
            h(true);
        } else {
            v0();
        }
        y0(this.G);
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        l.c("OpexUpdateActivity", "onDestroy().");
        OpexUpdateActivity opexUpdateActivity = this.G;
        if (opexUpdateActivity != null) {
            opexUpdateActivity.getContentResolver().unregisterContentObserver(this.R);
        }
        h hVar = this.S;
        if (hVar != null && ((OpexUpdateActivity) hVar.f8061e) == this) {
            hVar.f8061e = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        l.c("OpexUpdateActivity", "onOptionsItemSelected: ");
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        this.S.getClass();
        f.f9938f.p("need_shut_down", true);
        super.onPause();
        l.c("OpexUpdateActivity", "onPause().");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        h hVar = this.S;
        hVar.getClass();
        h.c();
        f.f9938f.p("need_shut_down", false);
        hVar.d("listen_task", new wc.a((OpexUpdateActivity) hVar.c, (e) hVar.f8060b, 2));
        super.onResume();
    }

    public final void v0() {
        l.c("OpexUpdateActivity", "no available net!!!");
        this.M.setVisibility(0);
        this.M.setText(getString(R.string.no_network_connect_str));
        if (g.W0(this.G)) {
            l.c("OpexUpdateActivity", " isDarkMode : " + g.W0(this.G) + " , set imageView alpha");
            this.P.setAnimation(R.raw.no_connection_dark);
        } else {
            this.P.setAnimation(R.raw.no_connection);
        }
        this.P.d();
        this.P.setVisibility(0);
        View viewFindViewById = findViewById(R.id.scroll_view_error);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(R.id.scroll_content_container);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById3 = findViewById(R.id.fragment_place);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        View view = this.K;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.L;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        h(false);
    }

    public final void w0(JSONObject jSONObject) {
        String strU0 = u0(jSONObject);
        String strT0 = t0(jSONObject);
        this.T.post(new f0(this, s0(jSONObject), strU0, strT0, 0));
    }

    public final void x0() {
        ed.a.I(this.G, "226", "opex_manual_update");
        int iE = f.f9938f.e(0, "local_opex_num");
        if (iE <= 0) {
            this.T.post(new c0(this, 5));
        } else {
            this.T.post(new androidx.emoji2.text.h(this, iE, 8));
        }
    }

    public final void y0(OpexUpdateActivity opexUpdateActivity) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(opexUpdateActivity);
        ViewGroup.LayoutParams layoutParams3 = this.K.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = this.L.getLayoutParams();
        int i9 = d0.f10461a[screenUtil$ScreenTypeC.ordinal()];
        if (i9 == 1) {
            layoutParams3.width = g.E(opexUpdateActivity, 280);
            layoutParams4.width = g.E(opexUpdateActivity, 280);
            this.O.setTouchModeWidth(g.E(opexUpdateActivity, 296));
            this.K.setLayoutParams(layoutParams3);
            this.L.setLayoutParams(layoutParams4);
        } else if (i9 == 2) {
            layoutParams3.width = g.E(opexUpdateActivity, 486);
            layoutParams4.width = g.E(opexUpdateActivity, 486);
            this.O.setTouchModeWidth(g.E(opexUpdateActivity, 280));
            this.K.setLayoutParams(layoutParams3);
            this.L.setLayoutParams(layoutParams4);
        } else if (i9 != 3) {
            l.c("OpexUpdateActivity", "screen type not expect");
        } else {
            layoutParams3.width = g.E(opexUpdateActivity, 488);
            layoutParams4.width = g.E(opexUpdateActivity, 488);
            this.O.setTouchModeWidth(g.E(opexUpdateActivity, 344));
            this.K.setLayoutParams(layoutParams3);
            this.L.setLayoutParams(layoutParams4);
        }
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.O.getLayoutParams();
        layoutParams5.bottomMargin = g.E(opexUpdateActivity, g.d0(opexUpdateActivity) + 24);
        this.O.setLayoutParams(layoutParams5);
        if (!g.l1(this)) {
            int dimension = (int) opexUpdateActivity.getResources().getDimension(R.dimen.button_container_margin_bottom);
            View viewFindViewById = findViewById(R.id.bottom_button_container);
            if (viewFindViewById == null || (layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams()) == null) {
                return;
            }
            layoutParams.bottomMargin = dimension;
            viewFindViewById.setLayoutParams(layoutParams);
            return;
        }
        int dimension2 = (int) opexUpdateActivity.getResources().getDimension(R.dimen.button_container_side_padding);
        int dimension3 = (int) opexUpdateActivity.getResources().getDimension(R.dimen.button_container_multi_margin_bottom);
        View viewFindViewById2 = findViewById(R.id.bottom_button_container);
        if (viewFindViewById2 != null && (layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams()) != null) {
            layoutParams2.bottomMargin = dimension3;
            viewFindViewById2.setLayoutParams(layoutParams2);
        }
        WindowManager windowManager = (WindowManager) opexUpdateActivity.getSystemService("window");
        int iWidth = (windowManager != null ? windowManager.getCurrentWindowMetrics().getBounds().width() : 0) - (dimension2 * 2);
        if (iWidth > 0) {
            layoutParams3.width = iWidth;
            layoutParams4.width = iWidth;
            this.K.setLayoutParams(layoutParams3);
            this.L.setLayoutParams(layoutParams4);
            ViewGroup.LayoutParams layoutParams6 = this.O.getLayoutParams();
            layoutParams6.width = iWidth;
            this.O.setLayoutParams(layoutParams6);
            this.O.setMaxWidth(iWidth);
            this.O.setTouchModeWidth(iWidth);
            this.O.setMinimumWidth(0);
            this.O.setMinWidth(0);
            this.O.setMaxLines(2);
            this.O.setSingleLine(false);
            this.O.setEllipsize(TextUtils.TruncateAt.END);
        }
    }
}
