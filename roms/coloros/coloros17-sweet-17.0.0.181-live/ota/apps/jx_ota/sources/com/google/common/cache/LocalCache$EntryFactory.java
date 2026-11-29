package com.google.common.cache;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
enum LocalCache$EntryFactory {
    STRONG { // from class: com.google.common.cache.LocalCache$EntryFactory.1
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            return new a0(k3, i9, r0Var);
        }
    },
    STRONG_ACCESS { // from class: com.google.common.cache.LocalCache$EntryFactory.2
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
            r0 r0VarCopyEntry = super.copyEntry(localCache$Segment, r0Var, r0Var2, k3);
            copyAccessEntry(r0Var, r0VarCopyEntry);
            return r0VarCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            y yVar = new y(k3, i9, r0Var, 0);
            yVar.f6145f = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            yVar.f6146g = localCache$NullEntry;
            yVar.f6147h = localCache$NullEntry;
            return yVar;
        }
    },
    STRONG_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.3
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
            r0 r0VarCopyEntry = super.copyEntry(localCache$Segment, r0Var, r0Var2, k3);
            copyWriteEntry(r0Var, r0VarCopyEntry);
            return r0VarCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            y yVar = new y(k3, i9, r0Var, 1);
            yVar.f6145f = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            yVar.f6146g = localCache$NullEntry;
            yVar.f6147h = localCache$NullEntry;
            return yVar;
        }
    },
    STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.4
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
            r0 r0VarCopyEntry = super.copyEntry(localCache$Segment, r0Var, r0Var2, k3);
            copyAccessEntry(r0Var, r0VarCopyEntry);
            copyWriteEntry(r0Var, r0VarCopyEntry);
            return r0VarCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            z zVar = new z(k3, i9, r0Var);
            zVar.f6148e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            zVar.f6149f = localCache$NullEntry;
            zVar.f6150g = localCache$NullEntry;
            zVar.f6151h = Long.MAX_VALUE;
            zVar.f6152i = localCache$NullEntry;
            zVar.f6153j = localCache$NullEntry;
            return zVar;
        }
    },
    WEAK { // from class: com.google.common.cache.LocalCache$EntryFactory.5
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            return new g0(i9, r0Var, k3, localCache$Segment.keyReferenceQueue);
        }
    },
    WEAK_ACCESS { // from class: com.google.common.cache.LocalCache$EntryFactory.6
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
            r0 r0VarCopyEntry = super.copyEntry(localCache$Segment, r0Var, r0Var2, k3);
            copyAccessEntry(r0Var, r0VarCopyEntry);
            return r0VarCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            e0 e0Var = new e0(localCache$Segment.keyReferenceQueue, k3, i9, r0Var, 0);
            e0Var.f6056e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            e0Var.f6057f = localCache$NullEntry;
            e0Var.f6058g = localCache$NullEntry;
            return e0Var;
        }
    },
    WEAK_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.7
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
            r0 r0VarCopyEntry = super.copyEntry(localCache$Segment, r0Var, r0Var2, k3);
            copyWriteEntry(r0Var, r0VarCopyEntry);
            return r0VarCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            e0 e0Var = new e0(localCache$Segment.keyReferenceQueue, k3, i9, r0Var, 1);
            e0Var.f6056e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            e0Var.f6057f = localCache$NullEntry;
            e0Var.f6058g = localCache$NullEntry;
            return e0Var;
        }
    },
    WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.8
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
            r0 r0VarCopyEntry = super.copyEntry(localCache$Segment, r0Var, r0Var2, k3);
            copyAccessEntry(r0Var, r0VarCopyEntry);
            copyWriteEntry(r0Var, r0VarCopyEntry);
            return r0VarCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var) {
            f0 f0Var = new f0(i9, r0Var, k3, localCache$Segment.keyReferenceQueue);
            f0Var.d = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            f0Var.f6060e = localCache$NullEntry;
            f0Var.f6061f = localCache$NullEntry;
            f0Var.f6062g = Long.MAX_VALUE;
            f0Var.f6063h = localCache$NullEntry;
            f0Var.f6064i = localCache$NullEntry;
            return f0Var;
        }
    };

    static final int ACCESS_MASK = 1;
    static final int WEAK_MASK = 4;
    static final int WRITE_MASK = 2;
    static final LocalCache$EntryFactory[] factories = {STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};

    LocalCache$EntryFactory(m mVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LocalCache$EntryFactory getFactory(LocalCache$Strength localCache$Strength, boolean z10, boolean z11) {
        return factories[((localCache$Strength == LocalCache$Strength.WEAK ? (char) 4 : (char) 0) | (z10 ? 1 : 0) ? 1 : 0) | (z11 ? 2 : 0)];
    }

    public <K, V> void copyAccessEntry(r0 r0Var, r0 r0Var2) {
        r0Var2.setAccessTime(r0Var.getAccessTime());
        r0 previousInAccessQueue = r0Var.getPreviousInAccessQueue();
        Logger logger = m0.B;
        previousInAccessQueue.setNextInAccessQueue(r0Var2);
        r0Var2.setPreviousInAccessQueue(previousInAccessQueue);
        r0 nextInAccessQueue = r0Var.getNextInAccessQueue();
        r0Var2.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(r0Var2);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        r0Var.setNextInAccessQueue(localCache$NullEntry);
        r0Var.setPreviousInAccessQueue(localCache$NullEntry);
    }

    public <K, V> r0 copyEntry(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, r0 r0Var2, K k3) {
        return newEntry(localCache$Segment, k3, r0Var.getHash(), r0Var2);
    }

    public <K, V> void copyWriteEntry(r0 r0Var, r0 r0Var2) {
        r0Var2.setWriteTime(r0Var.getWriteTime());
        r0 previousInWriteQueue = r0Var.getPreviousInWriteQueue();
        Logger logger = m0.B;
        previousInWriteQueue.setNextInWriteQueue(r0Var2);
        r0Var2.setPreviousInWriteQueue(previousInWriteQueue);
        r0 nextInWriteQueue = r0Var.getNextInWriteQueue();
        r0Var2.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(r0Var2);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        r0Var.setNextInWriteQueue(localCache$NullEntry);
        r0Var.setPreviousInWriteQueue(localCache$NullEntry);
    }

    public abstract <K, V> r0 newEntry(LocalCache$Segment<K, V> localCache$Segment, K k3, int i9, r0 r0Var);
}
