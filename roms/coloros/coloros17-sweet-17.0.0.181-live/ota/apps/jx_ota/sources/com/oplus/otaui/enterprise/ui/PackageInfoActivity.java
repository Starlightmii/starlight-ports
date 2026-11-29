package com.oplus.otaui.enterprise.ui;

import a2.d0;
import a8.e;
import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.ota.R;
import com.oplus.ota.enterprise.db.EnterpriseContentProvider;
import com.oplus.otaui.view.EnterprisePackageInfoListView;
import e9.a;
import java.util.ArrayList;
import java.util.Calendar;
import ld.g;
import n8.l;
import rd.c;

/* JADX INFO: loaded from: classes2.dex */
public class PackageInfoActivity extends EnterpriseBaseActivity {
    public static final ArrayList O = new ArrayList();
    public final String G = "PackageInfoActivity";
    public AppBarLayout H;
    public COUIToolbar I;
    public PackageInfoActivity J;
    public CheckBox K;
    public Button L;
    public Button M;
    public EnterprisePackageInfoListView N;

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.enterprise_packageinfo_activity);
        this.J = this;
        this.K = (CheckBox) findViewById(R.id.agree);
        this.L = (Button) findViewById(R.id.legal_info);
        this.M = (Button) findViewById(R.id.confirm);
        this.N = (EnterprisePackageInfoListView) findViewById(R.id.enterprise_info_list_view);
        a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        this.I = cOUIToolbar;
        cOUIToolbar.setNavigationIcon(R.drawable.coui_back_arrow);
        this.I.setNavigationOnClickListener(new g(this, 2));
        this.I.setBackgroundColor(e.v(R.color.new_background_color, this.J));
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.colorAppBarLayout);
        this.H = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = n8.g.C0(this);
        int i9 = 0;
        this.H.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        ArrayList arrayList = O;
        arrayList.clear();
        String string = getString(R.string.open_platform_version_id);
        Cursor cursorQuery = this.J.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        String string2 = "";
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    string2 = cursorQuery.getString(cursorQuery.getColumnIndex(BRPluginConfig.VERSION));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        dc.a.p("getVersionId = ", string2, "EnterpriseDBUtil");
        arrayList.add(new String[]{string, string2});
        String string3 = getString(R.string.open_platform_build_time);
        Cursor cursorQuery2 = this.J.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        long j2 = 0;
        if (cursorQuery2 != null) {
            while (cursorQuery2.moveToNext()) {
                try {
                    j2 = cursorQuery2.getLong(cursorQuery2.getColumnIndex("createTime"));
                } catch (Throwable th2) {
                    cursorQuery2.close();
                    throw th2;
                }
            }
        }
        if (cursorQuery2 != null) {
            cursorQuery2.close();
        }
        l.c("EnterpriseDBUtil", "getCreateTime = " + j2);
        long j3 = Long.parseLong("" + j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j3);
        arrayList.add(new String[]{string3, n8.g.I('-', calendar)});
        String string4 = getString(R.string.open_platform_package_size_os16);
        PackageInfoActivity packageInfoActivity = this.J;
        arrayList.add(new String[]{string4, n8.g.Y(packageInfoActivity, oc.a.f(packageInfoActivity))});
        String string5 = getString(R.string.open_platform_can_cancle_custom);
        Cursor cursorQuery3 = this.J.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        if (cursorQuery3 != null) {
            while (cursorQuery3.moveToNext()) {
                try {
                    i9 = cursorQuery3.getInt(cursorQuery3.getColumnIndex("rollbackAble"));
                } catch (Throwable th3) {
                    cursorQuery3.close();
                    throw th3;
                }
            }
        }
        if (cursorQuery3 != null) {
            cursorQuery3.close();
        }
        dc.a.m(i9, "getRollbackAble = ", "EnterpriseDBUtil");
        arrayList.add(new String[]{string5, getString(i9 == 1 ? R.string.open_platform_yes : R.string.open_platform_no)});
        arrayList.add(new String[]{getString(R.string.open_platform_update_info), getString(R.string.device_open_platform_update_step_desp_one_os16) + "\n" + getString(R.string.open_platform_update_step_desp_two_os16)});
        this.N.setLayoutManager(new LinearLayoutManager(1));
        c cVar = new c();
        cVar.f12804a = arrayList;
        cVar.notifyDataSetChanged();
        this.N.setAdapter(cVar);
        this.L.setText(getString(R.string.device_open_platform_agree_agreement));
        this.L.setOnClickListener(new g(this, 0));
        this.K.setOnCheckedChangeListener(new d0(this, 7));
        this.M.setOnClickListener(new g(this, 1));
        if (a.D(this.J) >= 600) {
            try {
                this.M.getLayoutParams().width = (int) this.J.getResources().getDimension(R.dimen.folding_mode_button_width);
                this.M.requestLayout();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        l.d(this.G, "onDestroy");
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
        a.a.I(this.J, false, "page_enterprise_packageinfo");
    }
}
