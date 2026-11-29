package androidx.appcompat.widget;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.View;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.drs.statistics.agent.CommonAgent;
import com.oplus.drs.statistics.data.CommonBean;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.core.view.a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f688b;
    public boolean c;
    public Object d;

    public a(int i9) {
        this.f687a = i9;
        switch (i9) {
            case 2:
                this.d = new ArrayMap();
                break;
        }
    }

    @Override // androidx.core.view.a1
    public void a() {
        if (this.c) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.d;
        actionBarContextView.f554f = null;
        super/*android.view.View*/.setVisibility(this.f688b);
    }

    @Override // androidx.core.view.a1
    public void b(View view) {
        this.c = true;
    }

    @Override // androidx.core.view.a1
    public void c() {
        super/*android.view.View*/.setVisibility(0);
        this.c = false;
    }

    public void d(Context context) {
        if (!this.c) {
            OTrackContext.createIfNeed("21000", context, null);
            this.c = true;
        }
        for (ib.a aVar : ((ArrayMap) this.d).values()) {
            CommonBean commonBean = new CommonBean(context, "21000", "001", "chatty_event");
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put(ClientDataEntity.COL_APP_ID, String.valueOf(aVar.f9918a));
            arrayMap.put("log_tag", aVar.f9919b);
            arrayMap.put("event_id", aVar.c);
            arrayMap.put("times", String.valueOf(aVar.d));
            commonBean.setLogMap(arrayMap);
            CommonAgent.recordCommon(context, "21000", commonBean);
        }
        this.f688b = 0;
        ((ArrayMap) this.d).clear();
        int i9 = ib.f.d;
        ib.f fVar = ib.e.f9924a;
        synchronized (fVar) {
            try {
                Handler handler = fVar.c;
                if (handler != null) {
                    handler.removeMessages(1);
                } else {
                    fVar.f9926b.remove(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(Object obj) {
        int i9;
        obj.getClass();
        int length = ((Object[]) this.d).length;
        int i10 = this.f688b;
        int i11 = i10 + 1;
        if (i11 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i11 <= length) {
            i9 = length;
        } else {
            i9 = (length >> 1) + length + 1;
            if (i9 < i11) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                i9 = iHighestOneBit + iHighestOneBit;
            }
            if (i9 < 0) {
                i9 = CborTagType.MAX_VALUE;
            }
        }
        if (i9 > length || this.c) {
            this.d = Arrays.copyOf((Object[]) this.d, i9);
            this.c = false;
        }
        Object[] objArr = (Object[]) this.d;
        int i12 = this.f688b;
        this.f688b = i12 + 1;
        objArr[i12] = obj;
    }

    public String toString() {
        switch (this.f687a) {
            case 3:
                StringBuilder sb2 = new StringBuilder("ValidationResult{isValid=");
                sb2.append(this.c);
                sb2.append(", actualSize=");
                sb2.append(this.f688b);
                sb2.append(", reason='");
                return androidx.view.e.p(sb2, (String) this.d, "'}");
            default:
                return super.toString();
        }
    }

    public a(String str, int i9, boolean z10) {
        this.f687a = 3;
        this.c = z10;
        this.f688b = i9;
        this.d = str;
    }

    public a(ActionBarContextView actionBarContextView) {
        this.f687a = 0;
        this.d = actionBarContextView;
        this.c = false;
    }
}
