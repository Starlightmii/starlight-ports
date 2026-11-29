package com.oplus.pantanal.plugin.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class HashEntity {
    private final String encryptedHash;
    private final String hash;
    private final String oaepHash;
    private final List<SoHashEntity> soHash;

    public HashEntity(String str, List<SoHashEntity> list, String str2, String str3) {
        this.hash = str;
        this.soHash = list;
        this.encryptedHash = str2;
        this.oaepHash = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HashEntity copy$default(HashEntity hashEntity, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hashEntity.hash;
        }
        if ((i & 2) != 0) {
            list = hashEntity.soHash;
        }
        if ((i & 4) != 0) {
            str2 = hashEntity.encryptedHash;
        }
        if ((i & 8) != 0) {
            str3 = hashEntity.oaepHash;
        }
        return hashEntity.copy(str, list, str2, str3);
    }

    public final String component1() {
        return this.hash;
    }

    public final List<SoHashEntity> component2() {
        return this.soHash;
    }

    public final String component3() {
        return this.encryptedHash;
    }

    public final String component4() {
        return this.oaepHash;
    }

    public final HashEntity copy(String str, List<SoHashEntity> list, String str2, String str3) {
        return new HashEntity(str, list, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HashEntity)) {
            return false;
        }
        HashEntity hashEntity = (HashEntity) obj;
        return Intrinsics.areEqual(this.hash, hashEntity.hash) && Intrinsics.areEqual(this.soHash, hashEntity.soHash) && Intrinsics.areEqual(this.encryptedHash, hashEntity.encryptedHash) && Intrinsics.areEqual(this.oaepHash, hashEntity.oaepHash);
    }

    public final String getEncryptedHash() {
        return this.encryptedHash;
    }

    public final String getHash() {
        return this.hash;
    }

    public final String getOaepHash() {
        return this.oaepHash;
    }

    public final List<SoHashEntity> getSoHash() {
        return this.soHash;
    }

    public int hashCode() {
        String str = this.hash;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SoHashEntity> list = this.soHash;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.encryptedHash;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oaepHash;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "HashEntity(hash=" + this.hash + ", soHash=" + this.soHash + ", encryptedHash=" + this.encryptedHash + ", oaepHash=" + this.oaepHash + ")";
    }

    public /* synthetic */ HashEntity(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
