package com.pantanal.server.content.recommendlist;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0491qk;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class SceneInfo {
    public static final C0491qk Companion = new C0491qk();
    public static final long SCENE_DEFAULT = 24000000;
    public static final int SCENE_STATE_NEW = 0;
    public static final int SCENE_STATE_UNCHANGED = 2;
    public static final int SCENE_STATE_UPDATE = 1;
    private final int cardSleeveType;
    private int combinationStrategy;
    private long createTime;
    private int expectSceneCnt;
    private long focusTime;
    private boolean forceGuaranteed;
    private boolean homeFlag;
    private final long sceneId;
    private int sceneLevel;
    private float score;
    private final List<ServiceInfo> serviceList;
    private boolean shouldFocus;
    private int status;
    private long updateTime;
    private int weight;

    public SceneInfo(long j, int i, List<ServiceInfo> serviceList, long j2, long j3, int i2, int i3, float f, boolean z, long j4, int i4, int i5, boolean z2, int i6, boolean z3) {
        Intrinsics.checkNotNullParameter(serviceList, "serviceList");
        this.sceneId = j;
        this.cardSleeveType = i;
        this.serviceList = serviceList;
        this.createTime = j2;
        this.updateTime = j3;
        this.weight = i2;
        this.status = i3;
        this.score = f;
        this.shouldFocus = z;
        this.focusTime = j4;
        this.expectSceneCnt = i4;
        this.combinationStrategy = i5;
        this.homeFlag = z2;
        this.sceneLevel = i6;
        this.forceGuaranteed = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SceneInfo copy$default(SceneInfo sceneInfo, long j, int i, List list, long j2, long j3, int i2, int i3, float f, boolean z, long j4, int i4, int i5, boolean z2, int i6, boolean z3, int i7, Object obj) {
        long j5 = (i7 & 1) != 0 ? sceneInfo.sceneId : j;
        return sceneInfo.copy(j5, (i7 & 2) != 0 ? sceneInfo.cardSleeveType : i, (i7 & 4) != 0 ? sceneInfo.serviceList : list, (i7 & 8) != 0 ? sceneInfo.createTime : j2, (i7 & 16) != 0 ? sceneInfo.updateTime : j3, (i7 & 32) != 0 ? sceneInfo.weight : i2, (i7 & 64) != 0 ? sceneInfo.status : i3, (i7 & 128) != 0 ? sceneInfo.score : f, (i7 & 256) != 0 ? sceneInfo.shouldFocus : z, (i7 & 512) != 0 ? sceneInfo.focusTime : j4, (i7 & 1024) != 0 ? sceneInfo.expectSceneCnt : i4, (i7 & 2048) != 0 ? sceneInfo.combinationStrategy : i5, (i7 & 4096) != 0 ? sceneInfo.homeFlag : z2, (i7 & 8192) != 0 ? sceneInfo.sceneLevel : i6, (i7 & 16384) != 0 ? sceneInfo.forceGuaranteed : z3);
    }

    public final long component1() {
        return this.sceneId;
    }

    public final long component10() {
        return this.focusTime;
    }

    public final int component11() {
        return this.expectSceneCnt;
    }

    public final int component12() {
        return this.combinationStrategy;
    }

    public final boolean component13() {
        return this.homeFlag;
    }

    public final int component14() {
        return this.sceneLevel;
    }

    public final boolean component15() {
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

    public final int component6() {
        return this.weight;
    }

    public final int component7() {
        return this.status;
    }

    public final float component8() {
        return this.score;
    }

    public final boolean component9() {
        return this.shouldFocus;
    }

    public final SceneInfo copy(long j, int i, List<ServiceInfo> serviceList, long j2, long j3, int i2, int i3, float f, boolean z, long j4, int i4, int i5, boolean z2, int i6, boolean z3) {
        Intrinsics.checkNotNullParameter(serviceList, "serviceList");
        return new SceneInfo(j, i, serviceList, j2, j3, i2, i3, f, z, j4, i4, i5, z2, i6, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneInfo)) {
            return false;
        }
        SceneInfo sceneInfo = (SceneInfo) obj;
        return this.sceneId == sceneInfo.sceneId && this.cardSleeveType == sceneInfo.cardSleeveType && Intrinsics.areEqual(this.serviceList, sceneInfo.serviceList) && this.createTime == sceneInfo.createTime && this.updateTime == sceneInfo.updateTime && this.weight == sceneInfo.weight && this.status == sceneInfo.status && Intrinsics.areEqual((Object) Float.valueOf(this.score), (Object) Float.valueOf(sceneInfo.score)) && this.shouldFocus == sceneInfo.shouldFocus && this.focusTime == sceneInfo.focusTime && this.expectSceneCnt == sceneInfo.expectSceneCnt && this.combinationStrategy == sceneInfo.combinationStrategy && this.homeFlag == sceneInfo.homeFlag && this.sceneLevel == sceneInfo.sceneLevel && this.forceGuaranteed == sceneInfo.forceGuaranteed;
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

    public final long getSceneId() {
        return this.sceneId;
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

    public final int getStatus() {
        return this.status;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final int getWeight() {
        return this.weight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public int hashCode() {
        int iB = a.b(this.score, a.c(this.status, a.c(this.weight, AbstractC0517rj.c(this.updateTime, AbstractC0517rj.c(this.createTime, (this.serviceList.hashCode() + a.c(this.cardSleeveType, Long.hashCode(this.sceneId) * 31, 31)) * 31, 31), 31), 31), 31), 31);
        boolean z = this.shouldFocus;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iC = a.c(this.combinationStrategy, a.c(this.expectSceneCnt, AbstractC0517rj.c(this.focusTime, (iB + r2) * 31, 31), 31), 31);
        boolean z2 = this.homeFlag;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iC2 = a.c(this.sceneLevel, (iC + r3) * 31, 31);
        boolean z3 = this.forceGuaranteed;
        return iC2 + (z3 ? 1 : z3);
    }

    public final void setCombinationStrategy(int i) {
        this.combinationStrategy = i;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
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

    public final void setScore(float f) {
        this.score = f;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public String toString() {
        return "SceneInfo(sceneId=" + this.sceneId + ", cardSleeveType=" + this.cardSleeveType + ", serviceList=" + this.serviceList + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ", weight=" + this.weight + ", status=" + this.status + ", score=" + this.score + ", shouldFocus=" + this.shouldFocus + ", focusTime=" + this.focusTime + ", expectSceneCnt=" + this.expectSceneCnt + ", combinationStrategy=" + this.combinationStrategy + ", homeFlag=" + this.homeFlag + ", sceneLevel=" + this.sceneLevel + ", forceGuaranteed=" + this.forceGuaranteed + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SceneInfo(long j, int i, List list, long j2, long j3, int i2, int i3, float f, boolean z, long j4, int i4, int i5, boolean z2, int i6, boolean z3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        long jCurrentTimeMillis = (i7 & 8) != 0 ? System.currentTimeMillis() : j2;
        this(j, i, list, jCurrentTimeMillis, (i7 & 16) != 0 ? jCurrentTimeMillis : j3, (i7 & 32) != 0 ? 1 : i2, (i7 & 64) != 0 ? 0 : i3, (i7 & 128) != 0 ? -1.0f : f, (i7 & 256) != 0 ? false : z, j4, (i7 & 1024) != 0 ? 1 : i4, (i7 & 2048) != 0 ? 0 : i5, (i7 & 4096) != 0 ? false : z2, (i7 & 8192) != 0 ? 0 : i6, (i7 & 16384) != 0 ? false : z3);
    }
}
