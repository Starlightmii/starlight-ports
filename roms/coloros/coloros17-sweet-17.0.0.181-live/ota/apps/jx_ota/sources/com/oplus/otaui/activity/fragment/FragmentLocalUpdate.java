package com.oplus.otaui.activity.fragment;

import android.app.Activity;
import android.app.Fragment;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.view.e;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import db.d;
import hd.m;
import ic.f;
import java.text.DecimalFormat;
import java.util.HashMap;
import jd.a0;
import jd.e0;
import jd.g0;
import n8.g;
import n8.h;
import n8.l;
import r.c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentLocalUpdate extends Fragment implements g0, a0 {
    public static final HashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EntryActivity f8281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f8282b;
    public COUIInstallLoadProgress c;

    static {
        HashMap map = new HashMap();
        d = map;
        Integer numValueOf = Integer.valueOf(Const.STEP_CHECK_UPDATE_FAILED);
        Integer numValueOf2 = Integer.valueOf(R.string.local_update_failed_not_match);
        map.put(numValueOf, numValueOf2);
        map.put(-6, numValueOf2);
        Integer numValueOf3 = Integer.valueOf(R.string.local_update_failed_read_exception);
        map.put(-7, numValueOf3);
        Integer numValueOf4 = Integer.valueOf(R.string.local_update_failed_not_exist);
        map.put(-8, numValueOf4);
        map.put(-104, Integer.valueOf(R.string.local_update_low_memory_os16));
        map.put(-105, numValueOf3);
        map.put(-19, numValueOf2);
        map.put(-35, numValueOf2);
        map.put(-34, numValueOf2);
        map.put(-43, numValueOf2);
        map.put(-130, numValueOf2);
        map.put(-131, numValueOf2);
        map.put(-132, numValueOf2);
        map.put(-133, numValueOf2);
        map.put(-134, numValueOf2);
        map.put(-135, numValueOf2);
        map.put(-137, numValueOf4);
        Integer numValueOf5 = Integer.valueOf(R.string.pkg_query_forbid_install_failed);
        map.put(-138, numValueOf5);
        map.put(-139, numValueOf5);
        map.put(-140, numValueOf5);
        map.put(-141, numValueOf5);
        map.put(-142, numValueOf5);
        map.put(-143, numValueOf5);
        map.put(-144, numValueOf5);
        map.put(-145, numValueOf5);
        map.put(-146, numValueOf5);
        map.put(-147, numValueOf5);
        map.put(-148, numValueOf5);
        map.put(-151, numValueOf5);
        map.put(-152, numValueOf5);
        map.put(-153, Integer.valueOf(R.string.device_state_unlock_error));
        map.put(-150, Integer.valueOf(R.string.pkg_server_forbid_install_failed));
    }

    public FragmentLocalUpdate() {
        l.c("FragmentLocalUpdate", "new FragmentLocalUpdate");
    }

    public final void a() {
        View view = this.f8282b;
        if (view != null) {
            view.post(new d(this, 19));
        }
    }

    @Override // jd.a0
    public final void b(boolean z10) {
        if (this.f8281a == null) {
            return;
        }
        l.c("FragmentLocalUpdate", "onToolbarLayoutChanged: " + z10);
        f();
    }

    public final void c() {
        ((TextView) this.f8282b.findViewById(R.id.card_title)).setText(R.string.local_upgrade);
        TextView textView = (TextView) this.f8282b.findViewById(R.id.card_market);
        textView.setText(h.o());
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setForceDarkAllowed(true);
        this.c = (COUIInstallLoadProgress) this.f8282b.findViewById(R.id.download_button);
        ((TextView) this.f8282b.findViewById(R.id.notice_content)).setText(this.f8281a.getString(R.string.local_update_notice_I) + "\n\n" + this.f8281a.getString(R.string.local_update_notice_II) + "\n\n" + this.f8281a.getString(R.string.local_update_notice_III));
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.c;
        if (cOUIInstallLoadProgress != null && this.f8281a != null) {
            cOUIInstallLoadProgress.setOnClickListener(new e0(this, 1));
        }
        boolean zY2 = g.y2(this.f8281a);
        g.O0(this.f8281a, this.f8282b, true);
        g.U1(this.f8281a, this.f8282b, true);
        EntryActivity entryActivity = this.f8281a;
        if (entryActivity != null) {
            g.V1(entryActivity, this.f8282b, zY2);
        }
        g();
        h(zY2);
        if (g.W0(this.f8281a)) {
            this.f8282b.findViewById(R.id.divider_line_end).setBackground(this.f8281a.getResources().getDrawable(R.color.normal));
        }
        ((TextView) this.f8282b.findViewById(R.id.card_market)).setForceDarkAllowed(true);
        ((TextView) this.f8282b.findViewById(R.id.card_market)).setTextColor(Color.parseColor("#000000"));
    }

    public final void d() {
        String strA0 = g.A0();
        long jG = f.f9938f.g("local_pkg_size", -1L);
        int iE = f.f9938f.e(-1, "update_state");
        int i9 = R.string.notify_upgrade_fail;
        if (iE != 15) {
            if (iE == 30 || iE == 33) {
                i9 = R.string.device_data_space_intall_noenough;
            } else if (iE == 35) {
                ((TextView) this.f8282b.findViewById(R.id.version_title)).setText(getResources().getString(((Integer) d.getOrDefault(Integer.valueOf(f.f9938f.e(-1, "local_update_forbid_error_code")), Integer.valueOf(R.string.notify_upgrade_fail))).intValue()));
                ((TextView) this.f8282b.findViewById(R.id.version_title)).setTextColor(getContext().getColor(R.color.local_update_fail));
                ((TextView) this.f8282b.findViewById(R.id.version_content)).setVisibility(8);
            }
        } else if (!ec.g.m()) {
            strA0 = "";
        }
        int iIntValue = ((Integer) d.getOrDefault(Integer.valueOf(f.f9938f.e(-1, "local_update_failed_error_code")), Integer.valueOf(i9))).intValue();
        if (TextUtils.isEmpty(strA0)) {
            ((TextView) this.f8282b.findViewById(R.id.version_title)).setText(iIntValue);
            ((TextView) this.f8282b.findViewById(R.id.version_title)).setTextColor(getContext().getColor(R.color.local_update_fail));
            ((TextView) this.f8282b.findViewById(R.id.version_content)).setVisibility(8);
            return;
        }
        if (f.f9938f.c("local_update_notify", false)) {
            f.f9938f.p("local_update_notify", false);
            if (iE == 32) {
                qd.f.d().o(this.f8281a, new m(9));
            } else {
                Toast.makeText(this.f8281a, iIntValue, 0).show();
            }
        }
        TextView textView = (TextView) this.f8282b.findViewById(R.id.version_content);
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(strA0 + " | " + g.Y(this.f8281a, jG));
        }
    }

    public final void e() {
        String strA0 = g.A0();
        long jG = f.f9938f.g("local_pkg_size", -1L);
        if (TextUtils.isEmpty(strA0)) {
            return;
        }
        TextView textView = (TextView) this.f8282b.findViewById(R.id.version_content);
        StringBuilder sbU = e.u(strA0, " | ");
        sbU.append(g.Y(this.f8281a, jG));
        textView.setText(sbU.toString());
    }

    public final void f() {
        boolean zY2 = g.y2(this.f8281a);
        View view = this.f8282b;
        boolean z10 = (view == null || view.findViewById(R.id.bg_local) == null) ? false : true;
        View view2 = this.f8282b;
        if (view2 != null && zY2 == z10) {
            i();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) (view2 != null ? view2.getParent() : null);
        if (viewGroup == null) {
            l.c("FragmentLocalUpdate", "parent is null, skip switch layout");
            i();
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this.f8282b);
        viewGroup.removeView(this.f8282b);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(g.y2(this.f8281a) ? R.layout.fragment_local_update_immersive : R.layout.fragment_local_update, viewGroup, false);
        this.f8282b = viewInflate;
        viewGroup.addView(viewInflate, iIndexOfChild);
        c();
        a();
    }

    public final void g() {
        View view;
        View viewFindViewById;
        final View viewFindViewById2;
        EntryActivity entryActivity = this.f8281a;
        if (entryActivity == null || (view = this.f8282b) == null) {
            return;
        }
        boolean z10 = entryActivity.R;
        String str = g.f11863a;
        View viewFindViewById3 = view.findViewById(R.id.card_title);
        if (viewFindViewById3 != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int iE = z10 ? g.E(entryActivity, g.E0(entryActivity) + 32) : 0;
                if (marginLayoutParams.topMargin != iE) {
                    marginLayoutParams.topMargin = iE;
                    viewFindViewById3.setLayoutParams(marginLayoutParams);
                }
                l.c("CommonUtil", "relayoutLocalUpdateCardTitle marginTop:" + iE + " isFloatingToolbar:" + z10);
            }
        }
        final EntryActivity entryActivity2 = this.f8281a;
        View view2 = this.f8282b;
        final boolean z11 = entryActivity2.R;
        if (z11 && (viewFindViewById2 = view2.findViewById(R.id.bg_local)) != null) {
            Runnable runnable = new Runnable() { // from class: n8.b
                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = viewFindViewById2;
                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        Activity activity = entryActivity2;
                        int iE2 = g.E(activity, -30);
                        boolean z12 = z11;
                        if (z12) {
                            iE2 += g.E(activity, g.E0(activity));
                        }
                        if (marginLayoutParams2.topMargin != iE2) {
                            marginLayoutParams2.topMargin = iE2;
                            view3.setLayoutParams(marginLayoutParams2);
                        }
                        l.c("CommonUtil", "relayoutLocalUpdateImmersiveBgView marginTop:" + iE2 + " isFloatingToolbar:" + z12);
                    }
                }
            };
            if (viewFindViewById2.isAttachedToWindow()) {
                runnable.run();
            } else {
                viewFindViewById2.post(runnable);
            }
        }
        g.c(this.c, 40);
        EntryActivity entryActivity3 = this.f8281a;
        View view3 = this.f8282b;
        if (entryActivity3.R && (viewFindViewById = view3.findViewById(R.id.local_update_bg)) != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams2.topMargin = -g.E(entryActivity3, g.E0(entryActivity3));
            viewFindViewById.setLayoutParams(layoutParams2);
        }
    }

    public final void h(boolean z10) {
        View view;
        if (this.f8281a == null || (view = this.f8282b) == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.bg_local);
        if (imageView != null) {
            imageView.setBackground(g.O(getContext(), true));
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.f8282b.findViewById(R.id.local_update_root);
        if (relativeLayout == null) {
            return;
        }
        if (z10) {
            relativeLayout.setBackgroundColor(g.W0(getContext()) ? Color.parseColor("#3C3C3C") : Color.parseColor("#D4D4D4"));
        } else {
            relativeLayout.setBackgroundColor(0);
        }
        View viewFindViewById = this.f8282b.findViewById(R.id.local_update_blur);
        if (viewFindViewById != null && z10) {
            viewFindViewById.setBackground(c.b(this.f8281a, g.W0(this.f8281a) ? R.drawable.local_update_blur_dark : R.drawable.local_update_blur));
        }
    }

    public final void i() {
        boolean zY2 = g.y2(this.f8281a);
        g.U1(this.f8281a, this.f8282b, true);
        EntryActivity entryActivity = this.f8281a;
        if (entryActivity != null) {
            g.V1(entryActivity, this.f8282b, zY2);
        }
        g();
        h(zY2);
        a();
    }

    public final void j(String str, float f3) {
        float f10 = f3 * 100.0f;
        try {
            this.c.setProgress((int) f10);
            String strValueOf = new DecimalFormat("##0.0").format(f10);
            if (g.s(f10)) {
                strValueOf = String.valueOf(100);
            }
            if (f.f9938f.c("status_verify_ota_package", false)) {
                strValueOf = String.valueOf(100);
            }
            l.g("FragmentLocalUpdate", "updateProgress percent = " + strValueOf + "%, thread = " + Thread.currentThread().getName());
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.c.setText(String.format(str, strValueOf + g.s0(this.f8281a)));
        } catch (Exception e3) {
            l.g("FragmentLocalUpdate", "updateProgress percent= " + e3.toString());
        }
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f8281a = (EntryActivity) activity;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l.c("FragmentLocalUpdate", "onConfigurationChanged");
        f();
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l.c("FragmentLocalUpdate", "onCreateView");
        this.f8282b = layoutInflater.inflate(g.y2(this.f8281a) ? R.layout.fragment_local_update_immersive : R.layout.fragment_local_update, viewGroup, false);
        c();
        a();
        return this.f8282b;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        l.c("FragmentLocalUpdate", "onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        View view = this.f8282b;
        if (view != null) {
            ViewGroup viewGroup = view.getParent() instanceof ViewGroup ? (ViewGroup) this.f8282b.getParent() : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f8282b);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        l.c("FragmentLocalUpdate", "onDetach");
        super.onDetach();
        this.f8281a = null;
    }

    @Override // android.app.Fragment
    public final void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        super.onMultiWindowModeChanged(z10, configuration);
        l.c("FragmentLocalUpdate", "onMultiWindowModeChanged: " + z10);
        f();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        l.c("FragmentLocalUpdate", "onResume");
        super.onResume();
        try {
            a();
        } catch (RuntimeException e3) {
            l.c("FragmentLocalUpdate", "RuntimeException" + e3.toString());
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        l.c("FragmentLocalUpdate", "onStart");
        super.onStart();
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MenuItem menuItem;
        l.c("FragmentLocalUpdate", "onViewCreated");
        super.onViewCreated(view, bundle);
        boolean zC = f.f9938f.c("is_local_update", false);
        EntryActivity entryActivity = this.f8281a;
        if (entryActivity == null || (menuItem = entryActivity.H) == null || !zC) {
            return;
        }
        menuItem.setEnabled(true);
    }

    @Override // android.app.Fragment
    public final String toString() {
        return "FragmentLocalUpdate{}";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fd  */
    @Override // jd.g0
    public final void y(int i9) {
        MenuItem menuItem;
        MenuItem menuItem2;
        EntryActivity entryActivity;
        MenuItem menuItem3;
        EntryActivity entryActivity2;
        MenuItem menuItem4;
        if (this.f8281a == null || !isAdded() || !isResumed()) {
            l.i("FragmentLocalUpdate", "onStateChanged skip, added=" + isAdded() + " resumed=" + isResumed() + " state=" + i9);
            return;
        }
        if (this.f8282b != null) {
            switch (i9) {
                case 6:
                case 12:
                    e();
                    this.c.setProgress(100);
                    this.c.setState(0);
                    this.c.setTextId(R.string.reboot_now_button);
                    break;
                case 7:
                    e();
                    this.c.setState(0);
                    this.c.setTextId(R.string.btn_install);
                    EntryActivity entryActivity3 = this.f8281a;
                    if (entryActivity3 != null && (menuItem = entryActivity3.H) != null) {
                        menuItem.setEnabled(true);
                        break;
                    }
                    break;
                case 8:
                    e();
                    this.c.setState(1);
                    this.c.setTextId(R.string.installing);
                    String string = this.f8281a.getString(R.string.installing);
                    float f3 = ((0 * 1.0f) / 100) * 100.0f;
                    try {
                        this.c.setProgress((int) f3);
                        String strValueOf = new DecimalFormat("##0.0").format(f3);
                        if (g.s(f3)) {
                            strValueOf = "99.9";
                        }
                        if (f.f9938f.c("status_verify_ota_package", false)) {
                            strValueOf = String.valueOf(100);
                        }
                        l.g("FragmentLocalUpdate", "updateProgress percent = " + strValueOf + "%, thread = " + Thread.currentThread().getName());
                        if (!TextUtils.isEmpty(string)) {
                            this.c.setText(String.format(string, strValueOf + g.s0(this.f8281a)));
                        }
                    } catch (Exception e3) {
                        l.g("FragmentLocalUpdate", "updateProgress percent= " + e3.toString());
                    }
                    EntryActivity entryActivity4 = this.f8281a;
                    if (entryActivity4 != null && (menuItem2 = entryActivity4.H) != null) {
                        menuItem2.setEnabled(false);
                        break;
                    }
                    break;
                case 9:
                    e();
                    this.c.setState(1);
                    j(this.f8281a.getString(R.string.installing), (float) (((double) (com.oplus.ota.shelf.g.q() ? f.f9938f.d("sota_update_progress_float") : f.f9938f.d("ab_update_progress_float"))) * 0.7d));
                    break;
                case 10:
                    this.c.setState(0);
                    this.c.setTextId(R.string.btn_retry);
                    d();
                    entryActivity = this.f8281a;
                    if (entryActivity == null && (menuItem3 = entryActivity.H) != null) {
                        menuItem3.setEnabled(true);
                        break;
                    }
                    break;
                case 11:
                    if (this.c != null) {
                        e();
                        this.c.setState(1);
                        j(this.f8281a.getString(R.string.installing), (float) (((double) ((float) (((double) (com.oplus.ota.shelf.g.q() ? f.f9938f.d("sota_finalizing_progress_float") : f.f9938f.d("ab_finalizing_progress_float"))) * 0.2d))) + 0.8d));
                        break;
                    }
                    break;
                default:
                    switch (i9) {
                        case 14:
                            l.g("FragmentLocalUpdate", "STATUS_LOCAL_UPDATE_CHECKING");
                            break;
                        case 15:
                        case 16:
                            this.c.setState(0);
                            this.c.setProgress(100);
                            this.c.setTextId(R.string.local_update_choice);
                            d();
                            entryActivity2 = this.f8281a;
                            if (entryActivity2 == null && (menuItem4 = entryActivity2.H) != null) {
                                menuItem4.setEnabled(true);
                                break;
                            }
                            break;
                        case 17:
                            e();
                            this.c.setProgress(100);
                            this.c.setState(0);
                            this.c.setTextId(R.string.reboot_now_button);
                            break;
                        default:
                            switch (i9) {
                                case 30:
                                case 32:
                                case 33:
                                    this.c.setState(0);
                                    this.c.setTextId(R.string.btn_retry);
                                    d();
                                    entryActivity = this.f8281a;
                                    if (entryActivity == null) {
                                    }
                                    break;
                                case 31:
                                    e();
                                    this.c.setState(1);
                                    this.c.setTextId(R.string.main_card_tip_loading);
                                    break;
                                case 34:
                                    if (this.c != null) {
                                        e();
                                        this.c.setState(1);
                                        j(this.f8281a.getString(R.string.installing), (float) (((double) ((float) (((double) (com.oplus.ota.shelf.g.q() ? f.f9938f.d("sota_finalizing_progress_float") : f.f9938f.d("ab_verifying_progress_float"))) * 0.1d))) + 0.7d));
                                        break;
                                    }
                                    break;
                                case 35:
                                    this.c.setState(0);
                                    this.c.setProgress(100);
                                    this.c.setTextId(R.string.local_update_choice);
                                    d();
                                    entryActivity2 = this.f8281a;
                                    if (entryActivity2 == null) {
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }
}
