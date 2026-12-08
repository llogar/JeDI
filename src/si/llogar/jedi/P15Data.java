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

final class P15Data {
    private P15Data() {}
    static byte[] ODF;
    static byte[] TOKEN_INFO;
    static byte[] TRUSTED_CDF;
    static byte[] CERT_SIGN_AUTH;
    static byte[] CERT_SIGN;
    static byte[] CERT_CA1;
    static byte[] CERT_CA2;
    static byte[] CERT_CA3;
    static byte[] CERT_ROOT;
    static byte[] DATA_0;
    static byte[] DATA_1;
    static void initialize() {
        P15DataODF.initialize();
        ODF = P15DataODF.DATA;
        P15DataTOKEN_INFO.initialize();
        TOKEN_INFO = P15DataTOKEN_INFO.DATA;
        P15DataTRUSTED_CDF.initialize();
        TRUSTED_CDF = P15DataTRUSTED_CDF.DATA;
        P15DataCERT_SIGN_AUTH.initialize();
        CERT_SIGN_AUTH = P15DataCERT_SIGN_AUTH.DATA;
        P15DataCERT_SIGN.initialize();
        CERT_SIGN = P15DataCERT_SIGN.DATA;
        P15DataCERT_CA1.initialize();
        CERT_CA1 = P15DataCERT_CA1.DATA;
        P15DataCERT_CA2.initialize();
        CERT_CA2 = P15DataCERT_CA2.DATA;
        P15DataCERT_CA3.initialize();
        CERT_CA3 = P15DataCERT_CA3.DATA;
        P15DataCERT_ROOT.initialize();
        CERT_ROOT = P15DataCERT_ROOT.DATA;
        P15DataDATA_0.initialize();
        DATA_0 = P15DataDATA_0.DATA;
        P15DataDATA_1.initialize();
        DATA_1 = P15DataDATA_1.DATA;
    }
}

final class P15DataODF {
    private P15DataODF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0xA806, (short)0x3004, (short)0x0402, (short)0x7001, (short)0xA006, (short)0x3004, (short)0x0402, (short)0x7002, (short)0xA106, (short)0x3004, (short)0x0402, (short)0x7004,
        (short)0xA306, (short)0x3004, (short)0x0402, (short)0x7003, (short)0xA406, (short)0x3004, (short)0x0402, (short)0x7005, (short)0xA706, (short)0x3004, (short)0x0402, (short)0x7006
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[148];
        write0(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(0 + p++)] = (byte)w;
        }
    }
}

final class P15DataTOKEN_INFO {
    private P15DataTOKEN_INFO() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x303D, (short)0x0201, (short)0x0104, (short)0x0A93, (short)0x9231, (short)0x3131, (short)0x3131, (short)0x3131, (short)0x310C, (short)0x034E, (short)0x5850, (short)0x8011,
        (short)0x506F, (short)0x6470, (short)0x6973, (short)0x2069, (short)0x6E20, (short)0x7072, (short)0x696A, (short)0x6176, (short)0x6103, (short)0x0204, (short)0x60A5, (short)0x1018,
        (short)0x0E32, (short)0x3032, (short)0x3230, (short)0x3430, (short)0x3131, (short)0x3930, (short)0x3734, (short)0x3000
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[163];
        write0(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)63) b[(short)(0 + p++)] = (byte)w;
        }
    }
}

final class P15DataTRUSTED_CDF {
    private P15DataTRUSTED_CDF() {}
    static byte[] DATA;
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[0];
        DATA = b;
    }
}

final class P15DataCERT_SIGN_AUTH {
    private P15DataCERT_SIGN_AUTH() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x04EB, (short)0x3082, (short)0x0471, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x1451, (short)0x95DE, (short)0x6427, (short)0x2CF5, (short)0x1073,
        (short)0x59BF, (short)0x79B1, (short)0x3514, (short)0xE09E, (short)0x025D, (short)0x5F30, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6831, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x2230,
        (short)0x2006, (short)0x0355, (short)0x0403, (short)0x0C19, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2056, (short)0x6973,
        (short)0x6F6B, (short)0x6120, (short)0x7261, (short)0x7665, (short)0x6E30, (short)0x1E17, (short)0x0D32, (short)0x3230, (short)0x3430, (short)0x3530, (short)0x3932, (short)0x3534,
        (short)0x345A, (short)0x170D, (short)0x3332, (short)0x3033, (short)0x3239, (short)0x3233, (short)0x3539, (short)0x3539, (short)0x5A30, (short)0x81BF, (short)0x310B, (short)0x3009,
        (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1230, (short)0x1006, (short)0x0355, (short)0x0408, (short)0x0C09, (short)0x536C, (short)0x6F76,
        (short)0x656E, (short)0x696A, (short)0x6131, (short)0x1B30, (short)0x1906, (short)0x0355, (short)0x040B, (short)0x0C12, (short)0x452D, (short)0x6F73, (short)0x6562, (short)0x6E61,
        (short)0x2069, (short)0x7A6B, (short)0x617A, (short)0x6E69, (short)0x6361, (short)0x3123, (short)0x3021, (short)0x0603, (short)0x5504, (short)0x0B0C, (short)0x1A56, (short)0x6973,
        (short)0x6F6B, (short)0x6120, (short)0x7261, (short)0x7665, (short)0x6E20, (short)0x7A61, (short)0x6E65, (short)0x736C, (short)0x6A69, (short)0x766F, (short)0x7374, (short)0x6931,
        (short)0x0E30, (short)0x0C06, (short)0x0355, (short)0x0404, (short)0x0C05, (short)0x4E6F, (short)0x7661, (short)0x6B31, (short)0x0D30, (short)0x0B06, (short)0x0355, (short)0x042A,
        (short)0x0C04, (short)0x4672, (short)0x616E, (short)0x3116, (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0513, (short)0x0D34, (short)0x3030, (short)0x3036, (short)0x3434,
        (short)0x3034, (short)0x3130, (short)0x3230, (short)0x3123, (short)0x3021, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x1A46, (short)0x7261, (short)0x6E20, (short)0x4E6F,
        (short)0x7661, (short)0x6B20, (short)0x2865, (short)0x4F49, (short)0x202D, (short)0x2070, (short)0x7269, (short)0x6A61, (short)0x7661, (short)0x2930, (short)0x7630, (short)0x1006,
        (short)0x072A, (short)0x8648, (short)0xCE3D, (short)0x0201, (short)0x0605, (short)0x2B81, (short)0x0400
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x04A0, (short)0xF4FE, (short)0xCE88, (short)0x1ECE, (short)0xC472, (short)0x124C, (short)0x5B81, (short)0xFEE9, (short)0x18BC, (short)0xBBC7, (short)0x4171, (short)0x64B6,
        (short)0x0220, (short)0x478B, (short)0x9DE3, (short)0xE0DF, (short)0x1778, (short)0x0AA3, (short)0x5656, (short)0x2E1D, (short)0x8C55, (short)0x76D9, (short)0xDD2B, (short)0xF4E2,
        (short)0x755B, (short)0xD879, (short)0x922D, (short)0x77CA, (short)0x3985, (short)0x3AA6, (short)0x3E6F, (short)0xD62D, (short)0xC46C, (short)0x4BB1, (short)0xEC4A, (short)0x2A9F,
        (short)0xE324, (short)0x232C, (short)0xE611, (short)0x307D, (short)0x45B6, (short)0xA1A5, (short)0xA48B, (short)0xCCD0, (short)0x0237, (short)0xA7C6, (short)0xA5C8, (short)0x63E7,
        (short)0x29A3, (short)0x8202, (short)0x8230, (short)0x8202, (short)0x7E30, (short)0x0C06, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0230
    };
    private static final short[] RUN3 = new short[] {
        (short)0x301F, (short)0x0603, (short)0x551D, (short)0x2304, (short)0x1830, (short)0x1680, (short)0x145E, (short)0x4931, (short)0x1505, (short)0x4DFB, (short)0x8F0C, (short)0x75F9,
        (short)0x566A, (short)0x759A, (short)0xA0B6, (short)0xC408, (short)0x9930, (short)0x8186, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0101, (short)0x047A,
        (short)0x3078, (short)0x3049, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3002, (short)0x863D, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F73,
        (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6461, (short)0x7461, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6372, (short)0x742F,
        (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D65, (short)0x6964, (short)0x2D76, (short)0x6973, (short)0x6F6B, (short)0x612D, (short)0x7261, (short)0x7665,
        (short)0x6E2E, (short)0x6365, (short)0x7230, (short)0x2B06, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0730, (short)0x0186, (short)0x1F68, (short)0x7474, (short)0x703A,
        (short)0x2F2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D6F, (short)0x6373, (short)0x702E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F65,
        (short)0x6964, (short)0x3047, (short)0x0603, (short)0x551D, (short)0x2004, (short)0x4030, (short)0x3E30, (short)0x3C06, (short)0x0A2B, (short)0x0601, (short)0x0401, (short)0xAF59,
        (short)0x0B01, (short)0x0130, (short)0x2E30, (short)0x2C06, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0702, (short)0x0116, (short)0x2068, (short)0x7474, (short)0x7073,
        (short)0x3A2F, (short)0x2F77, (short)0x7777, (short)0x2E73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63,
        (short)0x7073, (short)0x2F30, (short)0x1306, (short)0x0355, (short)0x1D25, (short)0x040C, (short)0x300A, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0302,
        (short)0x304E, (short)0x0603, (short)0x551D, (short)0x1F04, (short)0x4730, (short)0x4530, (short)0x43A0, (short)0x41A0, (short)0x3F86, (short)0x3D68, (short)0x7474, (short)0x703A,
        (short)0x2F2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D64, (short)0x6174, (short)0x612E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63,
        (short)0x726C, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6569, (short)0x642D, (short)0x7669, (short)0x736F, (short)0x6B61, (short)0x2D72,
        (short)0x6176, (short)0x656E, (short)0x2E63, (short)0x726C, (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04, (short)0x1604, (short)0x14CF, (short)0x89E1, (short)0xFD00
    };
    private static final short[] RUN4 = new short[] {
        (short)0x5B42, (short)0x8A26, (short)0xD587, (short)0xA4CB, (short)0xEB71, (short)0x03C4, (short)0x61A3, (short)0x1730, (short)0x0E06, (short)0x0355, (short)0x1D0F, (short)0x0101,
        (short)0xFF04, (short)0x0403, (short)0x0207, (short)0x8030, (short)0x6606, (short)0x0D2B, (short)0x0601, (short)0x0401, (short)0x83C9, (short)0x2801, (short)0x0101, (short)0x0201,
        (short)0x0455, (short)0x1653, (short)0x6874, (short)0x7470, (short)0x7325, (short)0x3341, (short)0x2532, (short)0x4625, (short)0x3246, (short)0x7773, (short)0x2E73, (short)0x692D,
        (short)0x7472, (short)0x7573, (short)0x742E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2532, (short)0x4665, (short)0x7365, (short)0x692D, (short)0x6765, (short)0x7425,
        (short)0x3346, (short)0x736E, (short)0x2533, (short)0x4434, (short)0x3030, (short)0x3036, (short)0x3434, (short)0x3034, (short)0x3130, (short)0x3231, (short)0x2532, (short)0x3663,
        (short)0x6125, (short)0x3344, (short)0x6569, (short)0x642D, (short)0x6361, (short)0x2D68, (short)0x6967, (short)0x6830, (short)0x7F06, (short)0x0D2B, (short)0x0601, (short)0x0401,
        (short)0x83C9, (short)0x2801, (short)0x0101, (short)0x0301, (short)0x046E, (short)0x166C, (short)0x6874, (short)0x7470, (short)0x7325, (short)0x3341, (short)0x2532, (short)0x4625,
        (short)0x3246, (short)0x7773, (short)0x2E73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2532, (short)0x4665,
        (short)0x7365, (short)0x692D, (short)0x7661, (short)0x6C69, (short)0x6461, (short)0x7465, (short)0x2533, (short)0x4673, (short)0x6E25, (short)0x3344, (short)0x3430, (short)0x3030,
        (short)0x3634, (short)0x3430, (short)0x3431, (short)0x3032, (short)0x3125, (short)0x3236, (short)0x6361, (short)0x2533, (short)0x4465, (short)0x6964, (short)0x2D63, (short)0x612D,
        (short)0x6869, (short)0x6768, (short)0x2532, (short)0x3665, (short)0x7365, (short)0x6925, (short)0x3344, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x3030,
        (short)0x300A, (short)0x0608, (short)0x2A86, (short)0x48CE, (short)0x3D04, (short)0x0303, (short)0x0368
    };
    private static final short[] RUN5 = new short[] {
        (short)0x3065, (short)0x0230, (short)0x36B3, (short)0xF50A, (short)0x8914, (short)0x9B8A, (short)0xBC37, (short)0xC711, (short)0x6FF5, (short)0x7254, (short)0x17F8, (short)0x30C7,
        (short)0x295B, (short)0xA664, (short)0x6C9E, (short)0xB46F, (short)0x0B43, (short)0x0138, (short)0x166C, (short)0x2B69, (short)0x8880, (short)0x36F9, (short)0x7EDD, (short)0x7667,
        (short)0xE7B7, (short)0x7588, (short)0x0231
    };
    private static final short[] RUN6 = new short[] {
        (short)0xF994, (short)0xCAF0, (short)0x029E, (short)0x9EC8, (short)0xF448, (short)0x6D93, (short)0x2C59, (short)0xD489, (short)0x16B5, (short)0x9307, (short)0xCD66, (short)0xE74E,
        (short)0xD58F, (short)0x7EC1, (short)0xB2C4, (short)0x315A, (short)0x637A, (short)0xFA88, (short)0xE65A, (short)0x6DAA, (short)0x1CEB, (short)0x8DD2, (short)0x6D83, (short)0xF429
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1263];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)397) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(398 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(398 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(402 + p++)] = (byte)(w >> 8);
            if (p < (short)118) b[(short)(402 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(521 + p++)] = (byte)(w >> 8);
            if (p < (short)359) b[(short)(521 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(881 + p++)] = (byte)(w >> 8);
            if (p < (short)278) b[(short)(881 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(1160 + p++)] = (byte)(w >> 8);
            if (p < (short)54) b[(short)(1160 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(1215 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(1215 + p++)] = (byte)w;
        }
    }
}

final class P15DataCERT_SIGN {
    private P15DataCERT_SIGN() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x056F, (short)0x3082, (short)0x04F5, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x1454, (short)0xDE20, (short)0xFBAE, (short)0xE0D9, (short)0xB783,
        (short)0xA0EA, (short)0xBFA2, (short)0xC5F3, (short)0x6B72, (short)0xD8C5, (short)0xD530, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6231, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1C30,
        (short)0x1A06, (short)0x0355, (short)0x0403, (short)0x0C13, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2050, (short)0x6F64,
        (short)0x7069, (short)0x7330, (short)0x1E17, (short)0x0D32, (short)0x3230, (short)0x3430, (short)0x3530, (short)0x3932, (short)0x3534, (short)0x335A, (short)0x170D, (short)0x3332,
        (short)0x3033, (short)0x3239, (short)0x3233, (short)0x3539, (short)0x3539, (short)0x5A30, (short)0x81C4, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613,
        (short)0x0253, (short)0x4931, (short)0x1230, (short)0x1006, (short)0x0355, (short)0x0408, (short)0x0C09, (short)0x536C, (short)0x6F76, (short)0x656E, (short)0x696A, (short)0x6131,
        (short)0x1B30, (short)0x1906, (short)0x0355, (short)0x040B, (short)0x0C12, (short)0x452D, (short)0x6F73, (short)0x6562, (short)0x6E61, (short)0x2069, (short)0x7A6B, (short)0x617A,
        (short)0x6E69, (short)0x6361, (short)0x3129, (short)0x3027, (short)0x0603, (short)0x5504, (short)0x0B0C, (short)0x204B, (short)0x7661, (short)0x6C69, (short)0x6669, (short)0x6369,
        (short)0x7261, (short)0x6E69, (short)0x2065, (short)0x6C65, (short)0x6B74, (short)0x726F, (short)0x6E73, (short)0x6B69, (short)0x2070, (short)0x6F64, (short)0x7069, (short)0x7331,
        (short)0x0E30, (short)0x0C06, (short)0x0355, (short)0x0404, (short)0x0C05, (short)0x4E6F, (short)0x7661, (short)0x6B31, (short)0x0D30, (short)0x0B06, (short)0x0355, (short)0x042A,
        (short)0x0C04, (short)0x4672, (short)0x616E, (short)0x3116, (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0513, (short)0x0D34, (short)0x3030, (short)0x3036, (short)0x3434,
        (short)0x3034, (short)0x3030, (short)0x3136, (short)0x3122, (short)0x3020, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x1946, (short)0x7261, (short)0x6E20, (short)0x4E6F,
        (short)0x7661, (short)0x6B20, (short)0x2865, (short)0x4F49, (short)0x202D, (short)0x2070, (short)0x6F64, (short)0x7069, (short)0x7329, (short)0x3076, (short)0x3010, (short)0x0607,
        (short)0x2A86, (short)0x48CE, (short)0x3D02, (short)0x0106, (short)0x052B, (short)0x8104
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x049D, (short)0x58CD, (short)0xF5A8, (short)0xA365, (short)0x5AB1, (short)0xE248, (short)0xB473, (short)0x250A, (short)0x7BB2, (short)0x75BC, (short)0xCA08, (short)0xD81C,
        (short)0x4F49, (short)0x88E7, (short)0x381F, (short)0x6617, (short)0xA6D0, (short)0x599E, (short)0x2BBE, (short)0x50DB, (short)0xE010, (short)0xB50E, (short)0xC09E, (short)0x45E1,
        (short)0xCE7B, (short)0x9808, (short)0x7319, (short)0x3B0A, (short)0x1D66, (short)0xEA3F, (short)0x55AC, (short)0x8BED, (short)0xAAB7, (short)0x2ED1, (short)0xEA36, (short)0xA147,
        (short)0x9F50, (short)0x1FAD, (short)0x60D1, (short)0xFA66, (short)0x0259, (short)0xD42E, (short)0xE5C4, (short)0x75A9, (short)0x9FCC, (short)0x634D, (short)0x6B0F, (short)0x8A2B,
        (short)0x6AA3, (short)0x8203, (short)0x0730, (short)0x8203, (short)0x0330, (short)0x0C06, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0230
    };
    private static final short[] RUN3 = new short[] {
        (short)0x301F, (short)0x0603, (short)0x551D, (short)0x2304, (short)0x1830, (short)0x1680, (short)0x14F5, (short)0xC200
    };
    private static final short[] RUN4 = new short[] {
        (short)0x3494, (short)0x06C2, (short)0x08AC, (short)0x6B7D, (short)0x6D1D, (short)0xAA35, (short)0xA824, (short)0x4116, (short)0xE930, (short)0x8180, (short)0x0608, (short)0x2B06,
        (short)0x0105, (short)0x0507, (short)0x0101, (short)0x0474, (short)0x3072, (short)0x3043, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3002, (short)0x8637,
        (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6461, (short)0x7461, (short)0x2E67, (short)0x6F76,
        (short)0x2E73, (short)0x692F, (short)0x6372, (short)0x742F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D65, (short)0x6964, (short)0x2D70, (short)0x6F64,
        (short)0x7069, (short)0x732E, (short)0x6365, (short)0x7230, (short)0x2B06, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0730, (short)0x0186, (short)0x1F68, (short)0x7474,
        (short)0x703A, (short)0x2F2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D6F, (short)0x6373, (short)0x702E, (short)0x676F, (short)0x762E, (short)0x7369,
        (short)0x2F65, (short)0x6964, (short)0x3052, (short)0x0603, (short)0x551D, (short)0x2004, (short)0x4B30, (short)0x4930, (short)0x0906, (short)0x0704
    };
    private static final short[] RUN5 = new short[] {
        (short)0x8BEC, (short)0x4001, (short)0x0230, (short)0x3C06, (short)0x0A2B, (short)0x0601, (short)0x0401, (short)0xAF59, (short)0x0901, (short)0x0130, (short)0x2E30, (short)0x2C06,
        (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0702, (short)0x0116, (short)0x2068, (short)0x7474, (short)0x7073, (short)0x3A2F, (short)0x2F77, (short)0x7777, (short)0x2E73,
        (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63, (short)0x7073, (short)0x2F30, (short)0x8198, (short)0x0608,
        (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0103, (short)0x0481, (short)0x8B30, (short)0x8188, (short)0x3008, (short)0x0606, (short)0x0400
    };
    private static final short[] RUN6 = new short[] {
        (short)0x8E46, (short)0x0101, (short)0x3008, (short)0x0606, (short)0x0400
    };
    private static final short[] RUN7 = new short[] {
        (short)0x8E46, (short)0x0104, (short)0x3013, (short)0x0606, (short)0x0400
    };
    private static final short[] RUN8 = new short[] {
        (short)0x8E46, (short)0x0106, (short)0x3009, (short)0x0607, (short)0x0400
    };
    private static final short[] RUN9 = new short[] {
        (short)0x8E46, (short)0x0106, (short)0x0130, (short)0x5D06, (short)0x0604
    };
    private static final short[] RUN10 = new short[] {
        (short)0x8E46, (short)0x0105, (short)0x3053, (short)0x3026, (short)0x1620, (short)0x6874, (short)0x7470, (short)0x733A, (short)0x2F2F, (short)0x7777, (short)0x772E, (short)0x7369,
        (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6370, (short)0x732F, (short)0x1302, (short)0x736C, (short)0x3029,
        (short)0x1623, (short)0x6874, (short)0x7470, (short)0x733A, (short)0x2F2F, (short)0x7777, (short)0x772E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67,
        (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6370, (short)0x732D, (short)0x656E, (short)0x2F13, (short)0x0265, (short)0x6E30, (short)0x4806, (short)0x0355, (short)0x1D1F,
        (short)0x0441, (short)0x303F, (short)0x303D, (short)0xA03B, (short)0xA039, (short)0x8637, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F73, (short)0x692D, (short)0x7472,
        (short)0x7573, (short)0x742D, (short)0x6461, (short)0x7461, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6372, (short)0x6C2F, (short)0x7369, (short)0x2D74,
        (short)0x7275, (short)0x7374, (short)0x2D65, (short)0x6964, (short)0x2D70, (short)0x6F64, (short)0x7069, (short)0x732E, (short)0x6372, (short)0x6C30, (short)0x1D06, (short)0x0355,
        (short)0x1D0E, (short)0x0416, (short)0x0414, (short)0xCEF8, (short)0x2C50, (short)0x2E42, (short)0x16DF, (short)0x9848, (short)0x8CCA, (short)0x5E65, (short)0xBDAA, (short)0x64EA,
        (short)0x7FB0, (short)0x300E, (short)0x0603, (short)0x551D, (short)0x0F01, (short)0x01FF, (short)0x0404, (short)0x0302, (short)0x0640, (short)0x3066, (short)0x060D, (short)0x2B06,
        (short)0x0104, (short)0x0183, (short)0xC928, (short)0x0101, (short)0x0102, (short)0x0104, (short)0x5516, (short)0x5368, (short)0x7474, (short)0x7073, (short)0x2533, (short)0x4125,
        (short)0x3246, (short)0x2532, (short)0x4677, (short)0x732E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x6925,
        (short)0x3246, (short)0x6573, (short)0x6569, (short)0x2D67, (short)0x6574, (short)0x2533, (short)0x4673, (short)0x6E25, (short)0x3344, (short)0x3430, (short)0x3030, (short)0x3634,
        (short)0x3430, (short)0x3430, (short)0x3031, (short)0x3725, (short)0x3236, (short)0x6361, (short)0x2533, (short)0x4465, (short)0x6964, (short)0x2D63, (short)0x612D, (short)0x7369,
        (short)0x676E, (short)0x307F, (short)0x060D, (short)0x2B06, (short)0x0104, (short)0x0183, (short)0xC928, (short)0x0101, (short)0x0103, (short)0x0104, (short)0x6E16, (short)0x6C68,
        (short)0x7474, (short)0x7073, (short)0x2533, (short)0x4125, (short)0x3246, (short)0x2532, (short)0x4677, (short)0x732E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374,
        (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x6925, (short)0x3246, (short)0x6573, (short)0x6569, (short)0x2D76, (short)0x616C, (short)0x6964, (short)0x6174, (short)0x6525,
        (short)0x3346, (short)0x736E, (short)0x2533, (short)0x4434, (short)0x3030, (short)0x3036, (short)0x3434, (short)0x3034, (short)0x3030, (short)0x3137, (short)0x2532, (short)0x3663,
        (short)0x6125, (short)0x3344, (short)0x6569, (short)0x642D, (short)0x6361, (short)0x2D73, (short)0x6967, (short)0x6E25, (short)0x3236, (short)0x6573, (short)0x6569, (short)0x2533,
        (short)0x4430, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0303,
        (short)0x6800
    };
    private static final short[] RUN11 = new short[] {
        (short)0x3065, (short)0x0230, (short)0x148B, (short)0x11D3, (short)0x881E, (short)0x3F11, (short)0x2F07, (short)0x4116, (short)0xB911, (short)0xF236, (short)0x3475, (short)0xA2C6,
        (short)0x38FF, (short)0xB7EB, (short)0xD1FB, (short)0xC812, (short)0xB74A, (short)0x841D, (short)0x9D0C, (short)0xA460, (short)0xFC59, (short)0xAF2C, (short)0xD604, (short)0x8EDA,
        (short)0xA260, (short)0xF4F1, (short)0x0231
    };
    private static final short[] RUN12 = new short[] {
        (short)0xC17B, (short)0xBCD5, (short)0x7DAD, (short)0xDF73, (short)0xE5FD, (short)0xF7E8, (short)0xDC62, (short)0x92CB, (short)0xFDEC, (short)0xD15F, (short)0xEE63, (short)0xB9FA,
        (short)0xE164, (short)0x10C5, (short)0x6134, (short)0x5023, (short)0x188C, (short)0xC301, (short)0x4BEE, (short)0xDC3F, (short)0x09A8, (short)0xBF83, (short)0x68F7, (short)0x436A
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1395];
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
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)396) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(397 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(397 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(401 + p++)] = (byte)(w >> 8);
            if (p < (short)118) b[(short)(401 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(520 + p++)] = (byte)(w >> 8);
            if (p < (short)15) b[(short)(520 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(536 + p++)] = (byte)(w >> 8);
            if (p < (short)164) b[(short)(536 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(701 + p++)] = (byte)(w >> 8);
            if (p < (short)91) b[(short)(701 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(793 + p++)] = (byte)(w >> 8);
            if (p < (short)9) b[(short)(793 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(803 + p++)] = (byte)(w >> 8);
            if (p < (short)9) b[(short)(803 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(813 + p++)] = (byte)(w >> 8);
            if (p < (short)9) b[(short)(813 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(823 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(823 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(834 + p++)] = (byte)(w >> 8);
            if (p < (short)457) b[(short)(834 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(1292 + p++)] = (byte)(w >> 8);
            if (p < (short)54) b[(short)(1292 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(1347 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(1347 + p++)] = (byte)w;
        }
    }
}

final class P15DataCERT_CA1 {
    private P15DataCERT_CA1() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x037B, (short)0x3082, (short)0x0302, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x1461, (short)0x577D, (short)0x1934, (short)0xDC4F, (short)0x5F89,
        (short)0xE580, (short)0x79D7, (short)0x85FD, (short)0xBE28, (short)0xE375, (short)0xA730, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6031, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1A30,
        (short)0x1806, (short)0x0355, (short)0x0403, (short)0x0C11, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F,
        (short)0x7430, (short)0x1E17, (short)0x0D32, (short)0x3230, (short)0x3331, (short)0x3831, (short)0x3132, (short)0x3332, (short)0x335A, (short)0x170D, (short)0x3432, (short)0x3036,
        (short)0x3135, (short)0x3233, (short)0x3539, (short)0x3539, (short)0x5A30, (short)0x6831, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349,
        (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F,
        (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31,
        (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x2230, (short)0x2006, (short)0x0355, (short)0x0403, (short)0x0C19, (short)0x5349, (short)0x2D54, (short)0x5255,
        (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2056, (short)0x6973, (short)0x6F6B, (short)0x6120, (short)0x7261, (short)0x7665, (short)0x6E30, (short)0x7630, (short)0x1006,
        (short)0x072A, (short)0x8648, (short)0xCE3D, (short)0x0201, (short)0x0605, (short)0x2B81, (short)0x0400
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x0404, (short)0xDB6C, (short)0x09C3, (short)0xE7F3, (short)0x8C1D, (short)0xD274, (short)0xF34B, (short)0x8731, (short)0xA7CB, (short)0xE132, (short)0x85FB, (short)0x2D34,
        (short)0x1173, (short)0xE76B, (short)0x0B21, (short)0x5AE0, (short)0x7468, (short)0x60A0, (short)0x35F2, (short)0x396F, (short)0x9D19, (short)0x11DF, (short)0xE808, (short)0xAD68,
        (short)0x62C8, (short)0xFDA3, (short)0xBD6F, (short)0x0F49, (short)0x125D, (short)0x4BEF, (short)0xA6AE, (short)0xCF2D, (short)0x51EC, (short)0x09EE, (short)0xC504, (short)0x5EC0,
        (short)0xF032, (short)0xBCDB, (short)0x2B1B, (short)0xF333, (short)0x6B65, (short)0x5FD5, (short)0x4DCF, (short)0xE9B7, (short)0xFE57, (short)0xD2CD, (short)0x8E6D, (short)0x15B8,
        (short)0xFCA3, (short)0x8201, (short)0x7330, (short)0x8201, (short)0x6F30, (short)0x1206, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0830, (short)0x0601,
        (short)0x01FF, (short)0x0201
    };
    private static final short[] RUN3 = new short[] {
        (short)0x301F, (short)0x0603, (short)0x551D, (short)0x2304, (short)0x1830, (short)0x1680, (short)0x145B, (short)0xB2C2, (short)0x4B5D, (short)0x222C, (short)0xB95B, (short)0x68B8,
        (short)0x2342, (short)0x2FAD, (short)0x2139, (short)0xB7D8, (short)0xA230, (short)0x7E06, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0701, (short)0x0104, (short)0x7230,
        (short)0x7030, (short)0x4106, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0730, (short)0x0286, (short)0x3568, (short)0x7474, (short)0x703A, (short)0x2F2F, (short)0x7369,
        (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D64, (short)0x6174, (short)0x612E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63, (short)0x7274, (short)0x2F73,
        (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6569, (short)0x642D, (short)0x726F, (short)0x6F74, (short)0x2E63, (short)0x6572, (short)0x302B, (short)0x0608,
        (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3001, (short)0x861F, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573,
        (short)0x742D, (short)0x6F63, (short)0x7370, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6569, (short)0x6430, (short)0x4106, (short)0x0355, (short)0x1D20,
        (short)0x043A, (short)0x3038, (short)0x3036, (short)0x0604, (short)0x551D, (short)0x2000
    };
    private static final short[] RUN4 = new short[] {
        (short)0x302E, (short)0x302C, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0201, (short)0x1620, (short)0x6874, (short)0x7470, (short)0x733A, (short)0x2F2F,
        (short)0x7777, (short)0x772E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6370, (short)0x732F,
        (short)0x3046, (short)0x0603, (short)0x551D, (short)0x1F04, (short)0x3F30, (short)0x3D30, (short)0x3BA0, (short)0x39A0, (short)0x3786, (short)0x3568, (short)0x7474, (short)0x703A,
        (short)0x2F2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D64, (short)0x6174, (short)0x612E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63,
        (short)0x726C, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6569, (short)0x642D, (short)0x726F, (short)0x6F74, (short)0x2E63, (short)0x726C,
        (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04, (short)0x1604, (short)0x145E, (short)0x4931, (short)0x1505, (short)0x4DFB, (short)0x8F0C, (short)0x75F9, (short)0x566A,
        (short)0x759A, (short)0xA0B6, (short)0xC408, (short)0x9930, (short)0x0E06, (short)0x0355, (short)0x1D0F, (short)0x0101, (short)0xFF04, (short)0x0403, (short)0x0201, (short)0x0630,
        (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0303, (short)0x6700
    };
    private static final short[] RUN5 = new short[] {
        (short)0x3064, (short)0x0230, (short)0x68B9, (short)0x8A39, (short)0xFBCB, (short)0x5543, (short)0x32E6, (short)0xD22C, (short)0x5144, (short)0x8D01, (short)0xA7C6, (short)0x79C4,
        (short)0x6FF5
    };
    private static final short[] RUN6 = new short[] {
        (short)0x0AE0, (short)0x4084, (short)0x3A45, (short)0xEE61, (short)0xCEB4, (short)0x97BB, (short)0x9122, (short)0xB361, (short)0xA482, (short)0xA5E1, (short)0x1C59, (short)0xFE4A,
        (short)0x9D02, (short)0x3044, (short)0xDC69, (short)0xFC34, (short)0xB4AD, (short)0xDDDD, (short)0xE34F, (short)0x1F58, (short)0xC6C2, (short)0x4E5A, (short)0x3CF3, (short)0xB525,
        (short)0x0964, (short)0x8AF9, (short)0x5368, (short)0x725C, (short)0xA3F4, (short)0xA781, (short)0x3574, (short)0x68FB, (short)0x9272, (short)0xDB3A, (short)0x871F, (short)0xA58E,
        (short)0x9F75, (short)0x6500
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[895];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)301) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(302 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(302 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(306 + p++)] = (byte)(w >> 8);
            if (p < (short)124) b[(short)(306 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(431 + p++)] = (byte)(w >> 8);
            if (p < (short)179) b[(short)(431 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(611 + p++)] = (byte)(w >> 8);
            if (p < (short)181) b[(short)(611 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(793 + p++)] = (byte)(w >> 8);
            if (p < (short)26) b[(short)(793 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(820 + p++)] = (byte)(w >> 8);
            if (p < (short)75) b[(short)(820 + p++)] = (byte)w;
        }
    }
}

final class P15DataCERT_CA2 {
    private P15DataCERT_CA2() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x0562, (short)0x3082, (short)0x03CA, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x0C60, (short)0xCCE6, (short)0x5C00
    };
    private static final short[] RUN1 = new short[] {
        (short)0x571D, (short)0xD226, (short)0x300D, (short)0x0609, (short)0x2A86, (short)0x4886, (short)0xF70D, (short)0x0101, (short)0x0B05
    };
    private static final short[] RUN2 = new short[] {
        (short)0x305C, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30, (short)0x1A06, (short)0x0355, (short)0x040A,
        (short)0x1313, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E, (short)0x696A, (short)0x6131, (short)0x1730,
        (short)0x1506, (short)0x0355, (short)0x0461, (short)0x130E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635, (short)0x3939, (short)0x3537, (short)0x3116,
        (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0313, (short)0x0D53, (short)0x492D, (short)0x5452, (short)0x5553, (short)0x5420, (short)0x526F, (short)0x6F74, (short)0x301E,
        (short)0x170D, (short)0x3232, (short)0x3033, (short)0x3231, (short)0x3130, (short)0x3031, (short)0x3136, (short)0x5A17, (short)0x0D33, (short)0x3731, (short)0x3232, (short)0x3131,
        (short)0x3033, (short)0x3131, (short)0x365A, (short)0x3062, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30,
        (short)0x1A06, (short)0x0355, (short)0x040A, (short)0x0C13, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E,
        (short)0x696A, (short)0x6131, (short)0x1730, (short)0x1506, (short)0x0355, (short)0x0461, (short)0x0C0E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635,
        (short)0x3939, (short)0x3537, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x1353, (short)0x492D, (short)0x5452, (short)0x5553, (short)0x5420,
        (short)0x6549, (short)0x4420, (short)0x506F, (short)0x6470, (short)0x6973, (short)0x3076, (short)0x3010, (short)0x0607, (short)0x2A86, (short)0x48CE, (short)0x3D02, (short)0x0106,
        (short)0x052B, (short)0x8104
    };
    private static final short[] RUN3 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN4 = new short[] {
        (short)0x0443, (short)0xE59A, (short)0x0A7A, (short)0xC61D, (short)0x2EA8, (short)0x75D8, (short)0xF56E, (short)0xA85A, (short)0x5CC1, (short)0x260F, (short)0x377A, (short)0xD56B,
        (short)0x5407, (short)0xF084, (short)0x4806, (short)0x881A, (short)0x3B6A, (short)0xCBDF, (short)0x6942, (short)0x6F6A, (short)0x66C0, (short)0x2854, (short)0xCC0D, (short)0xFD78,
        (short)0x5AE7, (short)0x28CE, (short)0xE77B, (short)0x0590, (short)0x3D7E, (short)0x2C9F, (short)0xA440, (short)0x1B0D, (short)0x9742, (short)0x3C35, (short)0x1CD8, (short)0x412A,
        (short)0xCD48, (short)0x250E, (short)0x70CD, (short)0x23DD, (short)0x3A71, (short)0xDA36, (short)0xF486, (short)0x1264, (short)0x8D39, (short)0xEB76, (short)0xEBED, (short)0x02BA,
        (short)0x0DA3, (short)0x8202, (short)0x4A30, (short)0x8202, (short)0x4630, (short)0x1206, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0830, (short)0x0601,
        (short)0x01FF, (short)0x0201
    };
    private static final short[] RUN5 = new short[] {
        (short)0x300E, (short)0x0603, (short)0x551D, (short)0x0F01, (short)0x01FF, (short)0x0404, (short)0x0302, (short)0x0106, (short)0x3041, (short)0x0603, (short)0x551D, (short)0x2004,
        (short)0x3A30, (short)0x3830, (short)0x3606, (short)0x0455, (short)0x1D20
    };
    private static final short[] RUN6 = new short[] {
        (short)0x302E, (short)0x302C, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0201, (short)0x1620, (short)0x6874, (short)0x7470, (short)0x733A, (short)0x2F2F,
        (short)0x7777, (short)0x772E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6370, (short)0x732F,
        (short)0x3069, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0101, (short)0x045D, (short)0x305B, (short)0x3036, (short)0x0608, (short)0x2B06, (short)0x0105,
        (short)0x0507, (short)0x3002, (short)0x862A, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F77, (short)0x7777, (short)0x2E63, (short)0x612E, (short)0x676F, (short)0x762E,
        (short)0x7369, (short)0x2F63, (short)0x7274, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x726F, (short)0x6F74, (short)0x2E63, (short)0x7274,
        (short)0x3021, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3001, (short)0x8615, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F6F, (short)0x6373,
        (short)0x702E, (short)0x6361, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x6930, (short)0x8201, (short)0x3C06, (short)0x0355, (short)0x1D1F, (short)0x0482, (short)0x0133,
        (short)0x3082, (short)0x012F, (short)0x3081, (short)0xB7A0, (short)0x81B4, (short)0xA081, (short)0xB186, (short)0x2A68, (short)0x7474, (short)0x703A, (short)0x2F2F, (short)0x7777,
        (short)0x772E, (short)0x6361, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6372, (short)0x6C2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374,
        (short)0x2D72, (short)0x6F6F, (short)0x742E, (short)0x6372, (short)0x6C86, (short)0x8182, (short)0x6C64, (short)0x6170, (short)0x3A2F, (short)0x2F78, (short)0x3530, (short)0x302E,
        (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63, (short)0x6E3D, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2532, (short)0x3052, (short)0x6F6F,
        (short)0x742C, (short)0x6F72, (short)0x6761, (short)0x6E69, (short)0x7A61, (short)0x7469, (short)0x6F6E, (short)0x4964, (short)0x656E, (short)0x7469, (short)0x6669, (short)0x6572,
        (short)0x3D56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x372C, (short)0x6F3D, (short)0x5265, (short)0x7075, (short)0x626C,
        (short)0x696B, (short)0x6125, (short)0x3230, (short)0x536C, (short)0x6F76, (short)0x656E, (short)0x696A, (short)0x612C, (short)0x633D, (short)0x5349, (short)0x3F63, (short)0x6572,
        (short)0x7469, (short)0x6669, (short)0x6361, (short)0x7465, (short)0x5265, (short)0x766F, (short)0x6361, (short)0x7469, (short)0x6F6E, (short)0x4C69, (short)0x7374, (short)0x3073,
        (short)0xA071, (short)0xA06F, (short)0xA46D, (short)0x306B, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30,
        (short)0x1A06, (short)0x0355, (short)0x040A, (short)0x1313, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E,
        (short)0x696A, (short)0x6131, (short)0x1730, (short)0x1506, (short)0x0355, (short)0x0461, (short)0x130E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635,
        (short)0x3939, (short)0x3537, (short)0x3116, (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0313, (short)0x0D53, (short)0x492D, (short)0x5452, (short)0x5553, (short)0x5420,
        (short)0x526F, (short)0x6F74, (short)0x310D, (short)0x300B, (short)0x0603, (short)0x5504, (short)0x0313, (short)0x0443, (short)0x524C, (short)0x3130, (short)0x1306, (short)0x0355,
        (short)0x1D23, (short)0x040C, (short)0x300A, (short)0x8008, (short)0x4CA3, (short)0xC368, (short)0x5E08, (short)0x0263, (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04,
        (short)0x1604, (short)0x14F5, (short)0xC200
    };
    private static final short[] RUN7 = new short[] {
        (short)0x3494, (short)0x06C2, (short)0x08AC, (short)0x6B7D, (short)0x6D1D, (short)0xAA35, (short)0xA824, (short)0x4116, (short)0xE930, (short)0x0D06, (short)0x092A, (short)0x8648,
        (short)0x86F7, (short)0x0D01, (short)0x010B, (short)0x0500
    };
    private static final short[] RUN8 = new short[] {
        (short)0x0382, (short)0x0181
    };
    private static final short[] RUN9 = new short[] {
        (short)0x9656, (short)0x1058, (short)0x5543, (short)0x7632, (short)0xFD26, (short)0xB470, (short)0x35FF, (short)0x35F5, (short)0x7D75, (short)0x6A1F, (short)0xCE34, (short)0x94B4,
        (short)0xECB3, (short)0xCE95, (short)0x7E9E, (short)0x69B6, (short)0x5F18, (short)0xD53A, (short)0x527A, (short)0xE613, (short)0xA940, (short)0x6E38, (short)0x3C73, (short)0xCE7F,
        (short)0x355A, (short)0x0758, (short)0x60EA, (short)0xB247, (short)0x337F, (short)0x35A5, (short)0x415C, (short)0x8E63, (short)0xDA0C, (short)0x50AB, (short)0xF0E5, (short)0xF2AB,
        (short)0xA285, (short)0x3BB7, (short)0x40F2, (short)0x0706, (short)0x7F4C, (short)0x2AFE, (short)0x1619, (short)0x12BD, (short)0xDFC1, (short)0x0760, (short)0x609F, (short)0x067A,
        (short)0xC294, (short)0xB763, (short)0xC47E, (short)0x67E0, (short)0x55BE, (short)0x84EC, (short)0x4F21, (short)0x1452, (short)0x48BC, (short)0xD104, (short)0x4B2C, (short)0xB80F,
        (short)0x08FB, (short)0x9903, (short)0x601A, (short)0xE949, (short)0xEF8C, (short)0xCE68, (short)0x45E8, (short)0x6FB2, (short)0xA45A, (short)0x3F16, (short)0x520A, (short)0xB687,
        (short)0xEB9F, (short)0x8C2B, (short)0x5FD5, (short)0xE454, (short)0x60A3, (short)0xFF2A, (short)0x68CC, (short)0x9F51, (short)0x61B2, (short)0x0270, (short)0x4B35, (short)0x1F88,
        (short)0xDA7C, (short)0x4AD8, (short)0x58E5, (short)0x2DA5, (short)0x7855, (short)0xD93F, (short)0xE49B, (short)0x3CFC, (short)0xCF78, (short)0xFF66, (short)0x31AF, (short)0x2BF7,
        (short)0x8FF4, (short)0x7165, (short)0xF3B7, (short)0xC29F, (short)0xC929, (short)0xD2CC, (short)0x1009, (short)0xB8DE, (short)0xFA9B, (short)0xEB1C, (short)0x6FCF, (short)0x7E92,
        (short)0x34AD, (short)0xEE57, (short)0xD7E8, (short)0xBFF5, (short)0x7BB6, (short)0xFC86, (short)0x6289, (short)0x09AF, (short)0xCA61, (short)0x78EB, (short)0x5576, (short)0x1B94,
        (short)0x061D, (short)0x78A9, (short)0xAD5A, (short)0x4E13, (short)0x8872, (short)0x0F3C, (short)0x2BF6, (short)0xBEA5, (short)0x8D97, (short)0xEBDF, (short)0x4416, (short)0x7EF5,
        (short)0x200D, (short)0xE2E9, (short)0x8680, (short)0x8DB5, (short)0xEDE5, (short)0xDC09, (short)0xC61F, (short)0x038F, (short)0x7C0C, (short)0xB13D, (short)0x42BE, (short)0xA0EA,
        (short)0x19A1, (short)0x3D99, (short)0x0F7C, (short)0x517B, (short)0xBC6A, (short)0xB943, (short)0x5ABD, (short)0x046B, (short)0xEB36, (short)0xEADF, (short)0x1539, (short)0x4753,
        (short)0x3991, (short)0xBB17, (short)0x871C, (short)0xD09E, (short)0x0D17, (short)0x0CD6, (short)0xFC8C, (short)0x6703, (short)0x4CB9, (short)0x8217, (short)0x9994, (short)0xCDC4,
        (short)0xECEA, (short)0x8DE4, (short)0x036A, (short)0xC5EF, (short)0x5853, (short)0xFFAA, (short)0x476F, (short)0x989A, (short)0x9215, (short)0xB264, (short)0x5542, (short)0xD5A6,
        (short)0xF0A9, (short)0x4073, (short)0xD86C, (short)0x2C74, (short)0x9387, (short)0xC01D, (short)0x906E, (short)0x6550, (short)0x33A6, (short)0x18DB, (short)0x52E7, (short)0x4324
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1382];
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
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)19) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(23 + p++)] = (byte)(w >> 8);
            if (p < (short)18) b[(short)(23 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(42 + p++)] = (byte)(w >> 8);
            if (p < (short)244) b[(short)(42 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(287 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(287 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(291 + p++)] = (byte)(w >> 8);
            if (p < (short)124) b[(short)(291 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(416 + p++)] = (byte)(w >> 8);
            if (p < (short)34) b[(short)(416 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(451 + p++)] = (byte)(w >> 8);
            if (p < (short)509) b[(short)(451 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(961 + p++)] = (byte)(w >> 8);
            if (p < (short)31) b[(short)(961 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(993 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(993 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(998 + p++)] = (byte)(w >> 8);
            if (p < (short)384) b[(short)(998 + p++)] = (byte)w;
        }
    }
}

final class P15DataCERT_CA3 {
    private P15DataCERT_CA3() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x0262, (short)0x3082, (short)0x01E8, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x145E, (short)0x851C, (short)0xBCFD, (short)0x5CDA, (short)0x6D08,
        (short)0xFDE1, (short)0x7FBB, (short)0x84EE, (short)0x0F96, (short)0x6E62, (short)0xF130, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6031, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1A30,
        (short)0x1806, (short)0x0355, (short)0x0403, (short)0x0C11, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F,
        (short)0x7430, (short)0x1E17, (short)0x0D32, (short)0x3230, (short)0x3331, (short)0x3531, (short)0x3034, (short)0x3335, (short)0x325A, (short)0x170D, (short)0x3437, (short)0x3036,
        (short)0x3135, (short)0x3233, (short)0x3539, (short)0x3539, (short)0x5A30, (short)0x6031, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349,
        (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F,
        (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31,
        (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1A30, (short)0x1806, (short)0x0355, (short)0x0403, (short)0x0C11, (short)0x5349, (short)0x2D54, (short)0x5255,
        (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F, (short)0x7430, (short)0x7630, (short)0x1006, (short)0x072A, (short)0x8648, (short)0xCE3D, (short)0x0201,
        (short)0x0605, (short)0x2B81, (short)0x0400
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x04B4, (short)0x60FE, (short)0x3C46, (short)0x1837, (short)0x4577, (short)0x0360, (short)0x5455, (short)0x16E1, (short)0x6CCD, (short)0x6654, (short)0x5C77, (short)0x496D,
        (short)0xE9C3, (short)0x1C15, (short)0x24CB, (short)0x4E94, (short)0x96AA, (short)0x530A, (short)0x776D, (short)0x0DB9, (short)0xC462, (short)0xE404, (short)0x7A46, (short)0x81A5
    };
    private static final short[] RUN3 = new short[] {
        (short)0x9B9F, (short)0x69B4, (short)0x87D2, (short)0x78D0, (short)0xF690, (short)0xA7B8, (short)0xE4D0, (short)0xFC25, (short)0x161D, (short)0x2B79, (short)0x74FD, (short)0x1617,
        (short)0xC4A4, (short)0xBC08, (short)0xB7E4, (short)0xA6F2, (short)0x5B0A, (short)0xA8CA, (short)0xE061, (short)0x0C88, (short)0x4B8F, (short)0x0D4E, (short)0x945E, (short)0x7A9F,
        (short)0xA363, (short)0x3061, (short)0x300F, (short)0x0603, (short)0x551D, (short)0x1301, (short)0x01FF, (short)0x0405, (short)0x3003, (short)0x0101, (short)0xFF30, (short)0x1F06,
        (short)0x0355, (short)0x1D23, (short)0x0418, (short)0x3016, (short)0x8014, (short)0x5BB2, (short)0xC24B, (short)0x5D22, (short)0x2CB9, (short)0x5B68, (short)0xB823, (short)0x422F,
        (short)0xAD21, (short)0x39B7, (short)0xD8A2, (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04, (short)0x1604, (short)0x145B, (short)0xB2C2, (short)0x4B5D, (short)0x222C,
        (short)0xB95B, (short)0x68B8, (short)0x2342, (short)0x2FAD, (short)0x2139, (short)0xB7D8, (short)0xA230, (short)0x0E06, (short)0x0355, (short)0x1D0F, (short)0x0101, (short)0xFF04,
        (short)0x0403, (short)0x0201, (short)0x0630, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0303, (short)0x6800
    };
    private static final short[] RUN4 = new short[] {
        (short)0x3065, (short)0x0231
    };
    private static final short[] RUN5 = new short[] {
        (short)0xCD6F, (short)0x7389, (short)0x9563, (short)0xD8FF, (short)0xE749, (short)0x501C, (short)0x4B69, (short)0x92D1, (short)0xD8D8, (short)0x162D, (short)0x7526, (short)0x9963,
        (short)0x2B11, (short)0xB429, (short)0xA882, (short)0x738F, (short)0x0663, (short)0x441A, (short)0x10B4, (short)0x4241, (short)0x5BB0, (short)0xD275, (short)0x192D, (short)0x0690,
        (short)0x0230, (short)0x0821, (short)0x84A2, (short)0x7009, (short)0x1637, (short)0xCF25, (short)0xA4AC, (short)0x67D1, (short)0x420D, (short)0xB7C2, (short)0x9586, (short)0x0388,
        (short)0x1399, (short)0xBAF1, (short)0x175A, (short)0xE5E3, (short)0x5AC0, (short)0x7EFA, (short)0x7506, (short)0xCA7F, (short)0x3E37, (short)0x28A8, (short)0xBA79, (short)0x4084,
        (short)0x3D97
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[614];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)293) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(294 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(294 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(298 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(298 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(347 + p++)] = (byte)(w >> 8);
            if (p < (short)163) b[(short)(347 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(511 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(511 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(516 + p++)] = (byte)(w >> 8);
            if (p < (short)98) b[(short)(516 + p++)] = (byte)w;
        }
    }
}

final class P15DataCERT_ROOT {
    private P15DataCERT_ROOT() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x048A, (short)0x3082, (short)0x02F2, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x0D00
    };
    private static final short[] RUN1 = new short[] {
        (short)0x90AE, (short)0x7776
    };
    private static final short[] RUN2 = new short[] {
        (short)0x571D, (short)0xD06F, (short)0x300D, (short)0x0609, (short)0x2A86, (short)0x4886, (short)0xF70D, (short)0x0101, (short)0x0B05
    };
    private static final short[] RUN3 = new short[] {
        (short)0x305C, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30, (short)0x1A06, (short)0x0355, (short)0x040A,
        (short)0x1313, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E, (short)0x696A, (short)0x6131, (short)0x1730,
        (short)0x1506, (short)0x0355, (short)0x0461, (short)0x130E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635, (short)0x3939, (short)0x3537, (short)0x3116,
        (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0313, (short)0x0D53, (short)0x492D, (short)0x5452, (short)0x5553, (short)0x5420, (short)0x526F, (short)0x6F74, (short)0x301E,
        (short)0x170D, (short)0x3136, (short)0x3034, (short)0x3235, (short)0x3037, (short)0x3338, (short)0x3137, (short)0x5A17, (short)0x0D33, (short)0x3731, (short)0x3232, (short)0x3530,
        (short)0x3830, (short)0x3831, (short)0x375A, (short)0x305C, (short)0x310B, (short)0x3009, (short)0x0603, (short)0x5504, (short)0x0613, (short)0x0253, (short)0x4931, (short)0x1C30,
        (short)0x1A06, (short)0x0355, (short)0x040A, (short)0x1313, (short)0x5265, (short)0x7075, (short)0x626C, (short)0x696B, (short)0x6120, (short)0x536C, (short)0x6F76, (short)0x656E,
        (short)0x696A, (short)0x6131, (short)0x1730, (short)0x1506, (short)0x0355, (short)0x0461, (short)0x130E, (short)0x5641, (short)0x5453, (short)0x492D, (short)0x3137, (short)0x3635,
        (short)0x3939, (short)0x3537, (short)0x3116, (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0313, (short)0x0D53, (short)0x492D, (short)0x5452, (short)0x5553, (short)0x5420,
        (short)0x526F, (short)0x6F74, (short)0x3082, (short)0x01A2, (short)0x300D, (short)0x0609, (short)0x2A86, (short)0x4886, (short)0xF70D, (short)0x0101, (short)0x0105
    };
    private static final short[] RUN4 = new short[] {
        (short)0x0382, (short)0x018F
    };
    private static final short[] RUN5 = new short[] {
        (short)0x3082, (short)0x018A, (short)0x0282, (short)0x0181
    };
    private static final short[] RUN6 = new short[] {
        (short)0xB103, (short)0x5DE2, (short)0x7BC8, (short)0x22C8, (short)0x15BC, (short)0xA468, (short)0x21D1, (short)0xCE5B, (short)0x0EEE, (short)0x6A05, (short)0x9688, (short)0x5C49,
        (short)0x1C60, (short)0x5007, (short)0x99F8, (short)0x0A21, (short)0x74FB, (short)0x5294, (short)0x7541, (short)0xA9E0, (short)0xB3BC, (short)0x0C45, (short)0xFCB2, (short)0xCFFF,
        (short)0x31DD, (short)0xFBF8, (short)0xBEE7, (short)0xC01D, (short)0x4277, (short)0x5EC9, (short)0xA1AB, (short)0xAEED, (short)0xA72F, (short)0xD43B, (short)0xC4DC, (short)0xEB59,
        (short)0x047B, (short)0xF94E, (short)0x1E6E, (short)0x151B, (short)0x2340, (short)0xA1C2, (short)0xD2CB, (short)0x53BF
    };
    private static final short[] RUN7 = new short[] {
        (short)0x7E29, (short)0xB889, (short)0x71D4, (short)0x88B8, (short)0x869A, (short)0x07BD, (short)0xE94E, (short)0x44D8, (short)0x5E55, (short)0x10D9, (short)0x9D30, (short)0xB7A7,
        (short)0x3936, (short)0xA748, (short)0x7BE4, (short)0xBBBE, (short)0xF791, (short)0x01DD, (short)0xCCB7, (short)0xAA9E, (short)0xF5D2, (short)0xC8C1, (short)0xBAD6, (short)0x795A,
        (short)0xE384, (short)0x89EA, (short)0x128E, (short)0x51B8, (short)0x1F08, (short)0x66D4, (short)0xE858, (short)0xC04F, (short)0xDB37, (short)0x7BB6, (short)0x6E21, (short)0x9A74,
        (short)0xEBDD, (short)0xA518, (short)0xC3AB, (short)0x0E39, (short)0x568E, (short)0x84CB, (short)0x8E0A, (short)0xAAAF, (short)0xF2CE, (short)0x0BB5, (short)0xD0B9, (short)0xE384,
        (short)0x5C35, (short)0xD136, (short)0x789D, (short)0xCA5C, (short)0x8E6F, (short)0xAE8C, (short)0xDDA0, (short)0x67A8, (short)0x593E, (short)0x7A75, (short)0x2A7C, (short)0x966E,
        (short)0x3342, (short)0xC830, (short)0x9538, (short)0x3388, (short)0x7D28, (short)0x8396, (short)0x3D51, (short)0xCD89, (short)0x0F31, (short)0x71A3, (short)0xBA77, (short)0xD6A7,
        (short)0xE43B, (short)0x6B61, (short)0xA095, (short)0xA193, (short)0x97CE, (short)0x4D40, (short)0x72F5, (short)0x7B46, (short)0xA680, (short)0x1FBD, (short)0x4753, (short)0x2F81,
        (short)0x122F, (short)0xC719, (short)0x9B5E, (short)0x5587, (short)0xE424, (short)0x34BA, (short)0x7ADC, (short)0x0287, (short)0x7AC2, (short)0x333B, (short)0x1A58, (short)0x28C7,
        (short)0x0A28, (short)0x280B, (short)0x17F3, (short)0xE151, (short)0x393E, (short)0xFF96, (short)0x4085, (short)0xF433, (short)0xF293, (short)0xE31A, (short)0x2705, (short)0xB36E,
        (short)0x41FA, (short)0xC952, (short)0xDA06, (short)0xD890, (short)0x3AA1, (short)0x145D, (short)0x7CFD, (short)0x7191, (short)0x7FF7, (short)0x3FE5, (short)0x4F62, (short)0xE742,
        (short)0x6912, (short)0x9163, (short)0x0812, (short)0x2421, (short)0x7E17, (short)0x37E9, (short)0xCC8D, (short)0xE1E8, (short)0x0315, (short)0x3E82, (short)0xA5F0, (short)0x100A,
        (short)0xEE5B, (short)0x06EA, (short)0x4D8D, (short)0x3956, (short)0x0291, (short)0x2699, (short)0x384B, (short)0xC246, (short)0x8A5C, (short)0x58DC, (short)0xF64B, (short)0x080C,
        (short)0xCB69, (short)0x48FB, (short)0x7EEE, (short)0xA902, (short)0x0301
    };
    private static final short[] RUN8 = new short[] {
        (short)0x01A3, (short)0x4B30, (short)0x4930, (short)0x0F06, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0530, (short)0x0301, (short)0x01FF, (short)0x300E,
        (short)0x0603, (short)0x551D, (short)0x0F01, (short)0x01FF, (short)0x0404, (short)0x0302, (short)0x0106, (short)0x3013, (short)0x0603, (short)0x551D, (short)0x2304, (short)0x0C30,
        (short)0x0A80, (short)0x084C, (short)0xA3C3, (short)0x685E, (short)0x0802, (short)0x6330, (short)0x1106, (short)0x0355, (short)0x1D0E, (short)0x040A, (short)0x0408, (short)0x4CA3,
        (short)0xC368, (short)0x5E08, (short)0x0263, (short)0x300D, (short)0x0609, (short)0x2A86, (short)0x4886, (short)0xF70D, (short)0x0101, (short)0x0B05
    };
    private static final short[] RUN9 = new short[] {
        (short)0x0382, (short)0x0181
    };
    private static final short[] RUN10 = new short[] {
        (short)0x9770, (short)0xF4D5, (short)0x32D6, (short)0xA78E, (short)0x6491, (short)0xF85D, (short)0x42C7, (short)0xDDA3, (short)0x13EB, (short)0xBAFF, (short)0x738C, (short)0x4B43,
        (short)0xA755, (short)0x4571, (short)0x6E6C, (short)0x0E3B, (short)0x1511, (short)0xD25A, (short)0x7A40, (short)0xB924, (short)0x76F5, (short)0x0966, (short)0xCDDB, (short)0x348A,
        (short)0x798A, (short)0xD634, (short)0x28A5, (short)0x5EC8, (short)0xFB57, (short)0x4E8F, (short)0x10DF, (short)0xB8B5, (short)0x114F, (short)0x4A28, (short)0xB8A7, (short)0xAF15,
        (short)0xE5DA, (short)0xEFE5, (short)0xFB88, (short)0x4A49, (short)0x8509, (short)0x0C3A, (short)0xBA15, (short)0x7DCB, (short)0x5360, (short)0x4C53, (short)0xABC0, (short)0x9341,
        (short)0x225C, (short)0x5B9E, (short)0x2E46, (short)0x5FEE, (short)0x1608, (short)0x7985, (short)0x7332, (short)0x9C42, (short)0x2EC1, (short)0xF7A5, (short)0x0A40, (short)0xDD3A,
        (short)0x58BE, (short)0xDCD1, (short)0x1B72, (short)0xDD8F, (short)0x4005, (short)0x7A84, (short)0x158E, (short)0x11D7, (short)0x25D1, (short)0xC6D5, (short)0x4AFA, (short)0x77FE
    };
    private static final short[] RUN11 = new short[] {
        (short)0x6F57, (short)0x0154, (short)0xCB48, (short)0x28FE, (short)0x6A04, (short)0xCFE2, (short)0xB7A6, (short)0x2DC8, (short)0x9BA9, (short)0xCE1B, (short)0xA6DF, (short)0x3ACB,
        (short)0xC24F, (short)0xA0A3, (short)0x3591, (short)0xBF3F, (short)0x7203, (short)0x4146, (short)0x1CA4, (short)0x39C5, (short)0x5726, (short)0xABD8, (short)0xACA2, (short)0x5072,
        (short)0x3076, (short)0x7C80, (short)0x6BCB, (short)0x94F6, (short)0x64CE, (short)0xDA19, (short)0x703D, (short)0xE4CA, (short)0xDBDD, (short)0xB10B, (short)0x9C56, (short)0xE2BE,
        (short)0x387F, (short)0x9058, (short)0xAF3F, (short)0x1387, (short)0x51E8, (short)0x254A, (short)0xFD81, (short)0xE4FF, (short)0xB924, (short)0x9B55, (short)0x9C94, (short)0xC720,
        (short)0x750E, (short)0x5BB8, (short)0x2427, (short)0x205F, (short)0xB764, (short)0x5DE9, (short)0x7165, (short)0xFD94, (short)0x065A, (short)0x91D5, (short)0xBD82, (short)0x5FC9,
        (short)0x90E1, (short)0x3814, (short)0x532D, (short)0x311E, (short)0x93B9, (short)0xECAF, (short)0xE24E, (short)0x1E52, (short)0xADF2, (short)0xF455, (short)0xDDC4, (short)0xF311,
        (short)0xDADF, (short)0x2D59, (short)0xD88C, (short)0x75EF, (short)0x1089, (short)0xB87E, (short)0x2406, (short)0x4F7D, (short)0x70D8, (short)0x243E, (short)0xF57B, (short)0x6544,
        (short)0x7728, (short)0x748D, (short)0x899E, (short)0x0F5E, (short)0xD7E9, (short)0x5EAE, (short)0x3817, (short)0xFDE8, (short)0x4185, (short)0x6BD1, (short)0xFAD2, (short)0x0457,
        (short)0x91E7, (short)0x0F89, (short)0x75DD, (short)0xA5D1, (short)0xCEBF
    };
    private static final short[] RUN12 = new short[] {
        (short)0xEF81, (short)0x73DD, (short)0x0CFA, (short)0xAAB0, (short)0x17BD, (short)0xFEFA, (short)0x6FD5, (short)0xFEBE, (short)0x9301, (short)0xCDA0, (short)0xDA78, (short)0x97C6,
        (short)0x85CD, (short)0xC09D, (short)0x78E7, (short)0xF60F, (short)0xFB00
    };
    private static final short[] RUN13 = new short[] {
        (short)0xADF9
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1166];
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
            if (p < (short)15) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(16 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(16 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(24 + p++)] = (byte)(w >> 8);
            if (p < (short)18) b[(short)(24 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(43 + p++)] = (byte)(w >> 8);
            if (p < (short)238) b[(short)(43 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(282 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(282 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(287 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(287 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(296 + p++)] = (byte)(w >> 8);
            if (p < (short)88) b[(short)(296 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(385 + p++)] = (byte)(w >> 8);
            if (p < (short)298) b[(short)(385 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(684 + p++)] = (byte)(w >> 8);
            if (p < (short)92) b[(short)(684 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(777 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(777 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(782 + p++)] = (byte)(w >> 8);
            if (p < (short)144) b[(short)(782 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(927 + p++)] = (byte)(w >> 8);
            if (p < (short)202) b[(short)(927 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(1130 + p++)] = (byte)(w >> 8);
            if (p < (short)33) b[(short)(1130 + p++)] = (byte)w;
        }
    }
    private static void write13(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN13.length; i++) {
            short w = RUN13[i];
            b[(short)(1164 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(1164 + p++)] = (byte)w;
        }
    }
}

final class P15DataDATA_0 {
    private P15DataDATA_0() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3081, (short)0xE180, (short)0x0100
    };
    private static final short[] RUN1 = new short[] {
        (short)0x8101
    };
    private static final short[] RUN2 = new short[] {
        (short)0x8201
    };
    private static final short[] RUN3 = new short[] {
        (short)0xA43E, (short)0x0201, (short)0x0102, (short)0x0106, (short)0x0201
    };
    private static final short[] RUN4 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN5 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN6 = new short[] {
        (short)0x0204, (short)0x8000
    };
    private static final short[] RUN7 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN8 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN9 = new short[] {
        (short)0x3021, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x0201, (short)0x0602, (short)0x0100
    };
    private static final short[] RUN10 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN11 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN12 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN13 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN14 = new short[] {
        (short)0x0201, (short)0x0C02, (short)0x010C, (short)0x0201
    };
    private static final short[] RUN15 = new short[] {
        (short)0xA52C, (short)0x0201, (short)0x0102, (short)0x010A, (short)0x0201
    };
    private static final short[] RUN16 = new short[] {
        (short)0x3021, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x0201
    };
    private static final short[] RUN17 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN18 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN19 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN20 = new short[] {
        (short)0x0201, (short)0x1002, (short)0x0110, (short)0x0201
    };
    private static final short[] RUN21 = new short[] {
        (short)0xA868, (short)0x8001
    };
    private static final short[] RUN22 = new short[] {
        (short)0x8101, (short)0x02A2, (short)0x2C02, (short)0x0101, (short)0x0201, (short)0x0602, (short)0x0100
    };
    private static final short[] RUN23 = new short[] {
        (short)0x3021, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x0201
    };
    private static final short[] RUN24 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN25 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN26 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN27 = new short[] {
        (short)0x0201, (short)0x0C02, (short)0x010C, (short)0x0201
    };
    private static final short[] RUN28 = new short[] {
        (short)0xA32C, (short)0x0201, (short)0x0102, (short)0x010A, (short)0x0201
    };
    private static final short[] RUN29 = new short[] {
        (short)0x3021, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x0201
    };
    private static final short[] RUN30 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN31 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN32 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN33 = new short[] {
        (short)0x0201, (short)0x1002, (short)0x0110, (short)0x0201
    };
    private static final short[] RUN34 = new short[] {
        (short)0x8401, (short)0x0185, (short)0x0100
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[336];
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
        write22(b);
        write23(b);
        write24(b);
        write25(b);
        write26(b);
        write27(b);
        write28(b);
        write29(b);
        write30(b);
        write31(b);
        write32(b);
        write33(b);
        write34(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)5) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(6 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(6 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(9 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(9 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(12 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(12 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(23 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(23 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(26 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(26 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(29 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(29 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(35 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(35 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(38 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(38 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(41 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(41 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(55 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(55 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(58 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(58 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(61 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(61 + p++)] = (byte)w;
        }
    }
    private static void write13(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN13.length; i++) {
            short w = RUN13[i];
            b[(short)(64 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(64 + p++)] = (byte)w;
        }
    }
    private static void write14(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN14.length; i++) {
            short w = RUN14[i];
            b[(short)(67 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(67 + p++)] = (byte)w;
        }
    }
    private static void write15(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN15.length; i++) {
            short w = RUN15[i];
            b[(short)(76 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(76 + p++)] = (byte)w;
        }
    }
    private static void write16(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN16.length; i++) {
            short w = RUN16[i];
            b[(short)(87 + p++)] = (byte)(w >> 8);
            if (p < (short)16) b[(short)(87 + p++)] = (byte)w;
        }
    }
    private static void write17(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN17.length; i++) {
            short w = RUN17[i];
            b[(short)(104 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(104 + p++)] = (byte)w;
        }
    }
    private static void write18(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN18.length; i++) {
            short w = RUN18[i];
            b[(short)(107 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(107 + p++)] = (byte)w;
        }
    }
    private static void write19(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN19.length; i++) {
            short w = RUN19[i];
            b[(short)(110 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(110 + p++)] = (byte)w;
        }
    }
    private static void write20(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN20.length; i++) {
            short w = RUN20[i];
            b[(short)(113 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(113 + p++)] = (byte)w;
        }
    }
    private static void write21(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN21.length; i++) {
            short w = RUN21[i];
            b[(short)(122 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(122 + p++)] = (byte)w;
        }
    }
    private static void write22(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN22.length; i++) {
            short w = RUN22[i];
            b[(short)(127 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(127 + p++)] = (byte)w;
        }
    }
    private static void write23(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN23.length; i++) {
            short w = RUN23[i];
            b[(short)(141 + p++)] = (byte)(w >> 8);
            if (p < (short)16) b[(short)(141 + p++)] = (byte)w;
        }
    }
    private static void write24(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN24.length; i++) {
            short w = RUN24[i];
            b[(short)(158 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(158 + p++)] = (byte)w;
        }
    }
    private static void write25(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN25.length; i++) {
            short w = RUN25[i];
            b[(short)(161 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(161 + p++)] = (byte)w;
        }
    }
    private static void write26(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN26.length; i++) {
            short w = RUN26[i];
            b[(short)(164 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(164 + p++)] = (byte)w;
        }
    }
    private static void write27(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN27.length; i++) {
            short w = RUN27[i];
            b[(short)(167 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(167 + p++)] = (byte)w;
        }
    }
    private static void write28(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN28.length; i++) {
            short w = RUN28[i];
            b[(short)(176 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(176 + p++)] = (byte)w;
        }
    }
    private static void write29(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN29.length; i++) {
            short w = RUN29[i];
            b[(short)(187 + p++)] = (byte)(w >> 8);
            if (p < (short)16) b[(short)(187 + p++)] = (byte)w;
        }
    }
    private static void write30(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN30.length; i++) {
            short w = RUN30[i];
            b[(short)(204 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(204 + p++)] = (byte)w;
        }
    }
    private static void write31(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN31.length; i++) {
            short w = RUN31[i];
            b[(short)(207 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(207 + p++)] = (byte)w;
        }
    }
    private static void write32(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN32.length; i++) {
            short w = RUN32[i];
            b[(short)(210 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(210 + p++)] = (byte)w;
        }
    }
    private static void write33(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN33.length; i++) {
            short w = RUN33[i];
            b[(short)(213 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(213 + p++)] = (byte)w;
        }
    }
    private static void write34(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN34.length; i++) {
            short w = RUN34[i];
            b[(short)(222 + p++)] = (byte)(w >> 8);
            if (p < (short)5) b[(short)(222 + p++)] = (byte)w;
        }
    }
}

final class P15DataDATA_1 {
    private P15DataDATA_1() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x300F, (short)0x8000
    };
    private static final short[] RUN1 = new short[] {
        (short)0x8101, (short)0x0482, (short)0x0863, (short)0x6172, (short)0x6461, (short)0x7070, (short)0x7300
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[18];
        write0(b);
        write1(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(4 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(4 + p++)] = (byte)w;
        }
    }
}
