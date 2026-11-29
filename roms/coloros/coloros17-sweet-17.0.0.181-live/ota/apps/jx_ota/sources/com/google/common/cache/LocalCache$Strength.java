package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
enum LocalCache$Strength {
    STRONG { // from class: com.google.common.cache.LocalCache$Strength.1
        @Override // com.google.common.cache.LocalCache$Strength
        public com.google.common.base.n defaultEquivalence() {
            return com.google.common.base.n.equals();
        }

        @Override // com.google.common.cache.LocalCache$Strength
        public <K, V> c0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, V v5, int i9) {
            return i9 == 1 ? new b0(v5) : new j0(v5, i9);
        }
    },
    SOFT { // from class: com.google.common.cache.LocalCache$Strength.2
        @Override // com.google.common.cache.LocalCache$Strength
        public com.google.common.base.n defaultEquivalence() {
            return com.google.common.base.n.identity();
        }

        @Override // com.google.common.cache.LocalCache$Strength
        public <K, V> c0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, V v5, int i9) {
            return i9 == 1 ? new x(localCache$Segment.valueReferenceQueue, v5, r0Var) : new i0(i9, r0Var, v5, localCache$Segment.valueReferenceQueue);
        }
    },
    WEAK { // from class: com.google.common.cache.LocalCache$Strength.3
        @Override // com.google.common.cache.LocalCache$Strength
        public com.google.common.base.n defaultEquivalence() {
            return com.google.common.base.n.identity();
        }

        @Override // com.google.common.cache.LocalCache$Strength
        public <K, V> c0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, V v5, int i9) {
            return i9 == 1 ? new h0(localCache$Segment.valueReferenceQueue, v5, r0Var) : new k0(i9, r0Var, v5, localCache$Segment.valueReferenceQueue);
        }
    };

    LocalCache$Strength(m mVar) {
    }

    public abstract com.google.common.base.n defaultEquivalence();

    public abstract <K, V> c0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, r0 r0Var, V v5, int i9);
}
