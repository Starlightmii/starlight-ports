package com.oplus.otaui.activity.fragment;

import android.app.Activity;
import android.app.Fragment;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import jd.a0;
import n8.g;
import n8.h;
import n8.l;
import re.c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentNoWifi extends Fragment implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f8283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EntryActivity f8284b;

    public final void a(boolean z10) {
        View viewFindViewById;
        ((TextView) this.f8283a.findViewById(R.id.card_market)).setText(h.o());
        ((TextView) this.f8283a.findViewById(R.id.status)).setText(R.string.no_network_connect_str);
        boolean zY2 = g.y2(this.f8284b);
        g.l2(this.f8283a);
        g.O0(this.f8284b, this.f8283a, false);
        g.U1(this.f8284b, this.f8283a, false);
        View view = this.f8283a;
        if (view != null && (viewFindViewById = view.findViewById(R.id.no_network_layout)) != null) {
            if (zY2) {
                viewFindViewById.setBackground(g.O(getContext(), false));
            } else {
                viewFindViewById.setBackground(null);
            }
        }
        f(this.f8283a, zY2);
        g.Y1(this.f8284b, this.f8283a);
        e(zY2, z10);
        g.X1(this.f8284b, this.f8283a, zY2, z10);
    }

    @Override // jd.a0
    public final void b(boolean z10) {
        EntryActivity entryActivity = this.f8284b;
        if (entryActivity == null) {
            return;
        }
        c(g.l1(entryActivity));
    }

    public final void c(boolean z10) {
        boolean zY2 = g.y2(this.f8284b);
        View view = this.f8283a;
        boolean z11 = false;
        boolean z12 = (view == null || view.findViewById(R.id.no_network_immersive_gap) == null) ? false : true;
        View view2 = this.f8283a;
        if (view2 != null && zY2 == z12) {
            d();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) (view2 != null ? view2.getParent() : null);
        if (viewGroup == null) {
            l.c("FragmentNoWifi", "parent is null, fallback to relayout");
            d();
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this.f8283a);
        viewGroup.removeView(this.f8283a);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(g.y2(this.f8284b) ? R.layout.fragment_no_network_immersive : R.layout.fragment_no_network, viewGroup, false);
        this.f8283a = viewInflate;
        viewGroup.addView(viewInflate, iIndexOfChild);
        a(z10);
        if (c.I(getContext()) && !c.a()) {
            z11 = true;
        }
        g.k2(this.f8284b, !z11);
    }

    public final void d() {
        View viewFindViewById;
        EntryActivity entryActivity = this.f8284b;
        if (entryActivity == null || this.f8283a == null) {
            l.c("FragmentNoWifi", "activity or rootView is null, skip relayout");
            return;
        }
        boolean zL1 = g.l1(entryActivity);
        boolean zY2 = g.y2(this.f8284b);
        g.U1(this.f8284b, this.f8283a, false);
        g.Y1(this.f8284b, this.f8283a);
        View view = this.f8283a;
        if (view != null && (viewFindViewById = view.findViewById(R.id.no_network_layout)) != null) {
            if (zY2) {
                viewFindViewById.setBackground(g.O(getContext(), false));
            } else {
                viewFindViewById.setBackground(null);
            }
        }
        f(this.f8283a, zY2);
        e(zY2, zL1);
        g.X1(this.f8284b, this.f8283a, zY2, zL1);
    }

    public final void e(boolean z10, boolean z11) {
        View viewFindViewById = this.f8283a.findViewById(R.id.no_network_layout);
        g.q(viewFindViewById);
        if (z10) {
            View viewFindViewById2 = this.f8283a.findViewById(R.id.status);
            if (viewFindViewById == null || viewFindViewById2 == null) {
                return;
            }
            g.x2(viewFindViewById, viewFindViewById2, z11 ? 20.0f : 82.0f);
        }
    }

    public final void f(View view, boolean z10) {
        TextView textView;
        if (view == null || (textView = (TextView) this.f8283a.findViewById(R.id.status)) == null) {
            return;
        }
        textView.setAlpha(1.0f);
        textView.setTextSize(16.0f);
        if (z10) {
            textView.setTextColor(Color.parseColor("#E5FFFFFF"));
        } else {
            textView.setTextColor(Color.parseColor("#E5000000"));
        }
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        this.f8284b = (EntryActivity) activity;
        super.onAttach(activity);
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l.c("FragmentNoWifi", "onConfigurationChanged");
        c(g.l1(this.f8284b));
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l.c("FragmentNoWifi", "onCreateView");
        boolean zL1 = g.l1(this.f8284b);
        boolean z10 = false;
        this.f8283a = layoutInflater.inflate(g.y2(this.f8284b) ? R.layout.fragment_no_network_immersive : R.layout.fragment_no_network, viewGroup, false);
        a(zL1);
        if (c.I(getContext()) && !c.a()) {
            z10 = true;
        }
        g.k2(this.f8284b, true ^ z10);
        return this.f8283a;
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        View view = this.f8283a;
        if (view != null) {
            g.q(view.findViewById(R.id.no_network_layout));
        }
        super.onDestroyView();
        View view2 = this.f8283a;
        if (view2 != null) {
            ViewGroup viewGroup = view2.getParent() instanceof ViewGroup ? (ViewGroup) this.f8283a.getParent() : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f8283a);
            }
        }
    }

    @Override // android.app.Fragment
    public final String toString() {
        return "FragmentNoWifi{}";
    }
}
