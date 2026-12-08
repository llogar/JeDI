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

final class P15DataFiles {
    private P15DataFiles() {}
    static byte[] AODF;
    static byte[] PRKDF;
    static byte[] SECRET_KEYS;
    static byte[] PUBLIC_KEYS;
    static byte[] CDF;
    static byte[] DODF;
    static void initialize() {
        P15DataFilesAODF.initialize();
        AODF = P15DataFilesAODF.DATA;
        P15DataFilesPRKDF.initialize();
        PRKDF = P15DataFilesPRKDF.DATA;
        P15DataFilesSECRET_KEYS.initialize();
        SECRET_KEYS = P15DataFilesSECRET_KEYS.DATA;
        P15DataFilesPUBLIC_KEYS.initialize();
        PUBLIC_KEYS = P15DataFilesPUBLIC_KEYS.DATA;
        P15DataFilesCDF.initialize();
        CDF = P15DataFilesCDF.DATA;
        P15DataFilesDODF.initialize();
        DODF = P15DataFilesDODF.DATA;
    }
}

final class P15DataFilesAODF {
    private P15DataFilesAODF() {}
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
        (short)0x180E, (short)0x3230, (short)0x3232, (short)0x3034, (short)0x3031, (short)0x3133, (short)0x3135, (short)0x3338, (short)0x3004, (short)0x0402, (short)0xE000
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
        (short)0xA12F, (short)0x302D, (short)0x0303, (short)0x0288
    };
    private static final short[] RUN7 = new short[] {
        (short)0x0A01, (short)0x0202, (short)0x0106, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x8001, (short)0x0518, (short)0x0E32, (short)0x3032, (short)0x3230, (short)0x3430,
        (short)0x3131, (short)0x3331, (short)0x3533, (short)0x3830, (short)0x0404, (short)0x0200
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
        (short)0xA12F, (short)0x302D, (short)0x0303, (short)0x0288
    };
    private static final short[] RUN12 = new short[] {
        (short)0x0A01, (short)0x0202, (short)0x010A, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x8001, (short)0x0618, (short)0x0E32, (short)0x3032, (short)0x3230, (short)0x3430,
        (short)0x3131, (short)0x3331, (short)0x3533, (short)0x3830, (short)0x0404, (short)0x0200
    };
    private static final short[] RUN13 = new short[] {
        (short)0x0602, (short)0x0100
    };
    private static final short[] RUN14 = new short[] {
        (short)0x305B, (short)0x3013, (short)0x0C07, (short)0x5369, (short)0x6720, (short)0x5049, (short)0x4E04, (short)0x084E, (short)0x6F72, (short)0x6D20, (short)0x5055, (short)0x4B30,
        (short)0x0F04, (short)0x0753, (short)0x6967, (short)0x2050, (short)0x494E, (short)0x0201, (short)0x0280, (short)0x0100
    };
    private static final short[] RUN15 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN16 = new short[] {
        (short)0xA12F, (short)0x302D, (short)0x0303, (short)0x0288, (short)0x600A, (short)0x0102, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x0201, (short)0x0680, (short)0x0102,
        (short)0x180E, (short)0x3230, (short)0x3232, (short)0x3034, (short)0x3031, (short)0x3133, (short)0x3135, (short)0x3338, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN17 = new short[] {
        (short)0x0202, (short)0x0100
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
        write14(b);
        write15(b);
        write16(b);
        write17(b);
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
    private static void write14(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN14.length; i++) {
            short w = RUN14[i];
            b[(short)(268 + p++)] = (byte)(w >> 8);
            if (p < (short)39) b[(short)(268 + p++)] = (byte)w;
        }
    }
    private static void write15(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN15.length; i++) {
            short w = RUN15[i];
            b[(short)(308 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(308 + p++)] = (byte)w;
        }
    }
    private static void write16(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN16.length; i++) {
            short w = RUN16[i];
            b[(short)(312 + p++)] = (byte)(w >> 8);
            if (p < (short)44) b[(short)(312 + p++)] = (byte)w;
        }
    }
    private static void write17(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN17.length; i++) {
            short w = RUN17[i];
            b[(short)(357 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(357 + p++)] = (byte)w;
        }
    }
}

final class P15DataFilesPRKDF {
    private P15DataFilesPRKDF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0xA081, (short)0x8130, (short)0x360C, (short)0x267B, (short)0x6533, (short)0x6131, (short)0x6161, (short)0x6235, (short)0x2D32, (short)0x3761, (short)0x622D, (short)0x6366,
        (short)0x3866, (short)0x2D32, (short)0x3734, (short)0x302D, (short)0x3766, (short)0x3239, (short)0x3839, (short)0x6565, (short)0x3036, (short)0x3430, (short)0x7D03, (short)0x0205,
        (short)0x8004, (short)0x0843, (short)0x6172, (short)0x6420, (short)0x5049, (short)0x4E30, (short)0x3404, (short)0x267B, (short)0x6533, (short)0x6131, (short)0x6161, (short)0x6235,
        (short)0x2D32, (short)0x3761, (short)0x622D, (short)0x6366, (short)0x3866, (short)0x2D32, (short)0x3734, (short)0x302D, (short)0x3766, (short)0x3239, (short)0x3839, (short)0x6565,
        (short)0x3036, (short)0x3430, (short)0x7D03, (short)0x0306, (short)0x2080, (short)0x0302, (short)0x0380, (short)0x0201, (short)0x01A1, (short)0x1130, (short)0x0F30, (short)0x0404,
        (short)0x0200
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2130, (short)0x0706, (short)0x052B, (short)0x8104
    };
    private static final short[] RUN2 = new short[] {
        (short)0x22A0, (short)0x8183, (short)0x3038, (short)0x0C26, (short)0x7B66, (short)0x3362, (short)0x3162, (short)0x6262, (short)0x352D, (short)0x3237, (short)0x6262, (short)0x2D63,
        (short)0x6638, (short)0x662D, (short)0x3237, (short)0x3430, (short)0x2D37, (short)0x6632, (short)0x3938, (short)0x3965, (short)0x6530, (short)0x3634, (short)0x307D, (short)0x0302,
        (short)0x0580, (short)0x0407, (short)0x5369, (short)0x6720, (short)0x5049, (short)0x4E02, (short)0x0101, (short)0x3034, (short)0x0426, (short)0x7B66, (short)0x3362, (short)0x3162,
        (short)0x6262, (short)0x352D, (short)0x3237, (short)0x6262, (short)0x2D63, (short)0x6638, (short)0x662D, (short)0x3237, (short)0x3430, (short)0x2D37, (short)0x6632, (short)0x3938,
        (short)0x3965, (short)0x6530, (short)0x3634, (short)0x307D, (short)0x0303, (short)0x0620, (short)0xC003, (short)0x0203, (short)0x8002, (short)0x0103, (short)0xA111, (short)0x300F,
        (short)0x3004, (short)0x0402
    };
    private static final short[] RUN3 = new short[] {
        (short)0x2230, (short)0x0706, (short)0x052B, (short)0x8104
    };
    private static final short[] RUN4 = new short[] {
        (short)0x2200
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[512];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)121) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(122 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(122 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(131 + p++)] = (byte)(w >> 8);
            if (p < (short)124) b[(short)(131 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(256 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(256 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(265 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(265 + p++)] = (byte)w;
        }
    }
}

final class P15DataFilesSECRET_KEYS {
    private P15DataFilesSECRET_KEYS() {}
    static byte[] DATA;
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[256];
        DATA = b;
    }
}

final class P15DataFilesPUBLIC_KEYS {
    private P15DataFilesPUBLIC_KEYS() {}
    static byte[] DATA;
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1024];
        DATA = b;
    }
}

final class P15DataFilesCDF {
    private P15DataFilesCDF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3081, (short)0xDD30, (short)0x360C, (short)0x267B, (short)0x6533, (short)0x6131, (short)0x6161, (short)0x6235, (short)0x2D32, (short)0x3761, (short)0x622D, (short)0x6366,
        (short)0x3866, (short)0x2D32, (short)0x3734, (short)0x302D, (short)0x3766, (short)0x3239, (short)0x3839, (short)0x6565, (short)0x3036, (short)0x3430, (short)0x7D03, (short)0x0205,
        (short)0x4004, (short)0x0843, (short)0x6172, (short)0x6420, (short)0x5049, (short)0x4E30, (short)0x2B04, (short)0x267B, (short)0x6533, (short)0x6131, (short)0x6161, (short)0x6235,
        (short)0x2D32, (short)0x3761, (short)0x622D, (short)0x6366, (short)0x3866, (short)0x2D32, (short)0x3734, (short)0x302D, (short)0x3766, (short)0x3239, (short)0x3839, (short)0x6565,
        (short)0x3036, (short)0x3430, (short)0x7D01, (short)0x0100
    };
    private static final short[] RUN1 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN2 = new short[] {
        (short)0xA172, (short)0x3070, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN3 = new short[] {
        (short)0x1DA0, (short)0x6830, (short)0x6631, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603,
        (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61,
        (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935,
        (short)0x3731, (short)0x2030, (short)0x1E06, (short)0x0355, (short)0x0403, (short)0x0C17, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2048, (short)0x6967,
        (short)0x6820, (short)0x4973, (short)0x7375, (short)0x696E, (short)0x6743, (short)0x4100
    };
    private static final short[] RUN4 = new short[] {
        (short)0x3081, (short)0xD530, (short)0x360C, (short)0x267B, (short)0x6633, (short)0x6231, (short)0x6262, (short)0x6235, (short)0x2D32, (short)0x3762, (short)0x622D, (short)0x6366,
        (short)0x3866, (short)0x2D32, (short)0x3734, (short)0x302D, (short)0x3766, (short)0x3239, (short)0x3839, (short)0x6565, (short)0x3036, (short)0x3430, (short)0x7D03, (short)0x0205,
        (short)0x4004, (short)0x0843, (short)0x6172, (short)0x6420, (short)0x5049, (short)0x4E30, (short)0x2B04, (short)0x267B, (short)0x6633, (short)0x6231, (short)0x6262, (short)0x6235,
        (short)0x2D32, (short)0x3762, (short)0x622D, (short)0x6366, (short)0x3866, (short)0x2D32, (short)0x3734, (short)0x302D, (short)0x3766, (short)0x3239, (short)0x3839, (short)0x6565,
        (short)0x3036, (short)0x3430, (short)0x7D01, (short)0x0100
    };
    private static final short[] RUN5 = new short[] {
        (short)0xA002, (short)0x0500
    };
    private static final short[] RUN6 = new short[] {
        (short)0xA16A, (short)0x3068, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN7 = new short[] {
        (short)0x1CA0, (short)0x6030, (short)0x5E31, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603,
        (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61,
        (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935,
        (short)0x3731, (short)0x1830, (short)0x1606, (short)0x0355, (short)0x0403, (short)0x0C0F, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2051, (short)0x4553,
        (short)0x2043, (short)0x4100
    };
    private static final short[] RUN8 = new short[] {
        (short)0x3082, (short)0x014C, (short)0x302C, (short)0x0C26, (short)0x7B32, (short)0x3930, (short)0x3562, (short)0x3932, (short)0x372D, (short)0x3462, (short)0x6536, (short)0x2D34,
        (short)0x3533, (short)0x352D, (short)0x6237, (short)0x3063, (short)0x2D63, (short)0x6364, (short)0x3261, (short)0x6364, (short)0x6330, (short)0x3936, (short)0x327D, (short)0x0302,
        (short)0x0500
    };
    private static final short[] RUN9 = new short[] {
        (short)0x302B, (short)0x0426, (short)0x7B32, (short)0x3930, (short)0x3562, (short)0x3932, (short)0x372D, (short)0x3462, (short)0x6536, (short)0x2D34, (short)0x3533, (short)0x352D,
        (short)0x6237, (short)0x3063, (short)0x2D63, (short)0x6364, (short)0x3261, (short)0x6364, (short)0x6330, (short)0x3936, (short)0x327D, (short)0x0101, (short)0xFFA0, (short)0x0205
    };
    private static final short[] RUN10 = new short[] {
        (short)0xA181, (short)0xEA30, (short)0x81E7, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN11 = new short[] {
        (short)0x1B30, (short)0x6631, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504,
        (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117,
        (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731,
        (short)0x2030, (short)0x1E06, (short)0x0355, (short)0x0403, (short)0x0C17, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2048, (short)0x6967, (short)0x6820,
        (short)0x4973, (short)0x7375, (short)0x696E, (short)0x6743, (short)0x41A0, (short)0x6130, (short)0x5F31, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302,
        (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053,
        (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349,
        (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1930, (short)0x1706, (short)0x0355, (short)0x0403, (short)0x0C10, (short)0x5465, (short)0x7374,
        (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F, (short)0x7420, (short)0x4341, (short)0x0214, (short)0x45C0, (short)0xF554, (short)0x0BCC, (short)0x20A0, (short)0xFE46,
        (short)0x76E8, (short)0x0F8F, (short)0xBEB6, (short)0x069A, (short)0x32C3, (short)0x3082, (short)0x0144, (short)0x302C, (short)0x0C26, (short)0x7B61, (short)0x3839, (short)0x3733,
        (short)0x3662, (short)0x352D, (short)0x3164, (short)0x3933, (short)0x2D34, (short)0x3331, (short)0x662D, (short)0x6266, (short)0x3861, (short)0x2D61, (short)0x6565, (short)0x6561,
        (short)0x3162, (short)0x6631, (short)0x3638, (short)0x637D, (short)0x0302, (short)0x0500
    };
    private static final short[] RUN12 = new short[] {
        (short)0x302B, (short)0x0426, (short)0x7B61, (short)0x3839, (short)0x3733, (short)0x3662, (short)0x352D, (short)0x3164, (short)0x3933, (short)0x2D34, (short)0x3331, (short)0x662D,
        (short)0x6266, (short)0x3861, (short)0x2D61, (short)0x6565, (short)0x6561, (short)0x3162, (short)0x6631, (short)0x3638, (short)0x637D, (short)0x0101, (short)0xFFA0, (short)0x0205
    };
    private static final short[] RUN13 = new short[] {
        (short)0xA181, (short)0xE230, (short)0x81DF, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN14 = new short[] {
        (short)0x1A30, (short)0x5E31, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504,
        (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117,
        (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731,
        (short)0x1830, (short)0x1606, (short)0x0355, (short)0x0403, (short)0x0C0F, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2051, (short)0x4553, (short)0x2043,
        (short)0x41A0, (short)0x6130, (short)0x5F31, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603,
        (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61,
        (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935,
        (short)0x3731, (short)0x1930, (short)0x1706, (short)0x0355, (short)0x0403, (short)0x0C10, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F,
        (short)0x7420, (short)0x4341, (short)0x0214, (short)0x213C, (short)0x725C, (short)0xBF93, (short)0x4DA6, (short)0x0FD5, (short)0xABFB, (short)0xE817, (short)0xF819, (short)0x9DE4,
        (short)0x451F, (short)0x3082, (short)0x0145, (short)0x302C, (short)0x0C26, (short)0x7B33, (short)0x6464, (short)0x6461, (short)0x3061, (short)0x622D, (short)0x3363, (short)0x6238,
        (short)0x2D34, (short)0x6433, (short)0x332D, (short)0x3930, (short)0x6162, (short)0x2D30, (short)0x3739, (short)0x6336, (short)0x3762, (short)0x6539, (short)0x3861, (short)0x637D,
        (short)0x0302, (short)0x0500
    };
    private static final short[] RUN15 = new short[] {
        (short)0x302B, (short)0x0426, (short)0x7B33, (short)0x6464, (short)0x6461, (short)0x3061, (short)0x622D, (short)0x3363, (short)0x6238, (short)0x2D34, (short)0x6433, (short)0x332D,
        (short)0x3930, (short)0x6162, (short)0x2D30, (short)0x3739, (short)0x6336, (short)0x3762, (short)0x6539, (short)0x3861, (short)0x637D, (short)0x0101, (short)0xFFA0, (short)0x0205
    };
    private static final short[] RUN16 = new short[] {
        (short)0xA181, (short)0xE330, (short)0x81E0, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN17 = new short[] {
        (short)0x1930, (short)0x5F31, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504,
        (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117,
        (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731,
        (short)0x1930, (short)0x1706, (short)0x0355, (short)0x0403, (short)0x0C10, (short)0x5465, (short)0x7374, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F, (short)0x7420,
        (short)0x4341, (short)0xA061, (short)0x305F, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30, (short)0x1A06,
        (short)0x0355, (short)0x040A, (short)0x0C13, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E, (short)0x696A,
        (short)0x6131, (short)0x1730, (short)0x1506, (short)0x0355, (short)0x0461, (short)0x0C0E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635, (short)0x3939,
        (short)0x3537, (short)0x3119, (short)0x3017, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x1054, (short)0x6573, (short)0x7420, (short)0x6549, (short)0x4420, (short)0x526F,
        (short)0x6F74, (short)0x2043, (short)0x4102, (short)0x1468, (short)0xEFE7, (short)0x7A42, (short)0x0458, (short)0x7F2D, (short)0x6C1C, (short)0x2979, (short)0x086B, (short)0x75E7,
        (short)0x88C8, (short)0x0D30, (short)0x8201, (short)0x0F30, (short)0x2C0C, (short)0x267B, (short)0x6630, (short)0x6231, (short)0x6434, (short)0x3030, (short)0x2D37, (short)0x3238,
        (short)0x302D, (short)0x3434, (short)0x3433, (short)0x2D39, (short)0x3534, (short)0x372D, (short)0x3365, (short)0x3739, (short)0x3462, (short)0x3563, (short)0x3061, (short)0x6338,
        (short)0x7D03, (short)0x0205
    };
    private static final short[] RUN18 = new short[] {
        (short)0x302B, (short)0x0426, (short)0x7B66, (short)0x3062, (short)0x3164, (short)0x3430, (short)0x302D, (short)0x3732, (short)0x3830, (short)0x2D34, (short)0x3434, (short)0x332D,
        (short)0x3935, (short)0x3437, (short)0x2D33, (short)0x6537, (short)0x3934, (short)0x6235, (short)0x6330, (short)0x6163, (short)0x387D, (short)0x0101, (short)0xFFA0, (short)0x0205
    };
    private static final short[] RUN19 = new short[] {
        (short)0xA181, (short)0xAD30, (short)0x81AA, (short)0x3004, (short)0x0402
    };
    private static final short[] RUN20 = new short[] {
        (short)0x1830, (short)0x4431, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311B, (short)0x3019, (short)0x0603, (short)0x5504,
        (short)0x0A13, (short)0x1273, (short)0x7461, (short)0x7465, (short)0x2D69, (short)0x6E73, (short)0x7469, (short)0x7475, (short)0x7469, (short)0x6F6E, (short)0x7331, (short)0x1830,
        (short)0x1606, (short)0x0355, (short)0x0403, (short)0x130F, (short)0x5349, (short)0x2D43, (short)0x4120, (short)0x526F, (short)0x6F74, (short)0x2054, (short)0x6573, (short)0x74A0,
        (short)0x4630, (short)0x4431, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311B, (short)0x3019, (short)0x0603, (short)0x5504,
        (short)0x0A13, (short)0x1273, (short)0x7461, (short)0x7465, (short)0x2D69, (short)0x6E73, (short)0x7469, (short)0x7475, (short)0x7469, (short)0x6F6E, (short)0x7331, (short)0x1830,
        (short)0x1606, (short)0x0355, (short)0x0403, (short)0x130F, (short)0x5349, (short)0x2D43, (short)0x4120, (short)0x526F, (short)0x6F74, (short)0x2054, (short)0x6573, (short)0x7402,
        (short)0x1403, (short)0x53CF, (short)0xD2FC, (short)0x6D9B, (short)0xA372, (short)0x76DC, (short)0x5500
    };
    private static final short[] RUN21 = new short[] {
        (short)0x559E, (short)0x463B
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[2100];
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
        write14(b);
        write15(b);
        write16(b);
        write17(b);
        write18(b);
        write19(b);
        write20(b);
        write21(b);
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
            if (p < (short)107) b[(short)(117 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(354 + p++)] = (byte)(w >> 8);
            if (p < (short)103) b[(short)(354 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(458 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(458 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(462 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(462 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(471 + p++)] = (byte)(w >> 8);
            if (p < (short)99) b[(short)(471 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(699 + p++)] = (byte)(w >> 8);
            if (p < (short)49) b[(short)(699 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(749 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(749 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(798 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(798 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(809 + p++)] = (byte)(w >> 8);
            if (p < (short)275) b[(short)(809 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(1085 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(1085 + p++)] = (byte)w;
        }
    }
    private static void write13(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN13.length; i++) {
            short w = RUN13[i];
            b[(short)(1134 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(1134 + p++)] = (byte)w;
        }
    }
    private static void write14(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN14.length; i++) {
            short w = RUN14[i];
            b[(short)(1145 + p++)] = (byte)(w >> 8);
            if (p < (short)267) b[(short)(1145 + p++)] = (byte)w;
        }
    }
    private static void write15(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN15.length; i++) {
            short w = RUN15[i];
            b[(short)(1413 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(1413 + p++)] = (byte)w;
        }
    }
    private static void write16(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN16.length; i++) {
            short w = RUN16[i];
            b[(short)(1462 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(1462 + p++)] = (byte)w;
        }
    }
    private static void write17(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN17.length; i++) {
            short w = RUN17[i];
            b[(short)(1473 + p++)] = (byte)(w >> 8);
            if (p < (short)268) b[(short)(1473 + p++)] = (byte)w;
        }
    }
    private static void write18(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN18.length; i++) {
            short w = RUN18[i];
            b[(short)(1742 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(1742 + p++)] = (byte)w;
        }
    }
    private static void write19(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN19.length; i++) {
            short w = RUN19[i];
            b[(short)(1791 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(1791 + p++)] = (byte)w;
        }
    }
    private static void write20(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN20.length; i++) {
            short w = RUN20[i];
            b[(short)(1802 + p++)] = (byte)(w >> 8);
            if (p < (short)157) b[(short)(1802 + p++)] = (byte)w;
        }
    }
    private static void write21(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN21.length; i++) {
            short w = RUN21[i];
            b[(short)(1963 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(1963 + p++)] = (byte)w;
        }
    }
}

final class P15DataFilesDODF {
    private P15DataFilesDODF() {}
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
        byte[] b = new byte[1500];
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
            b[(short)(64 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(64 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(90 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(90 + p++)] = (byte)w;
        }
    }
}
