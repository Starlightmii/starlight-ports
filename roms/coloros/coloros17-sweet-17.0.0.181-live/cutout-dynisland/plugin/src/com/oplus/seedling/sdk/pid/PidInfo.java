package com.oplus.seedling.sdk.pid;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PidInfo implements Serializable {
    public static final Companion Companion = new Companion(null);
    private static final long serialVersionUID = -252;
    private final HashMap<String, Object> extras;
    private HashMap<String, HashSet<Integer>> hostPidMap;
    private HashSet<Integer> umsPidSet;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PidInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PidInfo copy$default(PidInfo pidInfo, HashMap map, HashSet hashSet, HashMap map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = pidInfo.hostPidMap;
        }
        if ((i & 2) != 0) {
            hashSet = pidInfo.umsPidSet;
        }
        if ((i & 4) != 0) {
            map2 = pidInfo.extras;
        }
        return pidInfo.copy(map, hashSet, map2);
    }

    public final HashMap<String, HashSet<Integer>> component1() {
        return this.hostPidMap;
    }

    public final HashSet<Integer> component2() {
        return this.umsPidSet;
    }

    public final HashMap<String, Object> component3() {
        return this.extras;
    }

    public final PidInfo copy(HashMap<String, HashSet<Integer>> hostPidMap, HashSet<Integer> umsPidSet, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(hostPidMap, "hostPidMap");
        Intrinsics.checkNotNullParameter(umsPidSet, "umsPidSet");
        return new PidInfo(hostPidMap, umsPidSet, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PidInfo)) {
            return false;
        }
        PidInfo pidInfo = (PidInfo) obj;
        return Intrinsics.areEqual(this.hostPidMap, pidInfo.hostPidMap) && Intrinsics.areEqual(this.umsPidSet, pidInfo.umsPidSet) && Intrinsics.areEqual(this.extras, pidInfo.extras);
    }

    public final HashMap<String, Object> getExtras() {
        return this.extras;
    }

    public final HashMap<String, HashSet<Integer>> getHostPidMap() {
        return this.hostPidMap;
    }

    public final HashSet<Integer> getUmsPidSet() {
        return this.umsPidSet;
    }

    public int hashCode() {
        int iHashCode = (this.umsPidSet.hashCode() + (this.hostPidMap.hashCode() * 31)) * 31;
        HashMap<String, Object> map = this.extras;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final void setHostPidMap(HashMap<String, HashSet<Integer>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.hostPidMap = map;
    }

    public final void setUmsPidSet(HashSet<Integer> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.umsPidSet = hashSet;
    }

    public String toString() {
        return "PidInfo(hostPidMap=" + this.hostPidMap + ", umsPidSet=" + this.umsPidSet + ", extras=" + this.extras + ")";
    }

    public PidInfo(HashMap<String, HashSet<Integer>> hostPidMap, HashSet<Integer> umsPidSet, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(hostPidMap, "hostPidMap");
        Intrinsics.checkNotNullParameter(umsPidSet, "umsPidSet");
        this.hostPidMap = hostPidMap;
        this.umsPidSet = umsPidSet;
        this.extras = map;
    }

    public /* synthetic */ PidInfo(HashMap map, HashSet hashSet, HashMap map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : map, (i & 2) != 0 ? new HashSet() : hashSet, (i & 4) != 0 ? null : map2);
    }
}
