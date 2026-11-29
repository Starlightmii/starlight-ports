package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.util.PackUtil;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Argon2 {
    private static final int ARGON2_ADDRESSES_IN_BLOCK = 128;
    private static final int ARGON2_BLOCK_SIZE = 1024;
    private static final int ARGON2_SYNC_POINTS = 4;
    private static final long M32L = 4294967295L;
    private static final int MAX_PARALLELISM = 16777216;
    private static final int MIN_ITERATIONS = 1;
    private static final int MIN_OUT_LEN = 4;
    private static final int MIN_PARALLELISM = 1;
    private static final int MIN_SALT_LENGTH = 8;
    private static final byte[] ZERO_BYTES = new byte[4];
    private int mLaneLength;
    private Block[][] mMemory;
    private int mMemoryBlocksSize;
    private Argon2Parameters mParameters;
    private int mSegmentSize;
    private byte[] mTmpBlockBytes;
    private byte[] mFillFirstZeroBlocks = new byte[72];
    private byte[] mFillFirstOneBlocks = new byte[72];

    public enum Argon2TypeEnum {
        ARGON2_D(0),
        ARGON2_I(1),
        ARGON2_ID(2);

        private final int value;

        Argon2TypeEnum(int i9) {
            this.value = i9;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class Block {
        private static final int ARGON2_QWORDS_IN_BLOCK = 128;
        private final long[] value = new long[ARGON2_QWORDS_IN_BLOCK];

        public void clear() {
            Arrays.fill(this.value, 0L);
        }

        public void copyBlock(Block block) {
            System.arraycopy(block.value, 0, this.value, 0, ARGON2_QWORDS_IN_BLOCK);
        }

        public void fromBytes(byte[] bArr) {
            if (bArr.length < 1024) {
                throw new IllegalArgumentException("input shorter than block size");
            }
            PackUtil.littleEndianToLongs(bArr, 0, this.value);
        }

        public void toBytes(byte[] bArr) {
            if (bArr.length < 1024) {
                throw new IllegalArgumentException("output shorter than block size");
            }
            PackUtil.longToLittleEndian(this.value, bArr, 0);
        }

        public void xor(Block block, Block block2) {
            for (int i9 = 0; i9 < ARGON2_QWORDS_IN_BLOCK; i9++) {
                this.value[i9] = block.value[i9] ^ block2.value[i9];
            }
        }

        public void xorWithOutput(Block block, Block block2) {
            for (int i9 = 0; i9 < ARGON2_QWORDS_IN_BLOCK; i9++) {
                long[] jArr = this.value;
                jArr[i9] = (block.value[i9] ^ block2.value[i9]) ^ jArr[i9];
            }
        }
    }

    public static class FillBlock {
        Block addressBlock;
        Block inputBlock;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Block f3047r;
        Block temp;

        private FillBlock() {
            this.temp = new Block();
            this.f3047r = new Block();
            this.addressBlock = new Block();
            this.inputBlock = new Block();
        }

        public void G(Block block, Block block2, Block block3) {
            G0(block, block2);
            block3.xor(this.f3047r, this.temp);
        }

        public void G0(Block block, Block block2) {
            this.f3047r.xor(block, block2);
            this.temp.copyBlock(this.f3047r);
            for (int i9 = 0; i9 < 8; i9++) {
                Argon2.rowWiseP(this.temp.value, i9 * 16);
            }
            for (int i10 = 0; i10 < 8; i10++) {
                Argon2.columnWiseP(this.temp.value, i10 * 2);
            }
        }

        public void GWithXorOutput(Block block, Block block2, Block block3) {
            G0(block, block2);
            block3.xorWithOutput(this.f3047r, this.temp);
        }

        public void GWithoutX(Block block, Block block2) {
            this.temp.copyBlock(block);
            for (int i9 = 0; i9 < 8; i9++) {
                Argon2.rowWiseP(this.temp.value, i9 * 16);
            }
            for (int i10 = 0; i10 < 8; i10++) {
                Argon2.columnWiseP(this.temp.value, i10 * 2);
            }
            block2.xor(block, this.temp);
        }
    }

    public static class Position {
        int lane;
        int pass;
        int slice;

        private Position() {
        }
    }

    private static void GB(long[] jArr, int i9, int i10, int i11, int i12) {
        quarterRoundGB(jArr, i9, i10, i12, 32);
        quarterRoundGB(jArr, i11, i12, i10, 24);
        quarterRoundGB(jArr, i9, i10, i12, 16);
        quarterRoundGB(jArr, i11, i12, i10, 63);
    }

    private static void addByteString(byte[] bArr, Blake2bDigest blake2bDigest, byte[] bArr2) {
        if (bArr2 == null) {
            blake2bDigest.update(ZERO_BYTES);
            return;
        }
        PackUtil.intToLittleEndian(bArr2.length, bArr, 0);
        blake2bDigest.update(bArr);
        blake2bDigest.update(bArr2);
    }

    private static void addInteger(byte[] bArr, Blake2bDigest blake2bDigest, int i9) {
        PackUtil.intToLittleEndian(i9, bArr, 0);
        blake2bDigest.update(bArr);
    }

    private void argon2(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9, int i10) {
        if (i10 < 4) {
            throw new IllegalArgumentException("output length less than 4");
        }
        byte[] bArr4 = bArr != null ? (byte[]) bArr.clone() : null;
        if (bArr2 == null) {
            throw new NullPointerException("the salt parameter must be non-null");
        }
        if (bArr2.length < 8) {
            throw new IllegalArgumentException("Salt must be at least 8 bytes long");
        }
        byte[] bArrInitializeH0 = initializeH0(bArr4, (byte[]) bArr2.clone(), i10);
        byte[] bArr5 = this.mTmpBlockBytes;
        if (bArr5 == null) {
            this.mTmpBlockBytes = new byte[1024];
        } else {
            Arrays.fill(bArr5, (byte) 0);
        }
        fillFirstBlocks(bArrInitializeH0, this.mTmpBlockBytes);
        fillMemoryBlocks();
        fillLastBlocks().toBytes(this.mTmpBlockBytes);
        hash(this.mTmpBlockBytes, bArr3, i9, i10);
        reset();
    }

    private static int ceil(int i9, int i10) {
        return ((i9 + i10) - 1) / i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void columnWiseP(long[] jArr, int i9) {
        int i10 = 32 + i9;
        int i11 = 64 + i9;
        int i12 = 96 + i9;
        GB(jArr, i9, i10, i11, i12);
        int i13 = i9 + 1;
        int i14 = i9 + 33;
        int i15 = i9 + 65;
        int i16 = i9 + 97;
        GB(jArr, i13, i14, i15, i16);
        int i17 = i9 + 16;
        int i18 = i9 + 48;
        int i19 = i9 + 80;
        int i20 = i9 + 112;
        GB(jArr, i17, i18, i19, i20);
        int i21 = i9 + 17;
        int i22 = i9 + 49;
        int i23 = i9 + 81;
        int i24 = i9 + 113;
        GB(jArr, i21, i22, i23, i24);
        GB(jArr, i9, i14, i19, i24);
        GB(jArr, i13, i18, i23, i12);
        GB(jArr, i17, i22, i11, i16);
        GB(jArr, i21, i10, i15, i20);
    }

    private void doInit() {
        int parallelism = this.mParameters.getParallelism() * 4;
        int memorySizeKB = (this.mParameters.getMemorySizeKB() / parallelism) * parallelism;
        this.mMemoryBlocksSize = memorySizeKB;
        int parallelism2 = memorySizeKB / this.mParameters.getParallelism();
        this.mLaneLength = parallelism2;
        this.mSegmentSize = parallelism2 / 4;
        initMemory();
    }

    private void fillFirstBlocks(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.mFillFirstZeroBlocks;
        if (bArr3 == null) {
            this.mFillFirstZeroBlocks = new byte[72];
        } else {
            Arrays.fill(bArr3, (byte) 0);
        }
        byte[] bArr4 = this.mFillFirstOneBlocks;
        if (bArr4 == null) {
            this.mFillFirstOneBlocks = new byte[72];
        } else {
            Arrays.fill(bArr4, (byte) 0);
        }
        byte[] bArr5 = this.mFillFirstZeroBlocks;
        byte[] bArr6 = this.mFillFirstOneBlocks;
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        PackUtil.intToLittleEndian(0, bArr5, bArr.length);
        PackUtil.intToLittleEndian(1, bArr6, bArr.length);
        byte[] bArr7 = new byte[4];
        for (int i9 = 0; i9 < this.mParameters.getParallelism(); i9++) {
            PackUtil.intToLittleEndian(i9, bArr7, 0);
            System.arraycopy(bArr7, 0, bArr5, bArr.length + 4, 4);
            System.arraycopy(bArr7, 0, bArr6, bArr.length + 4, 4);
            hash(bArr5, bArr2, 0, 1024);
            this.mMemory[i9][0].fromBytes(bArr2);
            hash(bArr6, bArr2, 0, 1024);
            this.mMemory[i9][1].fromBytes(bArr2);
        }
    }

    private Block fillLastBlocks() {
        Block block = this.mMemory[0][this.mLaneLength - 1];
        for (int i9 = 1; i9 < this.mParameters.getParallelism(); i9++) {
            block.xor(block, this.mMemory[i9][this.mLaneLength - 1]);
        }
        return block;
    }

    private void fillMemoryBlocks() {
        Position position = new Position();
        FillBlock fillBlock = new FillBlock();
        for (int i9 = 0; i9 < this.mParameters.getIterations(); i9++) {
            position.pass = i9;
            for (int i10 = 0; i10 < 4; i10++) {
                position.slice = i10;
                for (int i11 = 0; i11 < this.mParameters.getParallelism(); i11++) {
                    position.lane = i11;
                    fillBlock.inputBlock.clear();
                    fillBlock.addressBlock.clear();
                    fillSegment(fillBlock, position);
                }
            }
        }
    }

    private void fillSegment(FillBlock fillBlock, Position position) {
        long j2;
        Block block = new Block();
        boolean zIsAsArgon2i = isAsArgon2i(position);
        if (zIsAsArgon2i) {
            getZ(position, fillBlock.inputBlock);
            if (position.pass == 0 && position.slice == 0) {
                nextAddresses(fillBlock, block);
            }
        }
        int startingIndex = getStartingIndex(position);
        int i9 = (this.mSegmentSize * position.slice) + startingIndex;
        int i10 = i9 == 0 ? this.mLaneLength - 1 : i9 - 1;
        Block[] blockArr = this.mMemory[position.lane];
        int i11 = startingIndex;
        int i12 = i9;
        int i13 = i10;
        while (i11 < this.mSegmentSize) {
            if (zIsAsArgon2i) {
                int i14 = i11 % ARGON2_ADDRESSES_IN_BLOCK;
                if (i14 == 0) {
                    nextAddresses(fillBlock, block);
                }
                j2 = fillBlock.addressBlock.value[i14];
            } else {
                j2 = blockArr[i13].value[0];
            }
            long j3 = j2 & M32L;
            int refLane = getRefLane(j2 >>> 32, position.lane, position.pass, position.slice);
            int refColumn = getRefColumn(position, i11, j3, refLane == position.lane);
            Block block2 = blockArr[i13];
            Block block3 = this.mMemory[refLane][refColumn];
            Block block4 = blockArr[i12];
            if (position.slice == 0 && i11 == 0) {
                fillBlock.GWithXorOutput(blockArr[this.mLaneLength - 1], block3, block4);
            } else if (position.pass == 0) {
                fillBlock.G(block2, block3, block4);
            } else {
                fillBlock.GWithXorOutput(block2, block3, block4);
            }
            i11++;
            i13 = i12;
            i12++;
        }
    }

    private int getRefColumn(Position position, int i9, long j2, boolean z10) {
        int i10;
        int i11;
        int i12 = 0;
        if (position.pass != 0) {
            int i13 = position.slice + 1;
            int i14 = this.mSegmentSize;
            int i15 = (i13 * i14) % this.mLaneLength;
            if (z10) {
                i10 = ((i14 * 3) + i9) - 1;
            } else {
                i10 = (i14 * 3) + (i9 != 0 ? 0 : -1);
            }
            i12 = i15;
            i11 = i10;
        } else if (z10) {
            i11 = ((position.slice * this.mSegmentSize) + i9) - 1;
        } else {
            i11 = (position.slice * this.mSegmentSize) + (i9 != 0 ? 0 : -1);
        }
        return ((int) (((long) i12) + (((long) (i11 - 1)) - ((((long) i11) * ((j2 * j2) >>> 32)) >>> 32)))) % this.mLaneLength;
    }

    private int getRefLane(long j2, int i9, int i10, int i11) {
        return (i10 == 0 && i11 == 0) ? i9 : (int) (j2 % ((long) this.mParameters.getParallelism()));
    }

    private static int getStartingIndex(Position position) {
        return (position.pass == 0 && position.slice == 0) ? 2 : 0;
    }

    private void getZ(Position position, Block block) {
        block.value[0] = PackUtil.intToLong(position.pass);
        block.value[1] = PackUtil.intToLong(position.lane);
        block.value[2] = PackUtil.intToLong(position.slice);
        block.value[3] = PackUtil.intToLong(this.mMemoryBlocksSize);
        block.value[4] = PackUtil.intToLong(this.mParameters.getIterations());
        block.value[5] = PackUtil.intToLong(this.mParameters.getType().getValue());
    }

    private void hash(byte[] bArr, byte[] bArr2, int i9, int i10) {
        byte[] bArr3 = new byte[4];
        PackUtil.intToLittleEndian(i10, bArr3, 0);
        if (i10 <= 64) {
            Blake2bDigest blake2bDigest = new Blake2bDigest(i10);
            blake2bDigest.update(bArr3);
            blake2bDigest.update(bArr);
            blake2bDigest.digest(bArr2, i9, i10);
            return;
        }
        int iCeil = ceil(i10, 32) - 2;
        Blake2bDigest blake2bDigest2 = new Blake2bDigest(64);
        blake2bDigest2.update(bArr3);
        blake2bDigest2.update(bArr);
        byte[] bArrDigest = blake2bDigest2.digest();
        System.arraycopy(bArrDigest, 0, bArr2, i9, 32);
        int i11 = i9 + 32;
        for (int i12 = 1; i12 < iCeil; i12++) {
            blake2bDigest2.update(bArrDigest);
            blake2bDigest2.digest(bArrDigest, 0, 64);
            System.arraycopy(bArrDigest, 0, bArr2, i11, 32);
            i11 += 32;
        }
        int i13 = i10 - (iCeil * 32);
        Blake2bDigest blake2bDigest3 = new Blake2bDigest(i13);
        blake2bDigest3.update(bArrDigest);
        blake2bDigest3.digest(bArr2, i11, i13);
    }

    private void initMemory() {
        this.mMemory = (Block[][]) Array.newInstance((Class<?>) Block.class, this.mParameters.getParallelism(), this.mLaneLength);
        for (int i9 = 0; i9 < this.mParameters.getParallelism(); i9++) {
            for (int i10 = 0; i10 < this.mLaneLength; i10++) {
                this.mMemory[i9][i10] = new Block();
            }
        }
    }

    private byte[] initializeH0(byte[] bArr, byte[] bArr2, int i9) {
        Blake2bDigest blake2bDigest = new Blake2bDigest(64);
        byte[] bArr3 = new byte[4];
        addInteger(bArr3, blake2bDigest, this.mParameters.getParallelism());
        addInteger(bArr3, blake2bDigest, i9);
        addInteger(bArr3, blake2bDigest, this.mParameters.getMemorySizeKB());
        addInteger(bArr3, blake2bDigest, this.mParameters.getIterations());
        addInteger(bArr3, blake2bDigest, this.mParameters.getVersion());
        addInteger(bArr3, blake2bDigest, this.mParameters.getType().getValue());
        addByteString(bArr3, blake2bDigest, bArr);
        addByteString(bArr3, blake2bDigest, bArr2);
        addByteString(bArr3, blake2bDigest, this.mParameters.getSecret());
        addByteString(bArr3, blake2bDigest, this.mParameters.getAssociatedData());
        return blake2bDigest.digest();
    }

    private boolean isAsArgon2i(Position position) {
        Argon2TypeEnum type = this.mParameters.getType();
        if (type == Argon2TypeEnum.ARGON2_I) {
            return true;
        }
        if (type != Argon2TypeEnum.ARGON2_ID || position.pass != 0) {
            return false;
        }
        int i9 = position.slice;
        return i9 == 0 || i9 == 1;
    }

    private void nextAddresses(FillBlock fillBlock, Block block) {
        long[] jArr = fillBlock.inputBlock.value;
        jArr[6] = jArr[6] + 1;
        fillBlock.GWithoutX(fillBlock.inputBlock, block);
        fillBlock.GWithoutX(block, fillBlock.addressBlock);
    }

    private static void quarterRoundGB(long[] jArr, int i9, int i10, int i11, int i12) {
        long j2 = jArr[i9];
        long j3 = jArr[i10];
        long j4 = jArr[i11];
        long jTrunc = (trunc(j2) * 2 * trunc(j3)) + j2 + j3;
        long jRotateRight = rotateRight(j4 ^ jTrunc, i12);
        jArr[i9] = jTrunc;
        jArr[i11] = jRotateRight;
    }

    private void reset() {
        if (this.mMemory != null) {
            for (int i9 = 0; i9 < this.mParameters.getParallelism(); i9++) {
                for (int i10 = 0; i10 < this.mLaneLength; i10++) {
                    Block block = this.mMemory[i9][i10];
                    if (block != null) {
                        block.clear();
                    }
                }
            }
        }
        byte[] bArr = this.mTmpBlockBytes;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        byte[] bArr2 = this.mFillFirstZeroBlocks;
        if (bArr2 != null) {
            Arrays.fill(bArr2, (byte) 0);
        }
        byte[] bArr3 = this.mFillFirstOneBlocks;
        if (bArr3 != null) {
            Arrays.fill(bArr3, (byte) 0);
        }
    }

    private static long rotateRight(long j2, int i9) {
        return (j2 << (-i9)) ^ (j2 >>> i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void rowWiseP(long[] jArr, int i9) {
        int i10 = i9 + 4;
        int i11 = i9 + 8;
        int i12 = i9 + 12;
        GB(jArr, i9, i10, i11, i12);
        int i13 = i9 + 1;
        int i14 = i9 + 5;
        int i15 = i9 + 9;
        int i16 = i9 + 13;
        GB(jArr, i13, i14, i15, i16);
        int i17 = i9 + 2;
        int i18 = i9 + 6;
        int i19 = i9 + 10;
        int i20 = i9 + 14;
        GB(jArr, i17, i18, i19, i20);
        int i21 = i9 + 3;
        int i22 = i9 + 7;
        int i23 = i9 + 11;
        int i24 = i9 + 15;
        GB(jArr, i21, i22, i23, i24);
        GB(jArr, i9, i14, i19, i24);
        GB(jArr, i13, i18, i23, i12);
        GB(jArr, i17, i22, i11, i16);
        GB(jArr, i21, i10, i15, i20);
    }

    private static long trunc(long j2) {
        return j2 & M32L;
    }

    public byte[] generateBytes(byte[] bArr, byte[] bArr2, int i9) {
        byte[] bArr3 = new byte[i9];
        generateBytes(bArr, bArr2, bArr3);
        return bArr3;
    }

    public void init(Argon2Parameters argon2Parameters) {
        if (argon2Parameters.getParallelism() < 1) {
            throw new IllegalArgumentException("Parallelism must be greater than 1");
        }
        if (argon2Parameters.getParallelism() > MAX_PARALLELISM) {
            throw new IllegalArgumentException("Parallelism must be less than 16777216");
        }
        if (argon2Parameters.getMemorySizeKB() < argon2Parameters.getParallelism() * 8) {
            throw new IllegalArgumentException("Memory must be greater than " + (argon2Parameters.getParallelism() * 8));
        }
        if (argon2Parameters.getIterations() < 1) {
            throw new IllegalArgumentException("Iterations must be greater than 1");
        }
        this.mParameters = argon2Parameters;
        doInit();
    }

    public void generateBytes(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        generateBytes(bArr, bArr2, bArr3, 0, bArr3.length);
    }

    public void generateBytes(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9, int i10) {
        argon2(bArr, bArr2, bArr3, i9, i10);
    }
}
