package com.heytap.nearx.tangramconfig.bean;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import dc.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bB-\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nB%\b\u0016\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\rB?\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006$"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;", "", "progress", "", "(I)V", "reqlist", "", "", "(Ljava/util/List;I)V", "resplist", "(Ljava/util/List;Ljava/util/List;I)V", "productVersion", Fields.PRODUCT_ID, "(ILjava/lang/String;I)V", "reqUpdateList", "respUpdateList", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "getProductId", "()Ljava/lang/String;", "getProductVersion", "()I", "getProgress", "getReqUpdateList", "()Ljava/util/List;", "getRespUpdateList", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CheckupdateInfo {
    private final String productId;
    private final int productVersion;
    private final int progress;
    private final List<String> reqUpdateList;
    private final List<String> respUpdateList;

    public CheckupdateInfo(int i9, String productId, List<String> reqUpdateList, List<String> respUpdateList, int i10) {
        j.g(productId, "productId");
        j.g(reqUpdateList, "reqUpdateList");
        j.g(respUpdateList, "respUpdateList");
        this.productVersion = i9;
        this.productId = productId;
        this.reqUpdateList = reqUpdateList;
        this.respUpdateList = respUpdateList;
        this.progress = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckupdateInfo copy$default(CheckupdateInfo checkupdateInfo, int i9, String str, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = checkupdateInfo.productVersion;
        }
        if ((i11 & 2) != 0) {
            str = checkupdateInfo.productId;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            list = checkupdateInfo.reqUpdateList;
        }
        List list3 = list;
        if ((i11 & 8) != 0) {
            list2 = checkupdateInfo.respUpdateList;
        }
        List list4 = list2;
        if ((i11 & 16) != 0) {
            i10 = checkupdateInfo.progress;
        }
        return checkupdateInfo.copy(i9, str2, list3, list4, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getProductVersion() {
        return this.productVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final List<String> component3() {
        return this.reqUpdateList;
    }

    public final List<String> component4() {
        return this.respUpdateList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    public final CheckupdateInfo copy(int productVersion, String productId, List<String> reqUpdateList, List<String> respUpdateList, int progress) {
        j.g(productId, "productId");
        j.g(reqUpdateList, "reqUpdateList");
        j.g(respUpdateList, "respUpdateList");
        return new CheckupdateInfo(productVersion, productId, reqUpdateList, respUpdateList, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckupdateInfo)) {
            return false;
        }
        CheckupdateInfo checkupdateInfo = (CheckupdateInfo) other;
        return this.productVersion == checkupdateInfo.productVersion && j.b(this.productId, checkupdateInfo.productId) && j.b(this.reqUpdateList, checkupdateInfo.reqUpdateList) && j.b(this.respUpdateList, checkupdateInfo.respUpdateList) && this.progress == checkupdateInfo.progress;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProductVersion() {
        return this.productVersion;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final List<String> getReqUpdateList() {
        return this.reqUpdateList;
    }

    public final List<String> getRespUpdateList() {
        return this.respUpdateList;
    }

    public int hashCode() {
        return Integer.hashCode(this.progress) + ((this.respUpdateList.hashCode() + ((this.reqUpdateList.hashCode() + a.b(Integer.hashCode(this.productVersion) * 31, 31, this.productId)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CheckupdateInfo(productVersion=");
        sb2.append(this.productVersion);
        sb2.append(", productId=");
        sb2.append(this.productId);
        sb2.append(", reqUpdateList=");
        sb2.append(this.reqUpdateList);
        sb2.append(", respUpdateList=");
        sb2.append(this.respUpdateList);
        sb2.append(", progress=");
        return a.g(sb2, this.progress, ')');
    }

    public /* synthetic */ CheckupdateInfo(int i9, String str, List list, List list2, int i10, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0 : i9, (i11 & 2) != 0 ? "" : str, (List<String>) list, (List<String>) list2, (i11 & 16) != 0 ? 0 : i10);
    }

    public /* synthetic */ CheckupdateInfo(int i9, int i10, f fVar) {
        this((i10 & 1) != 0 ? 0 : i9);
    }

    public CheckupdateInfo(int i9) {
        this(0, "", new ArrayList(), new ArrayList(), i9);
    }

    public /* synthetic */ CheckupdateInfo(List list, int i9, int i10, f fVar) {
        this(list, (i10 & 2) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckupdateInfo(List<String> reqlist, int i9) {
        this(0, "", reqlist, new ArrayList(), i9);
        j.g(reqlist, "reqlist");
    }

    public /* synthetic */ CheckupdateInfo(List list, List list2, int i9, int i10, f fVar) {
        this((List<String>) list, (List<String>) list2, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckupdateInfo(List<String> reqlist, List<String> resplist, int i9) {
        this(0, "", reqlist, resplist, i9);
        j.g(reqlist, "reqlist");
        j.g(resplist, "resplist");
    }

    public /* synthetic */ CheckupdateInfo(int i9, String str, int i10, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0 : i9, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckupdateInfo(int i9, String productId, int i10) {
        this(i9, productId, new ArrayList(), new ArrayList(), i10);
        j.g(productId, "productId");
    }
}
