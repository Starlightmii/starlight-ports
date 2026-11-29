package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.widget.TextView;
import androidx.core.view.t0;
import com.google.android.material.R$styleable;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5502b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f5505g;

    public c(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i9, i6.m mVar, Rect rect) {
        this.f5501a = 0;
        v6.a.g(rect.left);
        v6.a.g(rect.top);
        v6.a.g(rect.right);
        v6.a.g(rect.bottom);
        this.c = rect;
        this.d = colorStateList2;
        this.f5503e = colorStateList;
        this.f5504f = colorStateList3;
        this.f5502b = i9;
        this.f5505g = mVar;
    }

    public static c a(int i9, Context context) {
        v6.a.f("Cannot create a CalendarItemStyle with a styleResId of 0", i9 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, R$styleable.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListP = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListP2 = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListP3 = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        i6.m mVarA = i6.m.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0), new i6.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new c(colorStateListP, colorStateListP2, colorStateListP3, dimensionPixelSize, mVarA, rect);
    }

    public int b() {
        int i9 = this.f5502b;
        if (i9 != -1) {
            return i9;
        }
        return ((((Integer) this.f5503e) == null || ((Integer) this.f5504f) == null || ((Integer) this.f5505g) == null) ? 1 : 0) ^ 1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0299  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232 A[Catch: Exception -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x007e, blocks: (B:7:0x0018, B:9:0x001e, B:13:0x0054, B:15:0x005a, B:28:0x0082, B:18:0x0061, B:20:0x0067, B:23:0x006e, B:25:0x007a, B:29:0x0085, B:32:0x009a, B:34:0x00a0, B:49:0x00ea, B:37:0x00a7, B:39:0x00bb, B:42:0x00c2, B:45:0x00cf, B:47:0x00db, B:48:0x00e7, B:50:0x00ed, B:51:0x010a, B:53:0x0110, B:54:0x011a, B:56:0x0132, B:57:0x013d, B:94:0x0232), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0289  */
    public void c(Object obj) {
        boolean z10;
        Long l4;
        String strOptString;
        Long l10;
        int iE;
        int i9;
        String str = (String) obj;
        Handler handler = ((ya.c) this.f5505g).f13672l;
        if (handler != null) {
            handler.removeCallbacks((ya.b) this.c);
        }
        if (str != null) {
            try {
                if (str.isEmpty()) {
                    ya.c.b((ya.c) this.f5505g, (ArrayList) this.f5503e, ((ArrayList) this.f5504f).size());
                    IpcFailoverManager.b(((ya.c) this.f5505g).f13669i);
                    z10 = false;
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "on ipc success, %s", str);
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BaseAppError.CODE_SUCCESS_INFO);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("fails");
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "map: %s", (HashMap) this.d);
                    if (jSONArrayOptJSONArray != null) {
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString(Constants.ID, null)) != null && !strOptString.isEmpty() && (l10 = (Long) ((HashMap) this.d).get(strOptString)) != null) {
                                arrayList.add(l10);
                            }
                        }
                    }
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "successArr: %s", jSONArrayOptJSONArray);
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "successIds: %s", arrayList);
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                            if (jSONObjectOptJSONObject2 != null) {
                                String strOptString2 = jSONObjectOptJSONObject2.optString(Constants.ID, null);
                                int iOptInt = jSONObjectOptJSONObject2.optInt(CommandMessage.CODE, 3);
                                jSONObjectOptJSONObject2.optString("msg", "");
                                if (strOptString2 != null && !strOptString2.isEmpty() && (l4 = (Long) ((HashMap) this.d).get(strOptString2)) != null) {
                                    List arrayList2 = (List) map.get(Integer.valueOf(iOptInt));
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                        map.put(Integer.valueOf(iOptInt), arrayList2);
                                    }
                                    arrayList2.add(l4);
                                }
                            }
                        }
                    }
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "fail groups: %s", map);
                    ArrayList arrayList3 = new ArrayList((ArrayList) this.f5503e);
                    arrayList3.removeAll(arrayList);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        arrayList3.removeAll((List) it.next());
                    }
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "totals: %s", arrayList3);
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "remainingIds: %s", arrayList3);
                    if (!arrayList.isEmpty()) {
                        ya.c.b((ya.c) this.f5505g, arrayList, arrayList.size());
                    }
                    boolean z11 = false;
                    z10 = false;
                    for (Map.Entry entry : map.entrySet()) {
                        try {
                            Integer num = (Integer) entry.getKey();
                            int iIntValue = num.intValue();
                            List list = (List) entry.getValue();
                            if (list != null && !list.isEmpty()) {
                                ((ya.c) this.f5505g).getClass();
                                if (iIntValue == 601 || iIntValue == 602) {
                                    try {
                                        ((ya.c) this.f5505g).f13666f.f(list);
                                        ya.c cVar = (ya.c) this.f5505g;
                                        cVar.f13670j.u(cVar.f13668h);
                                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "IPC flow-control blocked: code=%s, count=%s, keep pending, appId=%s blocked until next day", null, num, Integer.valueOf(list.size()), ((ya.c) this.f5505g).f13668h);
                                        z10 = true;
                                    } catch (Exception e3) {
                                        e = e3;
                                        z10 = true;
                                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "Parse IPC track result failed, fallback to SUCCESS. raw=%s", e, str);
                                        ya.c.b((ya.c) this.f5505g, (ArrayList) this.f5503e, ((ArrayList) this.f5504f).size());
                                        IpcFailoverManager.b(((ya.c) this.f5505g).f13669i);
                                        ((ya.c) this.f5505g).f13673m.compareAndSet(true, false);
                                        ((ya.c) this.f5505g).f13674n.set(false);
                                        if (z10) {
                                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "Flow control triggered, stop scheduling IPC until next day for appId=%s", null, ((ya.c) this.f5505g).f13668h);
                                            return;
                                        }
                                        iE = ((ya.c) this.f5505g).f13666f.e();
                                        i9 = this.f5502b;
                                        if (i9 <= 0) {
                                        }
                                        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "Still has records remaining, schedule next IPC. finalRemaining=%s, latestPending=%s", Integer.valueOf(i9), Integer.valueOf(iE));
                                        ((ya.c) this.f5505g).e();
                                    }
                                } else {
                                    ya.c.c((ya.c) this.f5505g, list, list.size(), "IPC track partial failed, code=" + iIntValue);
                                    z11 = true;
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        ya.c.c((ya.c) this.f5505g, arrayList3, arrayList3.size(), "IPC track result missing for some ids");
                        z11 = true;
                    }
                    if ((jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) && arrayList3.isEmpty()) {
                        IpcFailoverManager.b(((ya.c) this.f5505g).f13669i);
                        ya.c cVar2 = (ya.c) this.f5505g;
                        int i12 = cVar2.d;
                        if (i12 < 921600) {
                            int iMin = Math.min(307200 + i12, 921600);
                            cVar2.d = iMin;
                            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "IPC body limit recovered: %s -> %s", Integer.valueOf(i12), Integer.valueOf(iMin));
                        }
                    } else if (z11) {
                        ya.c cVar3 = (ya.c) this.f5505g;
                        IpcFailoverManager.a(cVar3.f13665e, cVar3.f13669i, "IPC track partial failure");
                    }
                }
            } catch (Exception e11) {
                e = e11;
                z10 = false;
            }
        } else {
            ya.c.b((ya.c) this.f5505g, (ArrayList) this.f5503e, ((ArrayList) this.f5504f).size());
            IpcFailoverManager.b(((ya.c) this.f5505g).f13669i);
            z10 = false;
        }
        ((ya.c) this.f5505g).f13673m.compareAndSet(true, false);
        ((ya.c) this.f5505g).f13674n.set(false);
        if (z10) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "Flow control triggered, stop scheduling IPC until next day for appId=%s", null, ((ya.c) this.f5505g).f13668h);
            return;
        }
        iE = ((ya.c) this.f5505g).f13666f.e();
        i9 = this.f5502b;
        if (i9 <= 0 || iE > 0) {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "Still has records remaining, schedule next IPC. finalRemaining=%s, latestPending=%s", Integer.valueOf(i9), Integer.valueOf(iE));
            ((ya.c) this.f5505g).e();
        }
    }

    public void d(TextView textView) {
        i6.h hVar = new i6.h();
        i6.h hVar2 = new i6.h();
        i6.m mVar = (i6.m) this.f5505g;
        hVar.setShapeAppearanceModel(mVar);
        hVar2.setShapeAppearanceModel(mVar);
        hVar.m((ColorStateList) this.f5503e);
        hVar.f9808a.f9799j = this.f5502b;
        hVar.invalidateSelf();
        hVar.r((ColorStateList) this.f5504f);
        ColorStateList colorStateList = (ColorStateList) this.d;
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), hVar, hVar2);
        Rect rect = (Rect) this.c;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap weakHashMap = t0.f1408a;
        androidx.core.view.e0.q(textView, insetDrawable);
    }

    public String toString() {
        switch (this.f5501a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("title=");
                sb2.append((String) this.c);
                sb2.append(",message=");
                sb2.append(this.d);
                sb2.append(",kvId=");
                sb2.append((Integer) this.f5503e);
                sb2.append(",brandLogoId=");
                sb2.append((Integer) this.f5504f);
                sb2.append(",versionLogoId=");
                sb2.append((Integer) this.f5505g);
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public c() {
        this.f5501a = 1;
        this.f5502b = -1;
    }

    public c(ya.c cVar, ya.b bVar, HashMap map, ArrayList arrayList, ArrayList arrayList2, int i9) {
        this.f5501a = 2;
        this.f5505g = cVar;
        this.c = bVar;
        this.d = map;
        this.f5503e = arrayList;
        this.f5504f = arrayList2;
        this.f5502b = i9;
    }
}
