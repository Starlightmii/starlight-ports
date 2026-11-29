package pantanal.app.bean;

import android.graphics.Bitmap;
import android.util.ArrayMap;
import com.heytap.log.a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ResultData {
    private final String des;
    private ArrayMap<String, Object> extraData;
    private final Bitmap icon;
    private final int importance;
    private Map<String, ? extends Object> interactionData;
    private final boolean isMilestone;
    private boolean isRequestShowPanel;
    private final boolean shouldShow;
    private final String title;
    private String voiceContent;

    public ResultData(Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2, boolean z3, Map<String, ? extends Object> map, String str3, ArrayMap<String, Object> arrayMap) {
        this.icon = bitmap;
        this.title = str;
        this.des = str2;
        this.isMilestone = z;
        this.importance = i;
        this.shouldShow = z2;
        this.isRequestShowPanel = z3;
        this.interactionData = map;
        this.voiceContent = str3;
        this.extraData = arrayMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResultData copy$default(ResultData resultData, Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2, boolean z3, Map map, String str3, ArrayMap arrayMap, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bitmap = resultData.icon;
        }
        if ((i2 & 2) != 0) {
            str = resultData.title;
        }
        if ((i2 & 4) != 0) {
            str2 = resultData.des;
        }
        if ((i2 & 8) != 0) {
            z = resultData.isMilestone;
        }
        if ((i2 & 16) != 0) {
            i = resultData.importance;
        }
        if ((i2 & 32) != 0) {
            z2 = resultData.shouldShow;
        }
        if ((i2 & 64) != 0) {
            z3 = resultData.isRequestShowPanel;
        }
        if ((i2 & 128) != 0) {
            map = resultData.interactionData;
        }
        if ((i2 & 256) != 0) {
            str3 = resultData.voiceContent;
        }
        if ((i2 & 512) != 0) {
            arrayMap = resultData.extraData;
        }
        String str4 = str3;
        ArrayMap arrayMap2 = arrayMap;
        boolean z4 = z3;
        Map map2 = map;
        int i3 = i;
        boolean z5 = z2;
        return resultData.copy(bitmap, str, str2, z, i3, z5, z4, map2, str4, arrayMap2);
    }

    public static /* synthetic */ void getImportance$annotations() {
    }

    public final Bitmap component1() {
        return this.icon;
    }

    public final ArrayMap<String, Object> component10() {
        return this.extraData;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.des;
    }

    public final boolean component4() {
        return this.isMilestone;
    }

    public final int component5() {
        return this.importance;
    }

    public final boolean component6() {
        return this.shouldShow;
    }

    public final boolean component7() {
        return this.isRequestShowPanel;
    }

    public final Map<String, Object> component8() {
        return this.interactionData;
    }

    public final String component9() {
        return this.voiceContent;
    }

    public final ResultData copy(Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2, boolean z3, Map<String, ? extends Object> map, String str3, ArrayMap<String, Object> arrayMap) {
        return new ResultData(bitmap, str, str2, z, i, z2, z3, map, str3, arrayMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultData)) {
            return false;
        }
        ResultData resultData = (ResultData) obj;
        return Intrinsics.areEqual(this.icon, resultData.icon) && Intrinsics.areEqual(this.title, resultData.title) && Intrinsics.areEqual(this.des, resultData.des) && this.isMilestone == resultData.isMilestone && this.importance == resultData.importance && this.shouldShow == resultData.shouldShow && this.isRequestShowPanel == resultData.isRequestShowPanel && Intrinsics.areEqual(this.interactionData, resultData.interactionData) && Intrinsics.areEqual(this.voiceContent, resultData.voiceContent) && Intrinsics.areEqual(this.extraData, resultData.extraData);
    }

    public final String getDes() {
        return this.des;
    }

    public final ArrayMap<String, Object> getExtraData() {
        return this.extraData;
    }

    public final Bitmap getIcon() {
        return this.icon;
    }

    public final int getImportance() {
        return this.importance;
    }

    public final Map<String, Object> getInteractionData() {
        return this.interactionData;
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVoiceContent() {
        return this.voiceContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public int hashCode() {
        Bitmap bitmap = this.icon;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.des;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.isMilestone;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int iC = a.c(this.importance, (iHashCode3 + r3) * 31, 31);
        boolean z2 = this.shouldShow;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i = (iC + r4) * 31;
        boolean z3 = this.isRequestShowPanel;
        int i2 = (i + (z3 ? 1 : z3)) * 31;
        Map<String, ? extends Object> map = this.interactionData;
        int iHashCode4 = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.voiceContent;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayMap<String, Object> arrayMap = this.extraData;
        return iHashCode5 + (arrayMap != null ? arrayMap.hashCode() : 0);
    }

    public final boolean isMilestone() {
        return this.isMilestone;
    }

    public final boolean isRequestShowPanel() {
        return this.isRequestShowPanel;
    }

    public final void setExtraData(ArrayMap<String, Object> arrayMap) {
        this.extraData = arrayMap;
    }

    public final void setInteractionData(Map<String, ? extends Object> map) {
        this.interactionData = map;
    }

    public final void setRequestShowPanel(boolean z) {
        this.isRequestShowPanel = z;
    }

    public final void setVoiceContent(String str) {
        this.voiceContent = str;
    }

    public String toString() {
        return "ResultData(icon=" + this.icon + ", title=" + this.title + ", des=" + this.des + ", isMilestone=" + this.isMilestone + ", importance=" + this.importance + ", shouldShow=" + this.shouldShow + ", isRequestShowPanel=" + this.isRequestShowPanel + ", interactionData=" + this.interactionData + ", voiceContent=" + this.voiceContent + ", extraData=" + this.extraData + ")";
    }

    public /* synthetic */ ResultData(Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2, boolean z3, Map map, String str3, ArrayMap arrayMap, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, str, str2, z, i, z2, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? null : map, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? null : arrayMap);
    }
}
