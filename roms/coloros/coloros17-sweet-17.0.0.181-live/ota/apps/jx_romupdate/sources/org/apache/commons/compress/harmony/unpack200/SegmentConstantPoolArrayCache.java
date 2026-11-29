package org.apache.commons.compress.harmony.unpack200;

import defpackage.g4;
import defpackage.k3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class SegmentConstantPoolArrayCache {
    protected IdentityHashMap<String[], CachedArray> knownArrays = new IdentityHashMap<>(TarArchiveEntry.MILLIS_PER_SECOND);
    protected String[] lastArray;
    protected List<Integer> lastIndexes;
    protected String lastKey;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class CachedArray {
        int lastKnownSize;
        String[] primaryArray;
        HashMap<String, List<Integer>> primaryTable;

        public CachedArray(String[] strArr) {
            this.primaryArray = strArr;
            this.lastKnownSize = strArr.length;
            this.primaryTable = new HashMap<>(this.lastKnownSize);
            cacheIndexes();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ List lambda$cacheIndexes$0(String str) {
            return new ArrayList();
        }

        public void cacheIndexes() {
            int i = 0;
            while (true) {
                String[] strArr = this.primaryArray;
                if (i >= strArr.length) {
                    return;
                }
                this.primaryTable.computeIfAbsent(strArr[i], new g4(9)).add(Integer.valueOf(i));
                i++;
            }
        }

        public List<Integer> indexesForKey(String str) {
            List<Integer> list = this.primaryTable.get(str);
            return list != null ? list : Collections.EMPTY_LIST;
        }

        public int lastKnownSize() {
            return this.lastKnownSize;
        }
    }

    public boolean arrayIsCached(String[] strArr) {
        CachedArray cachedArray = this.knownArrays.get(strArr);
        return cachedArray != null && cachedArray.lastKnownSize() == strArr.length;
    }

    public void cacheArray(String[] strArr) {
        if (arrayIsCached(strArr)) {
            k3.w("Trying to cache an array that already exists");
        } else {
            this.knownArrays.put(strArr, new CachedArray(strArr));
            this.lastArray = null;
        }
    }

    public List<Integer> indexesForArrayKey(String[] strArr, String str) {
        if (!arrayIsCached(strArr)) {
            cacheArray(strArr);
        }
        if (this.lastArray == strArr && this.lastKey == str) {
            return this.lastIndexes;
        }
        this.lastArray = strArr;
        this.lastKey = str;
        List<Integer> listIndexesForKey = this.knownArrays.get(strArr).indexesForKey(str);
        this.lastIndexes = listIndexesForKey;
        return listIndexesForKey;
    }
}
