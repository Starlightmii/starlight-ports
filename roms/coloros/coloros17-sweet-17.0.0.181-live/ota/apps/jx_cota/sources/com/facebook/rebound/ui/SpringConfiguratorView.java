package com.facebook.rebound.ui;

import a6.b;
import a6.e;
import a6.f;
import a6.g;
import a6.h;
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
import b6.a;
import b6.c;
import b6.d;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: loaded from: classes.dex */
public class SpringConfiguratorView extends FrameLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final DecimalFormat f4188n = new DecimalFormat("#.#");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a6.d f4191c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f4193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SeekBar f4195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SeekBar f4196i;
    public final Spinner j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f4197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f4198l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f4199m;

    public SpringConfiguratorView(Context context) {
        this(context, null);
    }

    public SpringConfiguratorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SpringConfiguratorView(Context context, AttributeSet attributeSet, int i7) {
        ArrayList arrayList;
        super(context, attributeSet, i7);
        this.f4190b = new ArrayList();
        this.f4194g = Color.argb(255, 225, 225, 225);
        h hVar = new h(new b(Choreographer.getInstance()));
        this.f4193f = f.f119b;
        this.f4189a = new d(this, context);
        Resources resources = getResources();
        this.f4192e = (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics());
        this.d = (int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics());
        a6.d dVarB = hVar.b();
        this.f4191c = dVarB;
        b6.b bVar = new b6.b(this);
        dVarB.f110c.f105a = 1.0d;
        dVarB.j.a(dVarB.f109b);
        Iterator it = dVarB.f114h.iterator();
        while (it.hasNext()) {
            ((g) it.next()).onSpringUpdate(dVarB);
        }
        dVarB.b();
        dVarB.c(1.0d);
        dVarB.f114h.add(bVar);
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
        this.j = new Spinner(context, 0);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 48;
        layoutParams3.setMargins(iApplyDimension2, iApplyDimension2, iApplyDimension2, 0);
        this.j.setLayoutParams(layoutParams3);
        frameLayout2.addView(this.j);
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
        this.f4195h = seekBar;
        seekBar.setLayoutParams(layoutParams);
        linearLayout2.addView(this.f4195h);
        TextView textView = new TextView(getContext());
        this.f4198l = textView;
        int i10 = this.f4194g;
        textView.setTextColor(i10);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources2.getDisplayMetrics()), -1);
        this.f4198l.setGravity(19);
        this.f4198l.setLayoutParams(layoutParams6);
        this.f4198l.setMaxLines(1);
        linearLayout2.addView(this.f4198l);
        LinearLayout linearLayout3 = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams7.setMargins(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension3);
        linearLayout3.setPadding(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension2);
        linearLayout3.setLayoutParams(layoutParams7);
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3);
        SeekBar seekBar2 = new SeekBar(context);
        this.f4196i = seekBar2;
        seekBar2.setLayoutParams(layoutParams);
        linearLayout3.addView(this.f4196i);
        TextView textView2 = new TextView(getContext());
        this.f4197k = textView2;
        textView2.setTextColor(i10);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources2.getDisplayMetrics()), -1);
        this.f4197k.setGravity(19);
        this.f4197k.setLayoutParams(layoutParams8);
        this.f4197k.setMaxLines(1);
        linearLayout3.addView(this.f4197k);
        View view = new View(context);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources2.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources2.getDisplayMetrics()));
        layoutParams9.gravity = 49;
        view.setLayoutParams(layoutParams9);
        view.setOnTouchListener(new a(this, 0));
        view.setBackgroundColor(Color.argb(255, 0, 164, 209));
        frameLayout.addView(view);
        addView(frameLayout);
        c cVar = new c(this);
        this.f4195h.setMax(BZip2Constants.BASEBLOCKSIZE);
        this.f4195h.setOnSeekBarChangeListener(cVar);
        this.f4196i.setMax(BZip2Constants.BASEBLOCKSIZE);
        this.f4196i.setOnSeekBarChangeListener(cVar);
        this.j.setAdapter((SpinnerAdapter) this.f4189a);
        this.j.setOnItemSelectedListener(new b6.e(this));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.f4193f.f120a);
        d dVar = this.f4189a;
        dVar.f2627b.clear();
        dVar.notifyDataSetChanged();
        ArrayList arrayList2 = this.f4190b;
        arrayList2.clear();
        Iterator it2 = mapUnmodifiableMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            arrayList = dVar.f2627b;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (entry.getKey() != e.f116c) {
                arrayList2.add(entry.getKey());
                arrayList.add((String) entry.getValue());
                dVar.notifyDataSetChanged();
            }
        }
        e eVar = e.f116c;
        arrayList2.add(eVar);
        arrayList.add((String) mapUnmodifiableMap.get(eVar));
        dVar.notifyDataSetChanged();
        dVar.notifyDataSetChanged();
        if (arrayList2.size() > 0) {
            this.j.setSelection(0);
        }
        setTranslationY(this.d);
    }
}
