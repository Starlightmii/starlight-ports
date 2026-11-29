package com.oplus.otaui.enterprise.ui;

import a2.a0;
import a8.e;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.ota.R;
import e9.a;
import n8.g;

/* JADX INFO: loaded from: classes2.dex */
public class LegalActivity extends EnterpriseBaseActivity {
    public COUIToolbar G;
    public WebView H;
    public LegalActivity I;
    public AppBarLayout J;

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.enterprise_legal_activity);
        this.I = this;
        a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        this.G = cOUIToolbar;
        cOUIToolbar.setNavigationIcon(R.drawable.coui_back_arrow);
        this.G.setNavigationOnClickListener(new a0(this, 16));
        this.G.setTitle("");
        this.G.setBackgroundColor(e.v(R.color.new_background_color, this.I));
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.appBarLayout);
        this.J = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.J.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        WebView webView = (WebView) findViewById(R.id.webview);
        this.H = webView;
        webView.getSettings().setAllowContentAccess(false);
        this.H.getSettings().setAllowFileAccess(false);
        this.H.getSettings().setJavaScriptEnabled(false);
        this.H.setHorizontalScrollBarEnabled(false);
        this.H.setVerticalScrollBarEnabled(false);
        String strG = oc.a.g(this.I);
        if (strG.isEmpty()) {
            this.H.setVisibility(4);
            return;
        }
        try {
            this.H.loadUrl(strG);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.H.destroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        a.a.I(this.I, false, "page_enterprise_legal");
    }
}
