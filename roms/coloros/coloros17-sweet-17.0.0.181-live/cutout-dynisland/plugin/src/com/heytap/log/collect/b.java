package com.heytap.log.collect;

import android.R;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.heytap.log.Logger;
import com.heytap.log.util.f;
import com.oplus.systemui.plugins.r8.AbstractC0586u4;
import com.oplus.systemui.plugins.r8.C0336l5;
import com.oplus.systemui.plugins.r8.Km;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public boolean a;
    public int b;
    public Object c;
    public Serializable d;
    public Object e;

    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    public void a(int[] iArr, int i) {
        boolean z;
        String str;
        int i2;
        String str2;
        String str3;
        int length = iArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z = false;
                break;
            } else {
                if (iArr[i3] == i) {
                    z = true;
                    break;
                }
                i3++;
            }
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        if (!(z && (this.b & sparseIntArray.get(i)) == 0) && (z || (this.b & sparseIntArray.get(i)) == 0)) {
            return;
        }
        int i4 = this.b & sparseIntArray.get(i);
        String str4 = (String) this.d;
        if ((i4 != 0 && z) || ((this.b & sparseIntArray.get(i)) == 0 && !z)) {
            StringBuilder sb = new StringBuilder("state ");
            switch (i) {
                case 1:
                    str3 = "touch entered #pressed";
                    break;
                case R.attr.state_focused:
                    str3 = "focused";
                    break;
                case R.attr.state_enabled:
                    str3 = "enabled";
                    break;
                case R.attr.state_selected:
                    str3 = "selected";
                    break;
                case R.attr.state_pressed:
                    str3 = "pressed";
                    break;
                case R.attr.state_hovered:
                    str3 = "hovered";
                    break;
                default:
                    str3 = "Unknown";
                    break;
            }
            sb.append(str3);
            sb.append(" not changed: ");
            sb.append(z);
            AbstractC0586u4.d(str4, sb.toString());
            if (i != 1) {
                return;
            }
        }
        boolean z2 = (this.b & sparseIntArray.get(i)) != 0;
        int i5 = this.b;
        int i6 = sparseIntArray.get(i);
        this.b = z ? i6 | i5 : (~i6) & i5;
        C0336l5 c0336l5 = (C0336l5) this.e;
        b bVar = c0336l5.b;
        Km km = c0336l5.e;
        if (i == 16842910) {
            int i7 = bVar.b;
            SparseIntArray sparseIntArray2 = (SparseIntArray) bVar.c;
            str = "touch entered #pressed";
            i2 = R.attr.state_enabled;
            if ((i7 & sparseIntArray2.get(R.attr.state_enabled)) == 0) {
                km.a(0.0f, false);
            }
            StringBuilder sb2 = new StringBuilder("state ");
            switch (i) {
                case 1:
                    str2 = str;
                    break;
                case R.attr.state_focused:
                    str2 = "focused";
                    break;
                case R.attr.state_enabled:
                    str2 = "enabled";
                    break;
                case R.attr.state_selected:
                    str2 = "selected";
                    break;
                case R.attr.state_pressed:
                    str2 = "pressed";
                    break;
                case R.attr.state_hovered:
                    str2 = "hovered";
                    break;
                default:
                    str2 = "Unknown";
                    break;
            }
            sb2.append(str2);
            sb2.append(" changed from ");
            sb2.append(z2);
            sb2.append(" to ");
            sb2.append(z);
            AbstractC0586u4.a(str4, sb2.toString());
        }
        str = "touch entered #pressed";
        i2 = 16842910;
        int i8 = bVar.b;
        SparseIntArray sparseIntArray3 = (SparseIntArray) bVar.c;
        if ((i8 & sparseIntArray3.get(i2)) != 0 && i == 16842908) {
            km.a((bVar.b & sparseIntArray3.get(R.attr.state_focused)) != 0 ? 10000.0f : 0.0f, c0336l5.i);
        }
        StringBuilder sb3 = new StringBuilder("state ");
        switch (i) {
            case 1:
                str2 = str;
                break;
            case R.attr.state_focused:
                str2 = "focused";
                break;
            case R.attr.state_enabled:
                str2 = "enabled";
                break;
            case R.attr.state_selected:
                str2 = "selected";
                break;
            case R.attr.state_pressed:
                str2 = "pressed";
                break;
            case R.attr.state_hovered:
                str2 = "hovered";
                break;
            default:
                str2 = "Unknown";
                break;
        }
        sb3.append(str2);
        sb3.append(" changed from ");
        sb3.append(z2);
        sb3.append(" to ");
        sb3.append(z);
        AbstractC0586u4.a(str4, sb3.toString());
    }

    public void b(Logger logger, String str) {
        if (TextUtils.isEmpty(str)) {
            this.a = false;
            this.b = 0;
            return;
        }
        try {
            f.a().f("hlogcfg_".concat(logger.k.k), str);
            int iOptInt = new JSONObject(str).optInt("discreteLen");
            if (iOptInt == 0) {
                this.a = false;
                f.a().e(0L, (String) this.d);
                return;
            }
            int i = iOptInt * 60000;
            this.b = i;
            if (i < 2000) {
                this.a = false;
                f.a().e(0L, (String) this.d);
                return;
            }
            if (i > 86400000) {
                logger.c("Discrete", "业务设置的离散时间段超过一天 : " + this.b + "毫秒, 不生效，仅提供1天生效");
                this.b = 86400000;
            }
            this.a = true;
        } catch (JSONException unused) {
        }
    }
}
