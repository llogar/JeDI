/*
 * JeDI - open source Slovenian eOI javacard implementation
 * Copyright (C) 2026 Luka Logar
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package si.llogar.jedi;

final class P15DataPinlessFiles {
    private P15DataPinlessFiles() {}
    static byte[] AODF;
    static byte[] PRKDF;
    static byte[] SECRET_KEYS;
    static byte[] PUBLIC_KEYS;
    static byte[] CDF;
    static byte[] DODF;
    static void initialize() {
        P15DataPinlessFilesAODF.initialize();
        AODF = P15DataPinlessFilesAODF.DATA;
        P15DataPinlessFilesPRKDF.initialize();
        PRKDF = P15DataPinlessFilesPRKDF.DATA;
        P15DataPinlessFilesSECRET_KEYS.initialize();
        SECRET_KEYS = P15DataPinlessFilesSECRET_KEYS.DATA;
        P15DataPinlessFilesPUBLIC_KEYS.initialize();
        PUBLIC_KEYS = P15DataPinlessFilesPUBLIC_KEYS.DATA;
        P15DataPinlessFilesCDF.initialize();
        CDF = P15DataPinlessFilesCDF.DATA;
        P15DataPinlessFilesDODF.initialize();
        DODF = P15DataPinlessFilesDODF.DATA;
    }
}

final class P15DataPinlessFilesAODF {
    private P15DataPinlessFilesAODF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3056, (short)0x300A, (short)0x0C08, (short)0x4361, (short)0x7264, (short)0x2043, (short)0x414E, (short)0x3010, (short)0x0408, (short)0x4361, (short)0x7264, (short)0x2043,
        (short)0x414E, (short)0x0201, (short)0x0580, (short)0x0100
    };
    private static final short[] RUN1 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN2 = new short[] {
        (short)0xA132, (short)0x3030, (short)0x0303, (short)0x0288, (short)0x600A, (short)0x0102, (short)0x0201, (short)0x0602, (short)0x0105, (short)0x0201, (short)0x0680, (short)0x0105,
        (short)0x180E, (short)0x3230, (short)0x3232, (short)0x3034, (short)0x3031, (short)0x3133, (short)0x3135, (short)0x3335, (short)0x3004, (short)0x0402, (short)0xE000
    };
    private static final short[] RUN3 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN4 = new short[] {
        (short)0x0201, (short)0x0230, (short)0x5D30, (short)0x140C, (short)0x084E, (short)0x6F72, (short)0x6D20, (short)0x5049, (short)0x4E04, (short)0x084E, (short)0x6F72, (short)0x6D20,
        (short)0x5055, (short)0x4B30, (short)0x1004, (short)0x084E, (short)0x6F72, (short)0x6D20, (short)0x5049, (short)0x4E02, (short)0x0105, (short)0x8001
    };
    private static final short[] RUN5 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN6 = new short[] {
        (short)0xA12F, (short)0x302D, (short)0x0303, (short)0x0298
    };
    private static final short[] RUN7 = new short[] {
        (short)0x0A01, (short)0x0202, (short)0x0106, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x8001, (short)0x0518, (short)0x0E32, (short)0x3032, (short)0x3230, (short)0x3430,
        (short)0x3131, (short)0x3331, (short)0x3533, (short)0x3530, (short)0x0404, (short)0x0200
    };
    private static final short[] RUN8 = new short[] {
        (short)0x0502, (short)0x0100
    };
    private static final short[] RUN9 = new short[] {
        (short)0x3053, (short)0x300A, (short)0x0C08, (short)0x4E6F, (short)0x726D, (short)0x2050, (short)0x554B, (short)0x3010, (short)0x0408, (short)0x4E6F, (short)0x726D, (short)0x2050,
        (short)0x554B, (short)0x0201, (short)0x0680, (short)0x0100
    };
    private static final short[] RUN10 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN11 = new short[] {
        (short)0xA12F, (short)0x302D, (short)0x0303, (short)0x029A
    };
    private static final short[] RUN12 = new short[] {
        (short)0x0A01, (short)0x0202, (short)0x010A, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x8001, (short)0x0618, (short)0x0E32, (short)0x3032, (short)0x3230, (short)0x3430,
        (short)0x3131, (short)0x3331, (short)0x3533, (short)0x3530, (short)0x0404, (short)0x0200
    };
    private static final short[] RUN13 = new short[] {
        (short)0x0602, (short)0x0100
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1000];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        write7(b);
        write8(b);
        write9(b);
        write10(b);
        write11(b);
        write12(b);
        write13(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)31) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(32 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(32 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(36 + p++)] = (byte)(w >> 8);
            if (p < (short)45) b[(short)(36 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(82 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(82 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(85 + p++)] = (byte)(w >> 8);
            if (p < (short)44) b[(short)(85 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(130 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(130 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(134 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(134 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(143 + p++)] = (byte)(w >> 8);
            if (p < (short)35) b[(short)(143 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(179 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(179 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(183 + p++)] = (byte)(w >> 8);
            if (p < (short)31) b[(short)(183 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(215 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(215 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(219 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(219 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(228 + p++)] = (byte)(w >> 8);
            if (p < (short)35) b[(short)(228 + p++)] = (byte)w;
        }
    }
    private static void write13(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN13.length; i++) {
            short w = RUN13[i];
            b[(short)(264 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(264 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessFilesPRKDF {
    private P15DataPinlessFilesPRKDF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0xA077, (short)0x302C, (short)0x0C26, (short)0x7B62, (short)0x6665, (short)0x6562, (short)0x3666, (short)0x622D, (short)0x3136, (short)0x3737, (short)0x2D66, (short)0x3832,
        (short)0x622D, (short)0x3531, (short)0x3334, (short)0x2D39, (short)0x3932, (short)0x6439, (short)0x6464, (short)0x6362, (short)0x6362, (short)0x357D, (short)0x0302, (short)0x0500
    };
    private static final short[] RUN1 = new short[] {
        (short)0x3034, (short)0x0426, (short)0x7B62, (short)0x6665, (short)0x6562, (short)0x3666, (short)0x622D, (short)0x3136, (short)0x3737, (short)0x2D66, (short)0x3832, (short)0x622D,
        (short)0x3531, (short)0x3334, (short)0x2D39, (short)0x3932, (short)0x6439, (short)0x6464, (short)0x6362, (short)0x6362, (short)0x357D, (short)0x0303, (short)0x0620, (short)0x8003,
        (short)0x0203, (short)0x8002, (short)0x0102, (short)0xA111, (short)0x300F, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN2 = new short[] {
        (short)0x2130, (short)0x0706, (short)0x052B, (short)0x8104
    };
    private static final short[] RUN3 = new short[] {
        (short)0x2200
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[512];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)47) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(48 + p++)] = (byte)(w >> 8);
            if (p < (short)62) b[(short)(48 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(111 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(111 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(120 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(120 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessFilesSECRET_KEYS {
    private P15DataPinlessFilesSECRET_KEYS() {}
    static byte[] DATA;
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[256];
        DATA = b;
    }
}

final class P15DataPinlessFilesPUBLIC_KEYS {
    private P15DataPinlessFilesPUBLIC_KEYS() {}
    static byte[] DATA;
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[256];
        DATA = b;
    }
}

final class P15DataPinlessFilesCDF {
    private P15DataPinlessFilesCDF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3081, (short)0xDC30, (short)0x360C, (short)0x267B, (short)0x6266, (short)0x6565, (short)0x6236, (short)0x6662, (short)0x2D31, (short)0x3637, (short)0x372D, (short)0x6638,
        (short)0x3262, (short)0x2D35, (short)0x3133, (short)0x342D, (short)0x3939, (short)0x3264, (short)0x3964, (short)0x6463, (short)0x6263, (short)0x6235, (short)0x7D03, (short)0x0205,
        (short)0x4004, (short)0x0843, (short)0x6172, (short)0x6420, (short)0x4341, (short)0x4E30, (short)0x2B04, (short)0x267B, (short)0x6266, (short)0x6565, (short)0x6236, (short)0x6662,
        (short)0x2D31, (short)0x3637, (short)0x372D, (short)0x6638, (short)0x3262, (short)0x2D35, (short)0x3133, (short)0x342D, (short)0x3939, (short)0x3264, (short)0x3964, (short)0x6463,
        (short)0x6263, (short)0x6235, (short)0x7D01, (short)0x0100
    };
    private static final short[] RUN1 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN2 = new short[] {
        (short)0xA171, (short)0x306F, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN3 = new short[] {
        (short)0x1DA0, (short)0x6730, (short)0x6531, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603,
        (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61,
        (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935,
        (short)0x3731, (short)0x1F30, (short)0x1D06, (short)0x0355, (short)0x0403, (short)0x0C16, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x204C, (short)0x6F77,
        (short)0x2049, (short)0x7373, (short)0x7569, (short)0x6E67, (short)0x4341
    };
    private static final short[] RUN4 = new short[] {
        (short)0x3082, (short)0x014B, (short)0x302C, (short)0x0C26, (short)0x7B37, (short)0x3236, (short)0x3634, (short)0x3938, (short)0x372D, (short)0x6633, (short)0x6364, (short)0x2D34,
        (short)0x6438, (short)0x652D, (short)0x6264, (short)0x6462, (short)0x2D36, (short)0x6361, (short)0x3364, (short)0x6137, (short)0x3836, (short)0x6566, (short)0x347D, (short)0x0302,
        (short)0x0500
    };
    private static final short[] RUN5 = new short[] {
        (short)0x302B, (short)0x0426, (short)0x7B37, (short)0x3236, (short)0x3634, (short)0x3938, (short)0x372D, (short)0x6633, (short)0x6364, (short)0x2D34, (short)0x6438, (short)0x652D,
        (short)0x6264, (short)0x6462, (short)0x2D36, (short)0x6361, (short)0x3364, (short)0x6137, (short)0x3836, (short)0x6566, (short)0x347D, (short)0x0101, (short)0xFFA0, (short)0x0205
    };
    private static final short[] RUN6 = new short[] {
        (short)0xA181, (short)0xE930, (short)0x81E6, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN7 = new short[] {
        (short)0x1C30, (short)0x6531, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504,
        (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117,
        (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731,
        (short)0x1F30, (short)0x1D06, (short)0x0355, (short)0x0403, (short)0x0C16, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x204C, (short)0x6F77, (short)0x2049,
        (short)0x7373, (short)0x7569, (short)0x6E67, (short)0x4341, (short)0xA061, (short)0x305F, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253,
        (short)0x4931, (short)0x1C30, (short)0x1A06, (short)0x0355, (short)0x040A, (short)0x0C13, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C,
        (short)0x6F76, (short)0x656E, (short)0x696A, (short)0x6131, (short)0x1730, (short)0x1506, (short)0x0355, (short)0x0461, (short)0x0C0E, (short)0x5641, (short)0x5453, (short)0x492D,
        (short)0x3137, (short)0x3635, (short)0x3939, (short)0x3537, (short)0x3119, (short)0x3017, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x1054, (short)0x6573, (short)0x7420,
        (short)0x6549, (short)0x4420, (short)0x526F, (short)0x6F74, (short)0x2043, (short)0x4102, (short)0x1432, (short)0x5778, (short)0x5C6C, (short)0xC2E9, (short)0x2677, (short)0x97C9,
        (short)0xA09E, (short)0x9EAC, (short)0x010D, (short)0xFFA1, (short)0xFC30, (short)0x8201, (short)0x4530, (short)0x2C0C, (short)0x267B, (short)0x3364, (short)0x6464, (short)0x6130,
        (short)0x6162, (short)0x2D33, (short)0x6362, (short)0x382D, (short)0x3464, (short)0x3333, (short)0x2D39, (short)0x3061, (short)0x622D, (short)0x3037, (short)0x3963, (short)0x3637,
        (short)0x6265, (short)0x3938, (short)0x6163, (short)0x7D03, (short)0x0205
    };
    private static final short[] RUN8 = new short[] {
        (short)0x302B, (short)0x0426, (short)0x7B33, (short)0x6464, (short)0x6461, (short)0x3061, (short)0x622D, (short)0x3363, (short)0x6238, (short)0x2D34, (short)0x6433, (short)0x332D,
        (short)0x3930, (short)0x6162, (short)0x2D30, (short)0x3739, (short)0x6336, (short)0x3762, (short)0x6539, (short)0x3861, (short)0x637D, (short)0x0101, (short)0xFFA0, (short)0x0205
    };
    private static final short[] RUN9 = new short[] {
        (short)0xA181, (short)0xE330, (short)0x81E0, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN10 = new short[] {
        (short)0x1B30, (short)0x5F31, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504,
        (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117,
        (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731,
        (short)0x1930, (short)0x1706, (short)0x0355, (short)0x0403, (short)0x0C10, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F, (short)0x7420,
        (short)0x4341, (short)0xA061, (short)0x305F, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30, (short)0x1A06,
        (short)0x0355, (short)0x040A, (short)0x0C13, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E, (short)0x696A,
        (short)0x6131, (short)0x1730, (short)0x1506, (short)0x0355, (short)0x0461, (short)0x0C0E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635, (short)0x3939,
        (short)0x3537, (short)0x3119, (short)0x3017, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x1054, (short)0x6573, (short)0x7420, (short)0x6549, (short)0x4420, (short)0x526F,
        (short)0x6F74, (short)0x2043, (short)0x4102, (short)0x1468, (short)0xEFE7, (short)0x7A42, (short)0x0458, (short)0x7F2D, (short)0x6C1C, (short)0x2979, (short)0x086B, (short)0x75E7,
        (short)0x88C8, (short)0x0D00
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1050];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        write7(b);
        write8(b);
        write9(b);
        write10(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)103) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(104 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(104 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(108 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(108 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(117 + p++)] = (byte)(w >> 8);
            if (p < (short)106) b[(short)(117 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(363 + p++)] = (byte)(w >> 8);
            if (p < (short)49) b[(short)(363 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(413 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(413 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(462 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(462 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(473 + p++)] = (byte)(w >> 8);
            if (p < (short)274) b[(short)(473 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(748 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(748 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(797 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(797 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(808 + p++)] = (byte)(w >> 8);
            if (p < (short)219) b[(short)(808 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessFilesDODF {
    private P15DataPinlessFilesDODF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3021, (short)0x3004, (short)0x0302, (short)0x0540, (short)0x300D, (short)0x060B, (short)0x2B06, (short)0x0104, (short)0x0181, (short)0xDB69, (short)0x83DD, (short)0x6EA0,
        (short)0x0205
    };
    private static final short[] RUN1 = new short[] {
        (short)0xA106, (short)0x3004, (short)0x0402, (short)0xDC00
    };
    private static final short[] RUN2 = new short[] {
        (short)0x3020, (short)0x3004, (short)0x0302, (short)0x0540, (short)0x300C, (short)0x060A, (short)0x2B06, (short)0x0104, (short)0x0181, (short)0xDB69, (short)0x8768, (short)0xA002,
        (short)0x0500
    };
    private static final short[] RUN3 = new short[] {
        (short)0xA106, (short)0x3004, (short)0x0402, (short)0xDC02
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[768];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)26) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(27 + p++)] = (byte)(w >> 8);
            if (p < (short)7) b[(short)(27 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(40 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(40 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(66 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(66 + p++)] = (byte)w;
        }
    }
}
