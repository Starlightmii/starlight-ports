package kd;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.v;
import androidx.preference.z;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.coui.appcompat.preference.s;
import com.coui.appcompat.preference.t;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.backup.sdk.common.utils.ModuleType;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.ota.R;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class o extends s implements androidx.preference.m {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Activity f10833i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f10834j0;

    @Override // androidx.fragment.app.u
    public final void E() {
        n8.l.c("OtaFeatureSelectActivity", "onDetach");
        this.J = true;
        this.f10833i0 = null;
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        this.J = true;
        d0();
    }

    @Override // com.coui.appcompat.preference.s, androidx.preference.r, androidx.fragment.app.u
    public final void M(View view, Bundle bundle) {
        super.M(view, bundle);
        View view2 = this.L;
        this.f10834j0 = view2;
        Toolbar toolbar = (Toolbar) view2.findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(R.drawable.coui_back_arrow);
        toolbar.setNavigationOnClickListener(new c2.b(this, 4));
        toolbar.setTitle(o(R.string.auto_update_settings));
        toolbar.setTitleTextColor(n().getColor(R.color.coui_toolbar_title_text_color));
        toolbar.setBackgroundColor(a8.e.v(R.color.new_background_color, this.f10833i0));
        AppBarLayout appBarLayout = (AppBarLayout) this.L.findViewById(R.id.app_barLayout);
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = n8.g.C0(i());
        appBarLayout.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = this.L.findViewById(R.id.divider_line);
        if (i().getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        f0();
        View view3 = this.f10834j0;
        if (view3 != null) {
            view3.post(new androidx.view.b(this, 26));
        }
        e0();
    }

    @Override // com.coui.appcompat.preference.s, androidx.preference.r
    public final void a0() {
        RecyclerView recyclerView;
        z zVar = this.Z;
        if (zVar == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        Context contextK = k();
        PreferenceScreen preferenceScreen = this.Z.f1973g;
        zVar.f1971e = true;
        v vVar = new v(contextK, zVar);
        XmlResourceParser xml = contextK.getResources().getXml(R.xml.ota_feature_select_preferences);
        try {
            PreferenceGroup preferenceGroupC = vVar.c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupC;
            preferenceScreen2.q(zVar);
            SharedPreferences.Editor editor = zVar.d;
            if (editor != null) {
                editor.apply();
            }
            zVar.f1971e = false;
            z zVar2 = this.Z;
            PreferenceScreen preferenceScreen3 = zVar2.f1973g;
            if (preferenceScreen2 == preferenceScreen3) {
                return;
            }
            if (preferenceScreen2 != preferenceScreen3) {
                if (preferenceScreen3 != null) {
                    preferenceScreen3.t();
                }
                zVar2.f1973g = preferenceScreen2;
                this.f1955b0 = true;
                if (this.f1956c0) {
                    aa.e eVar = this.f1957e0;
                    if (!eVar.hasMessages(1)) {
                        eVar.obtainMessage(1).sendToTarget();
                    }
                }
            }
            t tVar = this.f4328g0;
            if (tVar != null && (recyclerView = this.f1954a0) != null) {
                recyclerView.removeItemDecoration(tVar);
            }
            t tVar2 = new t(k(), preferenceScreen2);
            this.f4328g0 = tVar2;
            RecyclerView recyclerView2 = this.f1954a0;
            if (recyclerView2 == null || !this.f4329h0) {
                return;
            }
            recyclerView2.addItemDecoration(tVar2);
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public final void c0(Context context) {
        COUIMenuPreference cOUIMenuPreference = (COUIMenuPreference) c("data_jump_item");
        if (cOUIMenuPreference == null) {
            return;
        }
        int i9 = Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1);
        if (i9 == 0) {
            String strO = o(R.string.wlan_and_data_auto_download_show);
            cOUIMenuPreference.G(strO);
            cOUIMenuPreference.J(strO);
        } else if (i9 == 1) {
            String strO2 = o(R.string.wlan_auto_download_show);
            cOUIMenuPreference.G(strO2);
            cOUIMenuPreference.J(strO2);
        } else if (i9 == 2) {
            String strO3 = o(R.string.data_auto_download_show);
            cOUIMenuPreference.G(strO3);
            cOUIMenuPreference.J(strO3);
        } else if (i9 == 3) {
            String strO4 = o(R.string.download_none_size);
            cOUIMenuPreference.G(strO4);
            cOUIMenuPreference.J(strO4);
        }
        cOUIMenuPreference.f1888e = new ae.a(i9, this, cOUIMenuPreference);
    }

    @Override // androidx.preference.m
    public final boolean d(Preference preference, Serializable serializable) {
        String str = preference.f1895r;
        if (str == null) {
            return false;
        }
        boolean zBooleanValue = preference instanceof COUISwitchPreference ? ((Boolean) serializable).booleanValue() : false;
        if (str.equals("wifi_switch_item")) {
            int i9 = Settings.Global.getInt(this.f10833i0.getContentResolver(), "auto_download_network_type", 1);
            if (zBooleanValue) {
                n8.l.c("OtaFeatureSelectActivity", "set wifi_switch_key 1");
                Settings.Global.putInt(this.f10833i0.getContentResolver(), "auto_download_network_type", 1);
                n8.g.h2(1, this.f10833i0);
                n8.g.d2(1, this.f10833i0);
                ed.a.I(this.f10833i0, "22", "auto_download_switch");
            } else {
                n8.l.c("OtaFeatureSelectActivity", "set wifi_switch_key 3");
                Settings.Global.putInt(this.f10833i0.getContentResolver(), "auto_download_network_type", 3);
                n8.g.h2(3, this.f10833i0);
                n8.g.d2(3, this.f10833i0);
                ed.a.I(this.f10833i0, "24", "auto_download_switch");
            }
            ed.a.l(i9, this.f10833i0);
        } else if (str.equals("night_install_item")) {
            if (zBooleanValue) {
                n8.l.c("OtaFeatureSelectActivity", "set can_update_at_night 1");
                Settings.Global.putInt(this.f10833i0.getContentResolver(), "can_update_at_night", 1);
                td.c.b(this.f10833i0.getContentResolver(), "can_update_at_night", 1);
            } else {
                n8.l.c("OtaFeatureSelectActivity", "set can_update_at_night 0");
                Settings.Global.putInt(this.f10833i0.getContentResolver(), "can_update_at_night", 0);
                td.c.b(this.f10833i0.getContentResolver(), "can_update_at_night", 0);
            }
            ed.a.m(this.f10833i0);
            if (n8.g.c0()) {
                n8.l.c("OtaFeatureSelectActivity", "when manualDownloadFlag = true, no need to reset or cancel alarm ");
            } else {
                int iE = ic.f.f9938f.e(-1, "update_state");
                dc.a.m(iE, "status =  ", "OtaFeatureSelectActivity");
                if (iE == 6 || iE == 12) {
                    if (zBooleanValue && dd.a.e(k())) {
                        dd.a.l0(k(), "at_night_install_entry");
                    } else if (!zBooleanValue) {
                        dd.a.h(k());
                    }
                }
            }
        }
        return true;
    }

    public final void d0() {
        ContentResolver contentResolver = this.f10833i0.getContentResolver();
        PreferenceScreen preferenceScreen = this.Z.f1973g;
        PreferenceCategory preferenceCategory = (PreferenceCategory) c("category_entry");
        if (preferenceCategory != null) {
            COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) c("enterprise_update_item");
            if (cOUIJumpPreference != null && !hd.b.f9632j) {
                n8.l.c("OtaFeatureSelectActivity", "not enterprise platform");
                preferenceCategory.I(cOUIJumpPreference);
                preferenceScreen.I(preferenceCategory);
            }
            PreferenceCategory preferenceCategory2 = (PreferenceCategory) c("divider_one");
            if (preferenceCategory.V.size() == 0 && preferenceCategory2 != null) {
                preferenceScreen.I(preferenceCategory2);
            }
        }
        PreferenceCategory preferenceCategory3 = (PreferenceCategory) c("category_switch");
        COUIMenuPreference cOUIMenuPreference = (COUIMenuPreference) c("data_jump_item");
        COUISwitchPreference cOUISwitchPreference = (COUISwitchPreference) c("night_install_item");
        COUISwitchPreference cOUISwitchPreference2 = (COUISwitchPreference) c("wifi_switch_item");
        if (cOUIMenuPreference != null) {
            cOUIMenuPreference.F0 = true;
            com.coui.appcompat.poplist.d dVar = cOUIMenuPreference.D0;
            if (dVar != null) {
                AnimLevel animLevel = cOUIMenuPreference.G0;
                com.coui.appcompat.poplist.m mVar = (com.coui.appcompat.poplist.m) dVar.c;
                mVar.f4053n.f3887t.d(true, animLevel);
                mVar.f4052m.f3887t.d(true, animLevel);
            }
        }
        if (n8.g.c1()) {
            if (cOUIMenuPreference != null) {
                String[] stringArray = n().getStringArray(R.array.data_network_switch_array);
                String[] strArr = new String[stringArray.length - 1];
                System.arraycopy(stringArray, 0, strArr, 0, stringArray.length - 1);
                cOUIMenuPreference.I(strArr);
            }
            if (cOUISwitchPreference2 != null && cOUISwitchPreference2.f1899v) {
                cOUISwitchPreference2.f1899v = false;
                cOUISwitchPreference2.o(cOUISwitchPreference2.D());
                cOUISwitchPreference2.n();
            }
            if (cOUISwitchPreference != null && cOUISwitchPreference.f1899v) {
                cOUISwitchPreference.f1899v = false;
                cOUISwitchPreference.o(cOUISwitchPreference.D());
                cOUISwitchPreference.n();
            }
        }
        PreferenceCategory preferenceCategory4 = (PreferenceCategory) c("opex_upgrade_entry");
        if (preferenceCategory4 != null) {
            int iX = u4.d.x(k(), "com.oplus.sau");
            if (!n8.g.T0(k(), "com.oplus.sau") || iX < 15000015) {
                n8.l.c("OtaFeatureSelectActivity", "sau app disabled or version code less than 15000015, remove opex entry");
                preferenceScreen.I(preferenceCategory4);
            }
        }
        int i9 = hd.b.f9631i;
        if (i9 == 0) {
            if (cOUISwitchPreference2 != null && preferenceCategory3 != null) {
                preferenceCategory3.I(cOUISwitchPreference2);
            }
            if (cOUIMenuPreference != null && preferenceCategory3 != null) {
                preferenceCategory3.I(cOUIMenuPreference);
            }
        } else if (i9 != 3) {
            if (cOUISwitchPreference2 != null && preferenceCategory3 != null) {
                preferenceCategory3.I(cOUISwitchPreference2);
            }
            c0(this.f10833i0);
        } else {
            if (cOUIMenuPreference != null && preferenceCategory3 != null) {
                preferenceCategory3.I(cOUIMenuPreference);
            }
            int i10 = Settings.Global.getInt(contentResolver, "auto_download_network_type", 1);
            if (cOUISwitchPreference2 != null) {
                if (1 == i10 || i10 == 0) {
                    cOUISwitchPreference2.G(true);
                    n8.l.c("OtaFeatureSelectActivity", "set wifi switch true");
                } else {
                    cOUISwitchPreference2.G(false);
                    n8.l.c("OtaFeatureSelectActivity", "set wifi switch false");
                }
                cOUISwitchPreference2.f1888e = this;
            }
        }
        int i11 = Settings.Global.getInt(contentResolver, "can_update_at_night", 0);
        if (cOUISwitchPreference != null) {
            if (i11 == 1) {
                cOUISwitchPreference.G(true);
                n8.l.c("OtaFeatureSelectActivity", "at night set switch true");
            } else {
                cOUISwitchPreference.G(false);
                n8.l.c("OtaFeatureSelectActivity", "at night switch false");
            }
            cOUISwitchPreference.f1888e = this;
        }
        if (preferenceCategory3 != null) {
            PreferenceCategory preferenceCategory5 = (PreferenceCategory) c("divider_two");
            if (preferenceCategory3.V.size() != 0 || preferenceCategory5 == null) {
                return;
            }
            preferenceScreen.I(preferenceCategory5);
        }
    }

    public final void e0() {
        d0();
        RecyclerView recyclerView = this.f1954a0;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setPadding(recyclerView.getPaddingLeft(), 18, recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
            recyclerView.setVerticalScrollBarEnabled(false);
            if (recyclerView.getAdapter() != null) {
                recyclerView.getAdapter().notifyDataSetChanged();
            }
        }
    }

    public final void f0() {
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(this.f10833i0);
        FrameLayout frameLayout = (FrameLayout) this.f10834j0.findViewById(android.R.id.list_container);
        View viewFindViewById = frameLayout.findViewById(R.id.recycler_view);
        if (viewFindViewById == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (screenUtil$ScreenTypeC == ScreenUtil$ScreenType.SMALL) {
            frameLayout.setPadding(0, frameLayout.getPaddingTop(), 0, frameLayout.getPaddingBottom());
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.gravity = 1;
            viewFindViewById.setLayoutParams(layoutParams);
            this.f10834j0.requestLayout();
            View view = this.f10834j0;
            if (view != null) {
                view.post(new androidx.view.b(this, 26));
            }
            e0();
            return;
        }
        int width = frameLayout.getWidth() > 0 ? frameLayout.getWidth() : frameLayout.getMeasuredWidth();
        if (T().isInMultiWindowMode()) {
            int iMin = Math.min(new ResponsiveUIModel(k(), width, 0).chooseMargin(MarginType.MARGIN_LARGE).margin(), Math.max(0, (width - n8.g.E(this.f10833i0, ModuleType.TYPE_WEATHER)) / 2));
            frameLayout.setPadding(iMin, frameLayout.getPaddingTop(), iMin, frameLayout.getPaddingBottom());
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.gravity = 1;
            viewFindViewById.setLayoutParams(layoutParams);
            this.f10834j0.requestLayout();
            return;
        }
        ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(k(), n().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE);
        Activity activity = this.f10833i0;
        int iMargin = ((responsiveUIModelChooseMargin.margin() - responsiveUIModelChooseMargin.gutter()) * 2) + n8.g.E(activity, e9.a.E(activity));
        frameLayout.setPadding(0, frameLayout.getPaddingTop(), 0, frameLayout.getPaddingBottom());
        layoutParams.width = iMargin;
        layoutParams.height = -1;
        layoutParams.gravity = 1;
        viewFindViewById.setLayoutParams(layoutParams);
        this.f10834j0.requestLayout();
    }

    @Override // androidx.fragment.app.u
    public final void t() {
        this.J = true;
    }

    @Override // androidx.fragment.app.u
    public final void w(Activity activity) {
        n8.l.c("OtaFeatureSelectActivity", "onAttach");
        this.J = true;
        this.f10833i0 = activity;
    }
}
