package com.oplus.ota.util.livenotice;

import com.heytap.backup.sdk.common.utils.Constants;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class AreaAttr {

    @o7.b("align")
    private final PositionEnum mAlign;

    @o7.b("background")
    private final Res mBackground;

    @o7.b("desc")
    private final String mDesc;

    @o7.b("extra")
    private final String mExtra;

    @o7.b(Constants.MessagerConstants.INTENT_KEY)
    private final IntentRes mIntent;

    public AreaAttr(String str, Res res, IntentRes intentRes, PositionEnum positionEnum, String str2) {
        this.mDesc = str;
        this.mBackground = res;
        this.mIntent = intentRes;
        this.mAlign = positionEnum;
        this.mExtra = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AreaAttr areaAttr = (AreaAttr) obj;
        return Objects.equals(this.mDesc, areaAttr.mDesc) && Objects.equals(this.mBackground, areaAttr.mBackground) && Objects.equals(this.mIntent, areaAttr.mIntent) && this.mAlign == areaAttr.mAlign && Objects.equals(this.mExtra, areaAttr.mExtra);
    }

    public PositionEnum getAlign() {
        return this.mAlign;
    }

    public Res getBackground() {
        return this.mBackground;
    }

    public String getDesc() {
        return this.mDesc;
    }

    public String getExtra() {
        return this.mExtra;
    }

    public IntentRes getIntent() {
        return this.mIntent;
    }

    public int hashCode() {
        return Objects.hash(this.mDesc, this.mBackground, this.mIntent, this.mAlign, this.mExtra);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AreaAttr{desc='");
        sb2.append(this.mDesc);
        sb2.append("', background=");
        sb2.append(this.mBackground);
        sb2.append(", intent=");
        sb2.append(this.mIntent);
        sb2.append(", align=");
        sb2.append(this.mAlign);
        sb2.append(", extra='");
        return androidx.view.e.p(sb2, this.mExtra, "'}");
    }

    public AreaAttr(IntentRes intentRes, Res res, PositionEnum positionEnum) {
        this(null, res, intentRes, positionEnum, null);
    }
}
