package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.JsonIOException;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0248i0 implements InterfaceC0570tg, InterfaceC0152eg, InterfaceC0348lh, N8, U {
    public final /* synthetic */ int b;
    public Object c;

    public /* synthetic */ C0248i0() {
        this.b = 9;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public void a(MenuC0069bg menuC0069bg, boolean z) {
        if (menuC0069bg instanceof Qm) {
            ((Qm) menuC0069bg).A.k().c(false);
        }
        InterfaceC0570tg interfaceC0570tg = ((C0275j0) this.c).f;
        if (interfaceC0570tg != null) {
            interfaceC0570tg.a(menuC0069bg, z);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.U
    public void b(View view) {
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = ((C0357lq) this.c).d;
        if (viewPager2.s) {
            viewPager2.c(currentItem, true);
        }
    }

    public int c(String str, int i) {
        String str2 = (String) ((HashMap) this.c).get(str);
        if (TextUtils.isEmpty(str2)) {
            return i;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException e) {
            StringBuilder sbM = AbstractC0517rj.m("getInt key=", str, ", value=", str2, ", exception=");
            sbM.append(e.toString());
            AbstractC0594uc.K("MemoryPreference", sbM.toString());
            return i;
        }
    }

    public Integer d(String columnName) {
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        Cursor cursor = (Cursor) this.c;
        if (cursor.isClosed()) {
            Ze.c("CursorHelper", "getIntOrNull error, columnName = " + columnName + ", cursor is closed");
            return null;
        }
        int columnIndex = cursor.getColumnIndex(columnName);
        Integer numValueOf = cursor.isNull(columnIndex) ? null : Integer.valueOf(cursor.getInt(columnIndex));
        if (numValueOf == null) {
            Ze.c("CursorHelper", "getIntOrNull error, " + columnName + " is null");
        }
        return numValueOf;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public boolean e(MenuC0069bg menuC0069bg) {
        C0275j0 c0275j0 = (C0275j0) this.c;
        if (menuC0069bg == c0275j0.d) {
            return false;
        }
        ((Qm) menuC0069bg).B.getClass();
        c0275j0.getClass();
        InterfaceC0570tg interfaceC0570tg = c0275j0.f;
        if (interfaceC0570tg != null) {
            return interfaceC0570tg.e(menuC0069bg);
        }
        return false;
    }

    public long f(String str, long j) {
        String str2 = (String) ((HashMap) this.c).get(str);
        if (TextUtils.isEmpty(str2)) {
            return j;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e) {
            StringBuilder sbM = AbstractC0517rj.m("getLong key=", str, ", value=", str2, ", exception=");
            sbM.append(e.toString());
            AbstractC0594uc.K("MemoryPreference", sbM.toString());
            return j;
        }
    }

    public String g(String str, String str2) {
        String str3 = (String) ((HashMap) this.c).get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    @Override // com.oplus.systemui.plugins.r8.N8
    public float getScaledScrollFactor() {
        return -((NestedScrollView) this.c).getVerticalScrollFactorCompat();
    }

    public String h(String columnName) {
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        Cursor cursor = (Cursor) this.c;
        if (cursor.isClosed()) {
            Ze.c("CursorHelper", "getStringOrNull error, columnName = " + columnName + ", cursor is closed");
            return null;
        }
        int columnIndex = cursor.getColumnIndex(columnName);
        String string = cursor.isNull(columnIndex) ? null : cursor.getString(columnIndex);
        if (string != null && string.length() != 0) {
            return string;
        }
        Ze.c("CursorHelper", "getStringOrNull error, " + columnName + " is null or empty");
        return string;
    }

    public void i(String str, String str2) {
        ((HashMap) this.c).put(str, str2);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0348lh
    public Object m() {
        switch (this.b) {
            case 5:
                Class cls = (Class) this.c;
                try {
                    return AbstractC0133dp.a.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
                }
            default:
                Type type = (Type) this.c;
                if (!(type instanceof ParameterizedType)) {
                    throw new JsonIOException("Invalid EnumMap type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return new EnumMap((Class) type2);
                }
                throw new JsonIOException("Invalid EnumMap type: " + type.toString());
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0152eg
    public void n(MenuC0069bg menuC0069bg, C0180fg c0180fg) {
        T5 t5 = (T5) this.c;
        t5.g.removeCallbacksAndMessages(null);
        ArrayList arrayList = t5.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC0069bg == ((S5) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        t5.g.postAtTime(new R5(0, this, i2 < arrayList.size() ? (S5) arrayList.get(i2) : null, c0180fg, menuC0069bg), menuC0069bg, SystemClock.uptimeMillis() + 200);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0152eg
    public void o(MenuC0069bg menuC0069bg, C0180fg c0180fg) {
        ((T5) this.c).g.removeCallbacksAndMessages(menuC0069bg);
    }

    @Override // com.oplus.systemui.plugins.r8.N8
    public boolean startDifferentialMotionFling(float f) {
        if (f == 0.0f) {
            return false;
        }
        stopDifferentialMotionFling();
        ((NestedScrollView) this.c).k((int) f);
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.N8
    public void stopDifferentialMotionFling() {
        ((NestedScrollView) this.c).e.abortAnimation();
    }

    public String toString() {
        switch (this.b) {
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                return "<" + ((String) this.c) + Typography.greater;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0248i0(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public C0248i0(Cursor cursor) {
        this.b = 7;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.c = cursor;
    }
}
