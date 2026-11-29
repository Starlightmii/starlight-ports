package com.facebook.rebound.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.preference.d0;
import com.coui.appcompat.poplist.c1;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import k2.h;
import l3.a;
import l3.c;
import l3.d;
import m3.b;

/* JADX INFO: loaded from: classes.dex */
public class SpringConfiguratorView extends FrameLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final DecimalFormat f4914t = new DecimalFormat("#.#");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4916b;
    public final l3.b c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f4918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SeekBar f4920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SeekBar f4921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Spinner f4922j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f4923p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f4924r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f4925s;

    public SpringConfiguratorView(Context context) {
        this(context, null);
    }

    public SpringConfiguratorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SpringConfiguratorView(Context context, AttributeSet attributeSet, int i9) {
        ArrayList arrayList;
        super(context, attributeSet, i9);
        this.f4916b = new ArrayList();
        this.f4919g = Color.argb(255, 225, 225, 225);
        g1.b bVar = new g1.b(new a(Choreographer.getInstance()));
        this.f4918f = d.f11342b;
        this.f4915a = new b(this, context);
        Resources resources = getResources();
        this.f4917e = (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics());
        this.d = (int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics());
        l3.b bVar2 = new l3.b(bVar);
        HashMap map = (HashMap) bVar.f9024b;
        String str = bVar2.f11333b;
        if (!map.containsKey(str)) {
            map.put(str, bVar2);
            this.c = bVar2;
            m3.a aVar = new m3.a(this);
            h hVar = bVar2.c;
            hVar.f10655a = 1.0d;
            bVar2.f11339j.a(str);
            for (m3.a aVar2 : bVar2.f11337h) {
                aVar2.getClass();
                float f3 = (float) hVar.f10655a;
                SpringConfiguratorView springConfiguratorView = aVar2.f11532a;
                float f10 = springConfiguratorView.f4917e;
                springConfiguratorView.setTranslationY(((springConfiguratorView.d - f10) * f3) + f10);
            }
            double d = hVar.f10655a;
            bVar2.f11335f = d;
            bVar2.f11334e.f10655a = d;
            hVar.f10656b = 0.0d;
            bVar2.b(1.0d);
            bVar2.f11337h.add(aVar);
            Resources resources2 = getResources();
            int iApplyDimension = (int) TypedValue.applyDimension(1, 5.0f, resources2.getDisplayMetrics());
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 10.0f, resources2.getDisplayMetrics());
            int iApplyDimension3 = (int) TypedValue.applyDimension(1, 20.0f, resources2.getDisplayMetrics());
            TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMargins(0, 0, iApplyDimension, 0);
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 300.0f, resources2.getDisplayMetrics())));
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.setMargins(0, iApplyDimension3, 0, 0);
            frameLayout2.setLayoutParams(layoutParams2);
            frameLayout2.setBackgroundColor(Color.argb(100, 0, 0, 0));
            frameLayout.addView(frameLayout2);
            this.f4922j = new Spinner(context, 0);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 48;
            layoutParams3.setMargins(iApplyDimension2, iApplyDimension2, iApplyDimension2, 0);
            this.f4922j.setLayoutParams(layoutParams3);
            frameLayout2.addView(this.f4922j);
            LinearLayout linearLayout = new LinearLayout(context);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams4.setMargins(0, 0, 0, (int) TypedValue.applyDimension(1, 80.0f, resources2.getDisplayMetrics()));
            layoutParams4.gravity = 80;
            linearLayout.setLayoutParams(layoutParams4);
            linearLayout.setOrientation(1);
            frameLayout2.addView(linearLayout);
            LinearLayout linearLayout2 = new LinearLayout(context);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams5.setMargins(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension3);
            linearLayout2.setPadding(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension2);
            linearLayout2.setLayoutParams(layoutParams5);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2);
            SeekBar seekBar = new SeekBar(context);
            this.f4920h = seekBar;
            seekBar.setLayoutParams(layoutParams);
            linearLayout2.addView(this.f4920h);
            TextView textView = new TextView(getContext());
            this.f4924r = textView;
            int i10 = this.f4919g;
            textView.setTextColor(i10);
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources2.getDisplayMetrics()), -1);
            this.f4924r.setGravity(19);
            this.f4924r.setLayoutParams(layoutParams6);
            this.f4924r.setMaxLines(1);
            linearLayout2.addView(this.f4924r);
            LinearLayout linearLayout3 = new LinearLayout(context);
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams7.setMargins(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension3);
            linearLayout3.setPadding(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension2);
            linearLayout3.setLayoutParams(layoutParams7);
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3);
            SeekBar seekBar2 = new SeekBar(context);
            this.f4921i = seekBar2;
            seekBar2.setLayoutParams(layoutParams);
            linearLayout3.addView(this.f4921i);
            TextView textView2 = new TextView(getContext());
            this.f4923p = textView2;
            textView2.setTextColor(i10);
            FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources2.getDisplayMetrics()), -1);
            this.f4923p.setGravity(19);
            this.f4923p.setLayoutParams(layoutParams8);
            this.f4923p.setMaxLines(1);
            linearLayout3.addView(this.f4923p);
            View view = new View(context);
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources2.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources2.getDisplayMetrics()));
            layoutParams9.gravity = 49;
            view.setLayoutParams(layoutParams9);
            view.setOnTouchListener(new c1(this, 5));
            view.setBackgroundColor(Color.argb(255, 0, 164, 209));
            frameLayout.addView(view);
            addView(frameLayout);
            d0 d0Var = new d0(this, 1);
            this.f4920h.setMax(100000);
            this.f4920h.setOnSeekBarChangeListener(d0Var);
            this.f4921i.setMax(100000);
            this.f4921i.setOnSeekBarChangeListener(d0Var);
            this.f4922j.setAdapter((SpinnerAdapter) this.f4915a);
            this.f4922j.setOnItemSelectedListener(new androidx.preference.b(this, 1));
            Map mapUnmodifiableMap = Collections.unmodifiableMap(this.f4918f.f11343a);
            b bVar3 = this.f4915a;
            bVar3.f11534b.clear();
            bVar3.notifyDataSetChanged();
            ArrayList arrayList2 = this.f4916b;
            arrayList2.clear();
            Iterator it = mapUnmodifiableMap.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = bVar3.f11534b;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getKey() != c.c) {
                    arrayList2.add(entry.getKey());
                    arrayList.add((String) entry.getValue());
                    bVar3.notifyDataSetChanged();
                }
            }
            c cVar = c.c;
            arrayList2.add(cVar);
            arrayList.add((String) mapUnmodifiableMap.get(cVar));
            bVar3.notifyDataSetChanged();
            bVar3.notifyDataSetChanged();
            if (arrayList2.size() > 0) {
                this.f4922j.setSelection(0);
            }
            setTranslationY(this.d);
            return;
        }
        throw new IllegalArgumentException("spring is already registered");
    }
}
