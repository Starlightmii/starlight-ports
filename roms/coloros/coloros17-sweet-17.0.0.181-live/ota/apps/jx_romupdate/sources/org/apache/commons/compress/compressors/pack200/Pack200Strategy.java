package org.apache.commons.compress.compressors.pack200;

import defpackage.h8;
import defpackage.te;
import defpackage.x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class Pack200Strategy {
    public static final Pack200Strategy IN_MEMORY = new a("IN_MEMORY", 0);
    public static final Pack200Strategy TEMP_FILE = new Pack200Strategy("TEMP_FILE", 1) { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.b
        {
            a aVar = null;
        }

        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public x newStreamBridge() {
            return new te();
        }
    };
    private static final /* synthetic */ Pack200Strategy[] $VALUES = $values();

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final enum a extends Pack200Strategy {
        public a(String str, int i) {
            super(str, i, null);
        }

        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public x newStreamBridge() {
            return new h8();
        }
    }

    private static /* synthetic */ Pack200Strategy[] $values() {
        return new Pack200Strategy[]{IN_MEMORY, TEMP_FILE};
    }

    private Pack200Strategy(String str, int i) {
        super(str, i);
    }

    public static Pack200Strategy valueOf(String str) {
        return (Pack200Strategy) Enum.valueOf(Pack200Strategy.class, str);
    }

    public static Pack200Strategy[] values() {
        return (Pack200Strategy[]) $VALUES.clone();
    }

    public abstract x newStreamBridge();

    public /* synthetic */ Pack200Strategy(String str, int i, a aVar) {
        this(str, i);
    }
}
