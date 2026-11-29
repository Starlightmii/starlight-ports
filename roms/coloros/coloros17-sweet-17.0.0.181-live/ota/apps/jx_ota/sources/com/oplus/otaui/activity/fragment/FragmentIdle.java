package com.oplus.otaui.activity.fragment;

import android.app.Activity;
import android.app.Fragment;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.transition.TransitionInflater;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import jd.a0;
import n8.g;
import n8.h;
import n8.l;
import re.c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentIdle extends Fragment implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EntryActivity f8279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f8280b;

    public final void a(boolean z10) {
        TextView textView = (TextView) this.f8280b.findViewById(R.id.card_title);
        if (textView != null) {
            textView.setText(R.string.no_update);
            if (h.M()) {
                textView.setTextColor(Color.parseColor("#FFFFFF"));
                textView.setForceDarkAllowed(false);
            }
        }
        ((TextView) this.f8280b.findViewById(R.id.card_market)).setText(h.o());
        ((TextView) this.f8280b.findViewById(R.id.tv_version_title)).setText(R.string.software_version);
        ((TextView) this.f8280b.findViewById(R.id.tv_version_message)).setText(g.A0());
        g.l2(this.f8280b);
        g.O0(this.f8279a, this.f8280b, false);
        d(z10);
    }

    @Override // jd.a0
    public final void b(boolean z10) {
        EntryActivity entryActivity = this.f8279a;
        if (entryActivity == null) {
            return;
        }
        c(g.l1(entryActivity));
    }

    public final void c(boolean z10) {
        if (this.f8280b == null) {
            return;
        }
        boolean zY2 = g.y2(this.f8279a);
        View view = this.f8280b;
        if (zY2 == ((view == null || view.findViewById(R.id.idle_immersive_gap) == null) ? false : true)) {
            d(z10);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.f8280b.getParent();
        if (viewGroup == null) {
            l.c("FragmentIdle", "parent is null, skip switch layout");
            d(z10);
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this.f8280b);
        viewGroup.removeView(this.f8280b);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(g.y2(this.f8279a) ? R.layout.fragment_idle_immersive : R.layout.fragment_idle, viewGroup, false);
        this.f8280b = viewInflate;
        viewGroup.addView(viewInflate, iIndexOfChild);
        a(z10);
    }

    public final void d(boolean z10) {
        View viewFindViewById;
        if (this.f8280b == null) {
            return;
        }
        boolean zY2 = g.y2(this.f8279a);
        g.U1(this.f8279a, this.f8280b, false);
        EntryActivity entryActivity = this.f8279a;
        LinearLayout linearLayout = (LinearLayout) this.f8280b.findViewById(R.id.layout_linear_version_area);
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.removeRule(21);
                layoutParams2.removeRule(11);
                layoutParams2.removeRule(20);
                layoutParams2.removeRule(9);
                layoutParams2.removeRule(12);
                layoutParams2.removeRule(3);
                layoutParams2.removeRule(6);
                layoutParams2.removeRule(0);
                layoutParams2.removeRule(1);
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = 0;
                layoutParams2.bottomMargin = 0;
                if (zY2) {
                    layoutParams2.addRule(12);
                    layoutParams2.addRule(14);
                    layoutParams2.width = -2;
                    layoutParams2.height = -2;
                    layoutParams2.topMargin = 0;
                    linearLayout.setGravity(1);
                } else {
                    int iS = g.S(entryActivity, e9.a.C(entryActivity));
                    layoutParams2.addRule(3, R.id.layout_logo_area);
                    layoutParams2.addRule(14);
                    layoutParams2.width = g.E(entryActivity, iS);
                    layoutParams2.height = -2;
                    layoutParams2.topMargin = g.E(entryActivity, 24);
                    linearLayout.setGravity(8388611);
                }
                linearLayout.setLayoutParams(layoutParams2);
                l.c("CommonUtil", "relayoutIdeaVersionArea immersiveIdle:" + zY2);
            } else if (zY2 && (layoutParams instanceof LinearLayout.LayoutParams)) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams3.width = -2;
                layoutParams3.height = -2;
                layoutParams3.gravity = 1;
                linearLayout.setGravity(1);
                linearLayout.setLayoutParams(layoutParams3);
            }
        }
        View view = this.f8280b;
        if (view != null && (viewFindViewById = view.findViewById(R.id.scroll_view_main)) != null) {
            if (zY2) {
                viewFindViewById.setBackground(g.O(viewFindViewById.getContext(), false));
            } else {
                viewFindViewById.setBackground(null);
            }
        }
        g.X1(this.f8279a, this.f8280b, zY2, z10);
        TextView textView = (TextView) this.f8280b.findViewById(R.id.tv_version_title);
        TextView textView2 = (TextView) this.f8280b.findViewById(R.id.tv_version_message);
        if (textView != null && textView2 != null) {
            if (zY2) {
                textView.setTextColor(Color.parseColor("#E6FFFFFF"));
                textView2.setTextColor(Color.parseColor("#99FFFFFF"));
            } else {
                textView.setTextColor(Color.parseColor("#E6000000"));
                textView2.setTextColor(Color.parseColor("#8A000000"));
            }
        }
        View viewFindViewById2 = this.f8280b.findViewById(R.id.scroll_view_main);
        g.q(viewFindViewById2);
        if (zY2) {
            View viewFindViewById3 = this.f8280b.findViewById(R.id.layout_linear_version_area);
            if (viewFindViewById2 == null || viewFindViewById3 == null) {
                return;
            }
            g.x2(viewFindViewById2, viewFindViewById3, z10 ? 20.0f : 82.0f);
        }
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f8279a = (EntryActivity) activity;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l.c("FragmentIdle", "onConfigurationChanged");
        c(g.l1(this.f8279a));
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransitionInflater transitionInflaterFrom = TransitionInflater.from(getContext());
        setSharedElementEnterTransition(transitionInflaterFrom.inflateTransition(android.R.transition.fade).setDuration(600L));
        setSharedElementReturnTransition(transitionInflaterFrom.inflateTransition(android.R.transition.fade).setDuration(600L));
        g.k2(this.f8279a, !(c.I(getContext()) && !c.a()));
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l.c("FragmentIdle", "onCreateView");
        boolean zL1 = g.l1(this.f8279a);
        this.f8280b = layoutInflater.inflate(g.y2(this.f8279a) ? R.layout.fragment_idle_immersive : R.layout.fragment_idle, viewGroup, false);
        a(zL1);
        return this.f8280b;
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        View view = this.f8280b;
        if (view != null) {
            g.q(view.findViewById(R.id.scroll_view_main));
        }
        super.onDestroyView();
        View view2 = this.f8280b;
        if (view2 != null) {
            ViewGroup viewGroup = view2.getParent() instanceof ViewGroup ? (ViewGroup) this.f8280b.getParent() : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f8280b);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.f8279a = null;
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        g.i2(getContext(), this.f8280b);
    }
}
