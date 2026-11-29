package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.k0;
import androidx.core.view.t0;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.support.appcompat.R$drawable;
import com.support.dialog.R$style;
import com.support.preference.R$bool;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.preference.h {
    public int A0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public a f4310z0;

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void K() {
        super.K();
        if (d0() == null) {
            a0(false, false);
        }
    }

    @Override // androidx.preference.p, androidx.fragment.app.q
    public final Dialog b0() {
        int dimensionPixelSize;
        int i9;
        a aVar = new a(i(), R$style.Theme_COUI_ActivityDialog);
        this.f4310z0 = aVar;
        if (aVar.getWindow() != null) {
            Window window = aVar.getWindow();
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(Segment.SHARE_MINIMUM);
            window.setStatusBarColor(0);
            int systemUiVisibility = decorView.getSystemUiVisibility();
            int iT = s4.a.t();
            boolean z10 = n().getBoolean(R$bool.list_status_white_enabled);
            if (iT >= 6 || iT == 0) {
                window.addFlags(Integer.MIN_VALUE);
                if (a8.e.F(aVar.getContext())) {
                    i9 = systemUiVisibility & (-8209);
                } else {
                    i9 = !z10 ? systemUiVisibility | Segment.SIZE : systemUiVisibility | 256;
                }
                decorView.setSystemUiVisibility(i9);
            }
        }
        View viewInflate = LayoutInflater.from(i()).inflate(R$layout.coui_preference_listview, (ViewGroup) null);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(R$id.toolbar);
        cOUIToolbar.setNavigationIcon(r.c.b(cOUIToolbar.getContext(), R$drawable.coui_back_arrow));
        cOUIToolbar.setNavigationOnClickListener(new a2.a0(this, 4));
        AppBarLayout appBarLayout = (AppBarLayout) viewInflate.findViewById(R$id.abl);
        ListView listView = (ListView) viewInflate.findViewById(R$id.coui_preference_listview);
        View viewFindViewById = viewInflate.findViewById(R$id.divider_line);
        if (n().getBoolean(R$bool.is_dialog_preference_immersive)) {
            viewFindViewById.setVisibility(8);
        }
        WeakHashMap weakHashMap = t0.f1408a;
        k0.t(listView, true);
        Context context = appBarLayout.getContext();
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            try {
                dimensionPixelSize = context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
            } catch (Exception e3) {
                e3.printStackTrace();
                dimensionPixelSize = -1;
            }
        } else {
            dimensionPixelSize = -1;
        }
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, dimensionPixelSize));
        appBarLayout.addView(imageView, 0, imageView.getLayoutParams());
        appBarLayout.post(new ab.f(this, 2, appBarLayout, listView));
        if (((COUIActivityDialogPreference) d0()) != null) {
            this.A0 = ((COUIActivityDialogPreference) d0()).G(((COUIActivityDialogPreference) d0()).f1873b0);
            cOUIToolbar.setTitle(((COUIActivityDialogPreference) d0()).T);
            listView.setAdapter((ListAdapter) new c(this, i(), R$layout.coui_preference_listview_item, R$id.checkedtextview, ((COUIActivityDialogPreference) d0()).Z, listView, aVar));
        }
        listView.setChoiceMode(1);
        aVar.setContentView(viewInflate);
        return aVar;
    }

    @Override // androidx.preference.h, androidx.preference.p
    public final void g0(boolean z10) {
        COUIActivityDialogPreference cOUIActivityDialogPreference = (COUIActivityDialogPreference) d0();
        if (!z10 || this.A0 < 0) {
            return;
        }
        String string = ((COUIActivityDialogPreference) d0()).f1872a0[this.A0].toString();
        if (cOUIActivityDialogPreference.f(string)) {
            cOUIActivityDialogPreference.I(string);
        }
    }
}
