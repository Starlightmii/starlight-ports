package com.oplus.pantanal.plugin.bean;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SoHashEntity {
    private final String encryptedHash;
    private final String hash;
    private final String oaepHash;
    private final String soName;

    public SoHashEntity(String soName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        this.soName = soName;
        this.hash = str;
        this.encryptedHash = str2;
        this.oaepHash = str3;
    }

    public static /* synthetic */ SoHashEntity copy$default(SoHashEntity soHashEntity, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = soHashEntity.soName;
        }
        if ((i & 2) != 0) {
            str2 = soHashEntity.hash;
        }
        if ((i & 4) != 0) {
            str3 = soHashEntity.encryptedHash;
        }
        if ((i & 8) != 0) {
            str4 = soHashEntity.oaepHash;
        }
        return soHashEntity.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.soName;
    }

    public final String component2() {
        return this.hash;
    }

    public final String component3() {
        return this.encryptedHash;
    }

    public final String component4() {
        return this.oaepHash;
    }

    public final SoHashEntity copy(String soName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        return new SoHashEntity(soName, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SoHashEntity)) {
            return false;
        }
        SoHashEntity soHashEntity = (SoHashEntity) obj;
        return Intrinsics.areEqual(this.soName, soHashEntity.soName) && Intrinsics.areEqual(this.hash, soHashEntity.hash) && Intrinsics.areEqual(this.encryptedHash, soHashEntity.encryptedHash) && Intrinsics.areEqual(this.oaepHash, soHashEntity.oaepHash);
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

    public final String getSoName() {
        return this.soName;
    }

    public int hashCode() {
        int iHashCode = this.soName.hashCode() * 31;
        String str = this.hash;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.encryptedHash;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oaepHash;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.soName;
        String str2 = this.hash;
        String str3 = this.encryptedHash;
        String str4 = this.oaepHash;
        StringBuilder sbM = AbstractC0517rj.m("SoHashEntity(soName=", str, ", hash=", str2, ", encryptedHash=");
        sbM.append(str3);
        sbM.append(", oaepHash=");
        sbM.append(str4);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ SoHashEntity(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
