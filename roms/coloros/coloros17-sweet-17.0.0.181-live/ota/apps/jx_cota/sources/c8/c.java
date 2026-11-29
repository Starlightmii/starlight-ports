package c8;

import a8.c0;
import a8.r;
import a8.z;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.f0;
import androidx.appcompat.app.m;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.CompanyNetWorkingTipsDialogActivity;
import ka.i;
import r8.a0;
import r8.g0;
import r8.i0;
import r8.o0;
import r8.p0;

/* JADX INFO: loaded from: classes.dex */
public class c extends COUIPanelFragment implements o0, a0, View.OnClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f2720q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public COUITextView f2721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUITextView f2722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public COUISwitch f2723c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f2724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public COUIToolbar f2725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MenuItem f2726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p0 f2727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f0.c f2728i;
    public m j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public r f2731m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FragmentActivity f2733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c0 f2734p;
    public boolean d = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2729k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2730l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f2732n = null;

    @Override // r8.a0
    public final void a(boolean z10) {
        j(2, Boolean.valueOf(z10));
    }

    @Override // r8.o0
    public final void b(boolean z10) {
        j(0, Boolean.valueOf(z10));
    }

    @Override // r8.o0
    public final void d(String str) {
        j(1, str);
    }

    @Override // r8.a0
    public final void e() {
        this.f2734p.sendEmptyMessage(3);
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public final void initView(View view) {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
            cOUIBottomSheetDialogFragment.getBottomSheetDialog().setCanceledOnTouchOutside(false);
            cOUIBottomSheetDialogFragment.getBottomSheetDialog().setCancelable(false);
            r8.a.l0(cOUIBottomSheetDialogFragment.getBottomSheetDialog().getWindow());
        }
    }

    public final void j(int i7, Object obj) {
        g0.a("NetWorkingTipsPanelFragment", "sendMessage:type=" + i7 + ",obj=" + obj);
        if (this.f2734p.hasMessages(i7)) {
            this.f2734p.removeMessages(i7);
        }
        Message message = new Message();
        message.what = i7;
        message.obj = obj;
        this.f2734p.sendMessage(message);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.wlan_layout) {
            return;
        }
        g0.a("NetWorkingTipsPanelFragment", "startWifiSettings");
        this.f2727h.c();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        setRetainInstance(true);
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        this.f2733o = activity;
        if (activity == null) {
            return;
        }
        this.f2728i = new f0.c(activity);
        this.f2727h = new p0(this.f2733o);
        this.f2734p = new c0(this, (CompanyNetWorkingTipsDialogActivity) this.f2733o, 1);
        this.f2731m = new r(1, this);
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.company_networking_dialog_content, viewGroup, false);
        this.f2732n = viewInflate;
        this.f2721a = (COUITextView) viewInflate.findViewById(R.id.wlan_name);
        this.f2723c = (COUISwitch) this.f2732n.findViewById(R.id.mobile_data_switch);
        this.f2724e = this.f2732n.findViewById(R.id.mobile_data_switch_touch_interceptor);
        this.f2722b = (COUITextView) this.f2732n.findViewById(R.id.mobile_data_text);
        COUIToolbar cOUIToolbar = (COUIToolbar) this.f2732n.findViewById(R.id.toolbar);
        this.f2725f = cOUIToolbar;
        if (((this.f2721a == null) | (this.f2723c == null)) || (cOUIToolbar == null)) {
            return this.f2732n;
        }
        this.f2732n.findViewById(R.id.wlan_layout).setOnClickListener(this);
        this.f2723c.setOnClickListener(this);
        this.f2723c.setOnCheckedChangeListener(new z(1, this));
        this.f2725f.setTitle(R.string.select_netwrok_type);
        this.f2725f.setIsTitleCenterStyle(true);
        this.f2725f.inflateMenu(R.menu.menu_networking_panel);
        MenuItem menuItemFindItem = this.f2725f.getMenu().findItem(R.id.company_continue);
        this.f2726g = menuItemFindItem;
        menuItemFindItem.setOnMenuItemClickListener(new a(this));
        p0 p0Var = this.f2727h;
        p0Var.f8593b.registerReceiver(p0Var.f8597g, p0Var.f8594c, 2);
        this.f2727h.f8596f = this;
        this.f2728i.d();
        this.f2728i.f5638b = this;
        return this.f2732n;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        p0 p0Var = this.f2727h;
        if (p0Var != null) {
            f0 f0Var = p0Var.f8597g;
            if (f0Var != null) {
                p0Var.f8593b.unregisterReceiver(f0Var);
                p0Var.f8597g = null;
            }
            this.f2727h.f8596f = null;
        }
        f0.c cVar = this.f2728i;
        if (cVar != null) {
            cVar.f5638b = null;
            f0 f0Var2 = (f0) cVar.f5641f;
            FragmentActivity fragmentActivity = (FragmentActivity) cVar.f5639c;
            if (f0Var2 != null) {
                fragmentActivity.unregisterReceiver(f0Var2);
                cVar.f5641f = null;
            }
            if (((n0.a) cVar.f5640e) != null) {
                fragmentActivity.getContentResolver().unregisterContentObserver((n0.a) cVar.f5640e);
                cVar.f5640e = null;
            }
        }
        if (this.f2731m != null) {
            Object obj = i0.f8561b;
            i0 i0VarK = r8.a.K();
            r rVar = this.f2731m;
            i0VarK.getClass();
            i.e(rVar, "observer");
            i0VarK.f8562a.remove(rVar);
        }
        c0 c0Var = this.f2734p;
        if (c0Var != null) {
            c0Var.removeCallbacksAndMessages(null);
        }
    }
}
