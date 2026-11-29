package com.heytap.nearx.tangramconfig.datasource;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.UpdateConfigItem;
import com.heytap.nearx.tangramconfig.datasource.task.SourceDownRet;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/RemoteKitItem;", "", "sourceDownRet", "Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "updateConfigItem", "Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "(Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;)V", "getSourceDownRet", "()Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;", "setSourceDownRet", "(Lcom/heytap/nearx/tangramconfig/datasource/task/SourceDownRet;)V", "getUpdateConfigItem", "()Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;", "setUpdateConfigItem", "(Lcom/heytap/nearx/tangramconfig/bean/UpdateConfigItem;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RemoteKitItem {
    private SourceDownRet sourceDownRet;
    private UpdateConfigItem updateConfigItem;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteKitItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RemoteKitItem copy$default(RemoteKitItem remoteKitItem, SourceDownRet sourceDownRet, UpdateConfigItem updateConfigItem, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            sourceDownRet = remoteKitItem.sourceDownRet;
        }
        if ((i9 & 2) != 0) {
            updateConfigItem = remoteKitItem.updateConfigItem;
        }
        return remoteKitItem.copy(sourceDownRet, updateConfigItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SourceDownRet getSourceDownRet() {
        return this.sourceDownRet;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpdateConfigItem getUpdateConfigItem() {
        return this.updateConfigItem;
    }

    public final RemoteKitItem copy(SourceDownRet sourceDownRet, UpdateConfigItem updateConfigItem) {
        return new RemoteKitItem(sourceDownRet, updateConfigItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteKitItem)) {
            return false;
        }
        RemoteKitItem remoteKitItem = (RemoteKitItem) other;
        return j.b(this.sourceDownRet, remoteKitItem.sourceDownRet) && j.b(this.updateConfigItem, remoteKitItem.updateConfigItem);
    }

    public final SourceDownRet getSourceDownRet() {
        return this.sourceDownRet;
    }

    public final UpdateConfigItem getUpdateConfigItem() {
        return this.updateConfigItem;
    }

    public int hashCode() {
        SourceDownRet sourceDownRet = this.sourceDownRet;
        int iHashCode = (sourceDownRet == null ? 0 : sourceDownRet.hashCode()) * 31;
        UpdateConfigItem updateConfigItem = this.updateConfigItem;
        return iHashCode + (updateConfigItem != null ? updateConfigItem.hashCode() : 0);
    }

    public final void setSourceDownRet(SourceDownRet sourceDownRet) {
        this.sourceDownRet = sourceDownRet;
    }

    public final void setUpdateConfigItem(UpdateConfigItem updateConfigItem) {
        this.updateConfigItem = updateConfigItem;
    }

    public String toString() {
        return "RemoteKitItem(sourceDownRet=" + this.sourceDownRet + ", updateConfigItem=" + this.updateConfigItem + ')';
    }

    public RemoteKitItem(SourceDownRet sourceDownRet, UpdateConfigItem updateConfigItem) {
        this.sourceDownRet = sourceDownRet;
        this.updateConfigItem = updateConfigItem;
    }

    public /* synthetic */ RemoteKitItem(SourceDownRet sourceDownRet, UpdateConfigItem updateConfigItem, int i9, f fVar) {
        this((i9 & 1) != 0 ? null : sourceDownRet, (i9 & 2) != 0 ? null : updateConfigItem);
    }
}
