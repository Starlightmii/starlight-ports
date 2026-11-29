package pantanal.app.bean;

import com.heytap.log.a;
import com.squareup.moshi.Json;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class CardConvertStrategy {
    private final String extData;
    private final int sourceCardCode;
    private final String strategyId;
    private final int supportEntries;
    private final int targetCardCode;

    public CardConvertStrategy() {
        this(null, 0, 0, 0, null, 31, null);
    }

    public static /* synthetic */ CardConvertStrategy copy$default(CardConvertStrategy cardConvertStrategy, String str, int i, int i2, int i3, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = cardConvertStrategy.strategyId;
        }
        if ((i4 & 2) != 0) {
            i = cardConvertStrategy.sourceCardCode;
        }
        if ((i4 & 4) != 0) {
            i2 = cardConvertStrategy.targetCardCode;
        }
        if ((i4 & 8) != 0) {
            i3 = cardConvertStrategy.supportEntries;
        }
        if ((i4 & 16) != 0) {
            str2 = cardConvertStrategy.extData;
        }
        String str3 = str2;
        int i5 = i2;
        return cardConvertStrategy.copy(str, i, i5, i3, str3);
    }

    public final String component1() {
        return this.strategyId;
    }

    public final int component2() {
        return this.sourceCardCode;
    }

    public final int component3() {
        return this.targetCardCode;
    }

    public final int component4() {
        return this.supportEntries;
    }

    public final String component5() {
        return this.extData;
    }

    public final CardConvertStrategy copy(@Json(name = "strategyId") String strategyId, @Json(name = "sourceCardCode") int i, @Json(name = "targetCardCode") int i2, int i3, @Json(name = "extData") String str) {
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        return new CardConvertStrategy(strategyId, i, i2, i3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardConvertStrategy)) {
            return false;
        }
        CardConvertStrategy cardConvertStrategy = (CardConvertStrategy) obj;
        return Intrinsics.areEqual(this.strategyId, cardConvertStrategy.strategyId) && this.sourceCardCode == cardConvertStrategy.sourceCardCode && this.targetCardCode == cardConvertStrategy.targetCardCode && this.supportEntries == cardConvertStrategy.supportEntries && Intrinsics.areEqual(this.extData, cardConvertStrategy.extData);
    }

    public final String getExtData() {
        return this.extData;
    }

    public final int getSourceCardCode() {
        return this.sourceCardCode;
    }

    public final String getStrategyId() {
        return this.strategyId;
    }

    public final int getSupportEntries() {
        return this.supportEntries;
    }

    public final int getTargetCardCode() {
        return this.targetCardCode;
    }

    public int hashCode() {
        int iC = a.c(this.supportEntries, a.c(this.targetCardCode, a.c(this.sourceCardCode, this.strategyId.hashCode() * 31, 31), 31), 31);
        String str = this.extData;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.strategyId;
        int i = this.sourceCardCode;
        int i2 = this.targetCardCode;
        int i3 = this.supportEntries;
        String str2 = this.extData;
        StringBuilder sbL = a.l(i, "CardConvertStrategy(strategyId=", str, ", sourceCardCode=", ", targetCardCode=");
        a.x(sbL, i2, ", supportEntries=", i3, ", extData=");
        return a.j(sbL, str2, ")");
    }

    public CardConvertStrategy(@Json(name = "strategyId") String strategyId, @Json(name = "sourceCardCode") int i, @Json(name = "targetCardCode") int i2, int i3, @Json(name = "extData") String str) {
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        this.strategyId = strategyId;
        this.sourceCardCode = i;
        this.targetCardCode = i2;
        this.supportEntries = i3;
        this.extData = str;
    }

    public /* synthetic */ CardConvertStrategy(String str, int i, int i2, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? -1 : i, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? -1 : i3, (i4 & 16) != 0 ? "" : str2);
    }
}
