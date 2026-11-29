package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1009b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1013h;

    public g(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e9.a.V(context, R$attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), R$styleable.MaterialCalendar);
        this.f1008a = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayStyle, 0), context);
        this.f1012g = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayInvalidStyle, 0), context);
        this.f1009b = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_daySelectedStyle, 0), context);
        this.c = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayTodayStyle, 0), context);
        ColorStateList colorStateListP = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendar_rangeFillColor);
        this.d = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearStyle, 0), context);
        this.f1010e = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearSelectedStyle, 0), context);
        this.f1011f = com.google.android.material.datepicker.c.a(typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearTodayStyle, 0), context);
        Paint paint = new Paint();
        this.f1013h = paint;
        paint.setColor(colorStateListP.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a(ArrayList arrayList, HashSet hashSet) {
        String str;
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zIsEmpty2 = hashSet.isEmpty();
        if (zIsEmpty && zIsEmpty2) {
            return;
        }
        try {
            int size = arrayList.size() + hashSet.size();
            int i9 = 1;
            if (size > 0) {
                i9 = 1 + ((int) (size / 0.75f));
            }
            HashSet hashSet2 = new HashSet(i9);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h9.d dVar = (h9.d) it.next();
                if (dVar != null && (str = dVar.f9597a) != null && !str.isEmpty()) {
                    hashSet2.add(dVar.f9597a);
                }
            }
            hashSet2.addAll(hashSet);
            if (hashSet2.isEmpty()) {
                return;
            }
            Intent intent = new Intent("com.oplus.framework.network.drs.action.EVENT_RULES_UPDATED");
            intent.putStringArrayListExtra("extra_app_ids", new ArrayList<>(hashSet2));
            if (!zIsEmpty2) {
                intent.putStringArrayListExtra("extra_force_full_app_ids", new ArrayList<>(hashSet));
            }
            q8.a.f12647a.sendBroadcast(intent);
            v8.d.j("ConfigService", "notifySdkRulesUpdated: appIds=" + hashSet2 + ", forceFullAppIds=" + hashSet);
        } catch (Throwable th) {
            v8.d.k("ConfigService", "notifySdkRulesUpdated failed: " + th.getMessage());
        }
    }

    public void b() {
        HashMap map = (HashMap) this.d;
        try {
            ((w8.b) this.f1010e).f("sample_versions", ((com.google.gson.b) this.f1011f).j(map));
            v8.d.e("ConfigService", "Saved sampleVersions to SP: " + map.size() + " entries");
        } catch (Exception e3) {
            v8.d.d(5, "ConfigService", "Failed to save sampleVersions to SP", e3);
        }
    }
}
