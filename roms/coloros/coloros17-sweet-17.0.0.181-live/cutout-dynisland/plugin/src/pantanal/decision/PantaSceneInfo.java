package pantanal.decision;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes2.dex */
public final class PantaSceneInfo {
    private final int cardSleeveType;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private int combinationStrategy;
    private final long createTime;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private int expectSceneCnt;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private long focusTime;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private boolean forceGuaranteed;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private boolean homeFlag;
    private final long sceneID;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private int sceneLevel;
    private final float score;
    private final List<ServiceInfo> serviceList;
    private boolean shouldFocus;
    private final long updateTime;

    public PantaSceneInfo(long j, int i, List<ServiceInfo> serviceList, long j2, long j3, float f, boolean z, int i2, boolean z2, int i3, long j4, int i4, boolean z3) {
        Intrinsics.checkNotNullParameter(serviceList, "serviceList");
        this.sceneID = j;
        this.cardSleeveType = i;
        this.serviceList = serviceList;
        this.createTime = j2;
        this.updateTime = j3;
        this.score = f;
        this.shouldFocus = z;
        this.expectSceneCnt = i2;
        this.homeFlag = z2;
        this.sceneLevel = i3;
        this.focusTime = j4;
        this.combinationStrategy = i4;
        this.forceGuaranteed = z3;
    }

    public final long component1() {
        return this.sceneID;
    }

    public final int component10() {
        return this.sceneLevel;
    }

    public final long component11() {
        return this.focusTime;
    }

    public final int component12() {
        return this.combinationStrategy;
    }

    public final boolean component13() {
        return this.forceGuaranteed;
    }

    public final int component2() {
        return this.cardSleeveType;
    }

    public final List<ServiceInfo> component3() {
        return this.serviceList;
    }

    public final long component4() {
        return this.createTime;
    }

    public final long component5() {
        return this.updateTime;
    }

    public final float component6() {
        return this.score;
    }

    public final boolean component7() {
        return this.shouldFocus;
    }

    public final int component8() {
        return this.expectSceneCnt;
    }

    public final boolean component9() {
        return this.homeFlag;
    }

    public final PantaSceneInfo copy(long j, int i, List<ServiceInfo> serviceList, long j2, long j3, float f, boolean z, int i2, boolean z2, int i3, long j4, int i4, boolean z3) {
        Intrinsics.checkNotNullParameter(serviceList, "serviceList");
        return new PantaSceneInfo(j, i, serviceList, j2, j3, f, z, i2, z2, i3, j4, i4, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PantaSceneInfo)) {
            return false;
        }
        PantaSceneInfo pantaSceneInfo = (PantaSceneInfo) obj;
        return this.sceneID == pantaSceneInfo.sceneID && this.cardSleeveType == pantaSceneInfo.cardSleeveType && Intrinsics.areEqual(this.serviceList, pantaSceneInfo.serviceList) && this.createTime == pantaSceneInfo.createTime && this.updateTime == pantaSceneInfo.updateTime && Float.compare(this.score, pantaSceneInfo.score) == 0 && this.shouldFocus == pantaSceneInfo.shouldFocus && this.expectSceneCnt == pantaSceneInfo.expectSceneCnt && this.homeFlag == pantaSceneInfo.homeFlag && this.sceneLevel == pantaSceneInfo.sceneLevel && this.focusTime == pantaSceneInfo.focusTime && this.combinationStrategy == pantaSceneInfo.combinationStrategy && this.forceGuaranteed == pantaSceneInfo.forceGuaranteed;
    }

    public final int getCardSleeveType() {
        return this.cardSleeveType;
    }

    public final int getCombinationStrategy() {
        return this.combinationStrategy;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getExpectSceneCnt() {
        return this.expectSceneCnt;
    }

    public final long getFocusTime() {
        return this.focusTime;
    }

    public final boolean getForceGuaranteed() {
        return this.forceGuaranteed;
    }

    public final boolean getHomeFlag() {
        return this.homeFlag;
    }

    public final String getReportSceneInfo() {
        StringBuffer stringBuffer = new StringBuffer("(sceneID=");
        stringBuffer.append(this.sceneID);
        stringBuffer.append(",services=");
        Iterator<T> it = this.serviceList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((ServiceInfo) it.next()).getCardSizeListDesc());
        }
        stringBuffer.append(')');
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "serviceBuilder.toString()");
        return string;
    }

    public final long getSceneID() {
        return this.sceneID;
    }

    public final int getSceneLevel() {
        return this.sceneLevel;
    }

    public final float getScore() {
        return this.score;
    }

    public final List<ServiceInfo> getServiceList() {
        return this.serviceList;
    }

    public final boolean getShouldFocus() {
        return this.shouldFocus;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public int hashCode() {
        int iB = a.b(this.score, AbstractC0517rj.c(this.updateTime, AbstractC0517rj.c(this.createTime, (this.serviceList.hashCode() + a.c(this.cardSleeveType, Long.hashCode(this.sceneID) * 31, 31)) * 31, 31), 31), 31);
        boolean z = this.shouldFocus;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iC = a.c(this.expectSceneCnt, (iB + r2) * 31, 31);
        boolean z2 = this.homeFlag;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iC2 = a.c(this.combinationStrategy, AbstractC0517rj.c(this.focusTime, a.c(this.sceneLevel, (iC + r3) * 31, 31), 31), 31);
        boolean z3 = this.forceGuaranteed;
        return iC2 + (z3 ? 1 : z3);
    }

    public final void setCombinationStrategy(int i) {
        this.combinationStrategy = i;
    }

    public final void setExpectSceneCnt(int i) {
        this.expectSceneCnt = i;
    }

    public final void setFocusTime(long j) {
        this.focusTime = j;
    }

    public final void setForceGuaranteed(boolean z) {
        this.forceGuaranteed = z;
    }

    public final void setHomeFlag(boolean z) {
        this.homeFlag = z;
    }

    public final void setSceneLevel(int i) {
        this.sceneLevel = i;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
    }

    public String toString() {
        return "PantaSceneInfo(sceneID=" + this.sceneID + ",sceneLevel = " + this.sceneLevel + ",score = " + this.score + ",homeFlag = " + this.homeFlag + ",shouldFocus=" + this.shouldFocus + ",expectSceneCnt = " + this.expectSceneCnt + ",combinationStrategy = " + this.combinationStrategy + ",forceGuaranteed = " + this.forceGuaranteed + ",focusTime=" + this.focusTime + ",createTime=" + this.createTime + ", updateTime=" + this.updateTime + ",cardSleeveType='" + this.cardSleeveType + "', serviceList=\n" + this.serviceList + ")";
    }

    public /* synthetic */ PantaSceneInfo(long j, int i, List list, long j2, long j3, float f, boolean z, int i2, boolean z2, int i3, long j4, int i4, boolean z3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i5 & 2) != 0 ? 0 : i, list, j2, j3, (i5 & 32) != 0 ? -1.0f : f, (i5 & 64) != 0 ? false : z, (i5 & 128) != 0 ? 1 : i2, (i5 & 256) != 0 ? false : z2, (i5 & 512) != 0 ? 0 : i3, (i5 & 1024) != 0 ? 0L : j4, (i5 & 2048) != 0 ? 0 : i4, (i5 & 4096) != 0 ? false : z3);
    }
}
