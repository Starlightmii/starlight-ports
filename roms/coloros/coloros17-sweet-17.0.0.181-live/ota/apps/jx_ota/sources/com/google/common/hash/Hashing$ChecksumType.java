package com.google.common.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
enum Hashing$ChecksumType implements p {
    CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing$ChecksumType.1
        @Override // com.google.common.hash.Hashing$ChecksumType, com.google.common.base.e0
        public Checksum get() {
            return new CRC32();
        }
    },
    ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing$ChecksumType.2
        @Override // com.google.common.hash.Hashing$ChecksumType, com.google.common.base.e0
        public Checksum get() {
            return new Adler32();
        }
    };

    public final k hashFunction;

    @Override // com.google.common.base.e0
    public abstract /* synthetic */ Object get();

    Hashing$ChecksumType(String str) {
        this.hashFunction = new ChecksumHashFunction(this, 32, str);
    }
}
