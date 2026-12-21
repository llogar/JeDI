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

import javacard.framework.ISO7816;
import javacard.framework.ISOException;
import javacard.framework.Util;

/* Files and FIDs common to both PodpisInPrijava & PrijavaBrezPINa */

final class CommonFiles {
    static final short FID_MF = (short)0x3F00;
    static final short FID_DF = (short)0x5015;
    static final short FID_EF_ODF = (short)0x5031;
    static final short FID_EF_TokenInfo = (short)0x5032;
    static final short FID_EF_AODF = (short)0x7001;
    static final short FID_EF_PrKDF = (short)0x7002;
    static final short FID_EF_SKDF = (short)0x7003;
    static final short FID_EF_PuKDF = (short)0x7004;
    static final short FID_EF_CDF = (short)0x7005;
    static final short FID_EF_DODF = (short)0x7006;
    static final short FID_EF_TCDF = (short)0x7008;
    /* CCCC - EF.CCCC ????? */
    static final short FID_EF_CCCC = (short)0xCCCC;
    static final byte[] EF_CCCC = {
        (byte)0x11, (byte)0x22
    };
    /* C011 - EF.C011 ????? */
    static final short FID_EF_C011 = (short)0xC011;
    static final byte[] EF_C011 = {
        (byte)0x00, (byte)0x48, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x60, (byte)0x00, (byte)0x20, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x40, (byte)0x00, (byte)0x44, (byte)0x00, (byte)0x04
    };
    static final short FID_EF_PinInfo = (short)0xDC00;
    /* DC02 - EF.cardapps */
    static final short FID_EF_cardapps = (short)0xDC02;
    static final byte[] EF_cardapps = {
        (byte)0x30, (byte)0x0F, (byte)0x80, (byte)0x00, (byte)0x81, (byte)0x01, (byte)0x04, (byte)0x82, (byte)0x08, (byte)0x63, (byte)0x61, (byte)0x72, (byte)0x64, (byte)0x61, (byte)0x70, (byte)0x70,
        (byte)0x73, (byte)0x00
    };
    static final byte[] EMPTY_FILE = {};

    /* Returns offset of the content of the DER element at off (single-byte tags only). */
    private static short derContent(byte[] buf, short off) {
        off++;
        byte b = buf[off++];
        if ((b & 0x80) != 0)
            off += (short)(b & 0x7F);
        return off;
    }

    /* Returns offset just past the DER element at off (single-byte tags only). */
    private static short derSkip(byte[] buf, short off) {
        off++;
        short len = (short)(buf[off++] & 0xFF);
        if ((len & 0x80) != 0) {
            short n = (short)(len & 0x7F);
            len = 0;
            for (short i = 0; i < n; i++)
                len = (short)((short)(len << 8) | (short)(buf[off++] & 0xFF));
        }
        return (short)(off + len);
    }

    /*
     * Extracts EC public key from X.509 certificate and returns it as
     * 2-byte length followed by uncompressed point coordinates X || Y (without 0x04).
     */
    static byte[] pubKeyFromCert(byte[] cert) {
        short off = derContent(cert, (short)0);         /* Certificate */
        off = derContent(cert, off);                    /* TBSCertificate */
        if (cert[off] == (byte)0xA0)
            off = derSkip(cert, off);                   /* [0] version */
        off = derSkip(cert, off);                       /* serialNumber */
        off = derSkip(cert, off);                       /* signature */
        off = derSkip(cert, off);                       /* issuer */
        off = derSkip(cert, off);                       /* validity */
        off = derSkip(cert, off);                       /* subject */
        off = derContent(cert, off);                    /* subjectPublicKeyInfo */
        off = derSkip(cert, off);                       /* algorithm */
        if (cert[off] != (byte)0x03)                    /* subjectPublicKey BIT STRING */
            ISOException.throwIt(ISO7816.SW_DATA_INVALID);
        short end = derSkip(cert, off);
        off = derContent(cert, off);
        /* unused bits = 0, uncompressed point */
        if ((cert[off] != (byte)0x00) || (cert[(short)(off + 1)] != (byte)0x04))
            ISOException.throwIt(ISO7816.SW_DATA_INVALID);
        off += 2;
        short len = (short)(end - off);
        byte[] pubKey = new byte[(short)(len + 2)];
        Util.setShort(pubKey, (short)0, len);
        Util.arrayCopyNonAtomic(cert, off, pubKey, (short)2, len);
        return pubKey;
    }
}
