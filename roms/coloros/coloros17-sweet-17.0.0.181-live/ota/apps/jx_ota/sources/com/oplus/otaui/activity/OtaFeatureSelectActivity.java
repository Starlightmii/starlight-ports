package com.oplus.otaui.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.a;
import androidx.fragment.app.k0;
import androidx.view.b;
import com.oplus.ota.R;
import ic.f;
import kd.o;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class OtaFeatureSelectActivity extends BaseActivity {
    public o G;
    public OtaFeatureSelectActivity H = null;
    public long I = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l.c("OtaFeatureSelectActivity", "onConfigurationChanged");
        o oVar = this.G;
        if (oVar != null) {
            oVar.f0();
            o oVar2 = this.G;
            View view = oVar2.f10834j0;
            if (view != null) {
                view.post(new b(oVar2, 26));
            }
            this.G.e0();
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        l.c("OtaFeatureSelectActivity", "onCreate");
        super.onCreate(bundle);
        setContentView(R.layout.ota_feature_select_main);
        this.H = this;
        this.G = new o();
        k0 k0VarH0 = h0();
        k0VarH0.getClass();
        a aVar = new a(k0VarH0);
        aVar.g(R.id.main_content, this.G);
        aVar.d(false);
        if (g.B1()) {
            g.f2(this.H);
        }
        e9.a.c0(this);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        super.finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.I) / 1000;
        OtaFeatureSelectActivity otaFeatureSelectActivity = this.H;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("stay_time", String.valueOf(jCurrentTimeMillis));
        arrayMap.put("ota_status", String.valueOf(f.f9938f.e(-1, "update_state")));
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        dc.a.d(arrayMap, new StringBuilder("report quit setting page: "), "DcsUtil", "2002").onCommon(otaFeatureSelectActivity, "ota_report", "quit_setting_page", arrayMap);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.I = System.currentTimeMillis();
        OtaFeatureSelectActivity otaFeatureSelectActivity = this.H;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("ota_status", String.valueOf(f.f9938f.e(-1, "update_state")));
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        dc.a.d(arrayMap, new StringBuilder("report enter setting page: "), "DcsUtil", "2002").onCommon(otaFeatureSelectActivity, "ota_report", "enter_setting_page", arrayMap);
    }
}
