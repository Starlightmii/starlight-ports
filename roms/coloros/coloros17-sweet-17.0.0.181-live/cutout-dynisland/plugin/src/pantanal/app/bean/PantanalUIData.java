package pantanal.app.bean;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.Oh;
import com.pantanal.fundation.internal.json.a;
import com.squareup.moshi.FromJson;
import com.squareup.moshi.Json;
import com.squareup.moshi.ToJson;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PantanalUIData {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "UIData";
    private final int cardId;
    private final String cardUniqueKey;
    private final byte[] data;
    private final String extraMsg;
    private final boolean forceChangeCardUI;
    private final HashMap<String, Integer> idMaps;
    private final String layoutName;
    private final String name;
    private SeedlingUIData seedlingUIData;
    private final Integer themeId;
    private final byte[] value;
    private final Long version;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @FromJson
        public final PantanalUIData fromJsonString(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                return (PantanalUIData) a.a(PantanalUIData.class, json);
            } catch (Throwable th) {
                Throwable thA = Result.a(b.a(th));
                if (thA == null) {
                    return null;
                }
                ILog.DefaultImpls.i$default(Oh.b, PantanalUIData.TAG, com.heytap.log.a.B("fromJsonString failed,msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                return null;
            }
        }

        private Companion() {
        }
    }

    public PantanalUIData(@Json(name = "data") byte[] data, @Json(name = "cardId") int i, @Json(name = "idMaps") HashMap<String, Integer> map, @Json(name = "name") String str, @Json(name = StatisticsTrackUtil.KEY_VERSION) Long l, @Json(name = "themeId") Integer num, @Json(name = "value") byte[] bArr, @Json(name = "forceChangeCardUI") boolean z, @Json(name = "layoutName") String layoutName, @Json(name = "extraMsg") String extraMsg, @Json(name = "seedlingUIData") SeedlingUIData seedlingUIData, @Json(name = "cardUniqueKey") String cardUniqueKey) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(layoutName, "layoutName");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        this.data = data;
        this.cardId = i;
        this.idMaps = map;
        this.name = str;
        this.version = l;
        this.themeId = num;
        this.value = bArr;
        this.forceChangeCardUI = z;
        this.layoutName = layoutName;
        this.extraMsg = extraMsg;
        this.seedlingUIData = seedlingUIData;
        this.cardUniqueKey = cardUniqueKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PantanalUIData copy$default(PantanalUIData pantanalUIData, byte[] bArr, int i, HashMap map, String str, Long l, Integer num, byte[] bArr2, boolean z, String str2, String str3, SeedlingUIData seedlingUIData, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bArr = pantanalUIData.data;
        }
        if ((i2 & 2) != 0) {
            i = pantanalUIData.cardId;
        }
        if ((i2 & 4) != 0) {
            map = pantanalUIData.idMaps;
        }
        if ((i2 & 8) != 0) {
            str = pantanalUIData.name;
        }
        if ((i2 & 16) != 0) {
            l = pantanalUIData.version;
        }
        if ((i2 & 32) != 0) {
            num = pantanalUIData.themeId;
        }
        if ((i2 & 64) != 0) {
            bArr2 = pantanalUIData.value;
        }
        if ((i2 & 128) != 0) {
            z = pantanalUIData.forceChangeCardUI;
        }
        if ((i2 & 256) != 0) {
            str2 = pantanalUIData.layoutName;
        }
        if ((i2 & 512) != 0) {
            str3 = pantanalUIData.extraMsg;
        }
        if ((i2 & 1024) != 0) {
            seedlingUIData = pantanalUIData.seedlingUIData;
        }
        if ((i2 & 2048) != 0) {
            str4 = pantanalUIData.cardUniqueKey;
        }
        SeedlingUIData seedlingUIData2 = seedlingUIData;
        String str5 = str4;
        String str6 = str2;
        String str7 = str3;
        byte[] bArr3 = bArr2;
        boolean z2 = z;
        Long l2 = l;
        Integer num2 = num;
        return pantanalUIData.copy(bArr, i, map, str, l2, num2, bArr3, z2, str6, str7, seedlingUIData2, str5);
    }

    public final byte[] component1() {
        return this.data;
    }

    public final String component10() {
        return this.extraMsg;
    }

    public final SeedlingUIData component11() {
        return this.seedlingUIData;
    }

    public final String component12() {
        return this.cardUniqueKey;
    }

    public final int component2() {
        return this.cardId;
    }

    public final HashMap<String, Integer> component3() {
        return this.idMaps;
    }

    public final String component4() {
        return this.name;
    }

    public final Long component5() {
        return this.version;
    }

    public final Integer component6() {
        return this.themeId;
    }

    public final byte[] component7() {
        return this.value;
    }

    public final boolean component8() {
        return this.forceChangeCardUI;
    }

    public final String component9() {
        return this.layoutName;
    }

    public final PantanalUIData copy(@Json(name = "data") byte[] data, @Json(name = "cardId") int i, @Json(name = "idMaps") HashMap<String, Integer> map, @Json(name = "name") String str, @Json(name = StatisticsTrackUtil.KEY_VERSION) Long l, @Json(name = "themeId") Integer num, @Json(name = "value") byte[] bArr, @Json(name = "forceChangeCardUI") boolean z, @Json(name = "layoutName") String layoutName, @Json(name = "extraMsg") String extraMsg, @Json(name = "seedlingUIData") SeedlingUIData seedlingUIData, @Json(name = "cardUniqueKey") String cardUniqueKey) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(layoutName, "layoutName");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        return new PantanalUIData(data, i, map, str, l, num, bArr, z, layoutName, extraMsg, seedlingUIData, cardUniqueKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(PantanalUIData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type pantanal.app.bean.PantanalUIData");
        PantanalUIData pantanalUIData = (PantanalUIData) obj;
        if (!Arrays.equals(this.data, pantanalUIData.data) || this.cardId != pantanalUIData.cardId || !Intrinsics.areEqual(this.idMaps, pantanalUIData.idMaps) || !Intrinsics.areEqual(this.name, pantanalUIData.name) || !Intrinsics.areEqual(this.version, pantanalUIData.version) || !Intrinsics.areEqual(this.themeId, pantanalUIData.themeId)) {
            return false;
        }
        byte[] bArr = this.value;
        if (bArr != null) {
            byte[] bArr2 = pantanalUIData.value;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (pantanalUIData.value != null) {
            return false;
        }
        return this.forceChangeCardUI == pantanalUIData.forceChangeCardUI && Intrinsics.areEqual(this.layoutName, pantanalUIData.layoutName) && Intrinsics.areEqual(this.seedlingUIData, pantanalUIData.seedlingUIData) && Intrinsics.areEqual(this.cardUniqueKey, pantanalUIData.cardUniqueKey);
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final String getCardUniqueKey() {
        return this.cardUniqueKey;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final String getExtraMsg() {
        return this.extraMsg;
    }

    public final boolean getForceChangeCardUI() {
        return this.forceChangeCardUI;
    }

    public final HashMap<String, Integer> getIdMaps() {
        return this.idMaps;
    }

    public final String getLayoutName() {
        return this.layoutName;
    }

    public final String getName() {
        return this.name;
    }

    public final SeedlingUIData getSeedlingUIData() {
        return this.seedlingUIData;
    }

    public final Integer getThemeId() {
        return this.themeId;
    }

    public final byte[] getValue() {
        return this.value;
    }

    public final Long getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.data) * 31) + this.cardId) * 31;
        HashMap<String, Integer> map = this.idMaps;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Long l = this.version;
        int iHashCode4 = (iHashCode3 + (l != null ? l.hashCode() : 0)) * 31;
        Integer num = this.themeId;
        int iIntValue = (iHashCode4 + (num != null ? num.intValue() : 0)) * 31;
        byte[] bArr = this.value;
        int iD = com.heytap.log.a.d((iIntValue + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31, 31, this.forceChangeCardUI);
        String str2 = this.layoutName;
        int iHashCode5 = (iD + (str2 != null ? str2.hashCode() : 0)) * 31;
        SeedlingUIData seedlingUIData = this.seedlingUIData;
        int iHashCode6 = (iHashCode5 + (seedlingUIData != null ? seedlingUIData.hashCode() : 0)) * 31;
        String str3 = this.cardUniqueKey;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setSeedlingUIData(SeedlingUIData seedlingUIData) {
        this.seedlingUIData = seedlingUIData;
    }

    @ToJson
    public final String toJsonString() {
        return a.b(PantanalUIData.class, this);
    }

    public String toString() {
        int i = this.cardId;
        HashMap<String, Integer> map = this.idMaps;
        String str = this.name;
        Long l = this.version;
        Integer num = this.themeId;
        String str2 = this.extraMsg;
        boolean z = this.forceChangeCardUI;
        String str3 = this.layoutName;
        int length = this.data.length;
        byte[] bArr = this.value;
        return "PantanalUIData(cardId=" + i + ", idMaps=" + map + ", name=" + str + ", version=" + l + ", themeId=" + num + ",  extraMsg='" + str2 + "' forceChangeCardUI=" + z + ", layoutName='" + str3 + "',dataSize =" + length + ", valueSize=" + (bArr != null ? Integer.valueOf(bArr.length) : null) + ",seedlingUIData=" + this.seedlingUIData + ",cardUniqueKey=" + this.cardUniqueKey + ",)";
    }

    public /* synthetic */ PantanalUIData(byte[] bArr, int i, HashMap map, String str, Long l, Integer num, byte[] bArr2, boolean z, String str2, String str3, SeedlingUIData seedlingUIData, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, i, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? 1L : l, (i2 & 32) != 0 ? 0 : num, (i2 & 64) != 0 ? null : bArr2, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? "" : str2, (i2 & 512) != 0 ? "" : str3, (i2 & 1024) != 0 ? null : seedlingUIData, (i2 & 2048) != 0 ? "" : str4);
    }
}
