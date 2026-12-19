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

import javacard.framework.APDU;
import javacard.framework.AID;
import javacard.framework.Applet;
import javacard.framework.ISO7816;
import javacard.framework.ISOException;
import javacard.framework.JCSystem;
import javacard.framework.OwnerPIN;
import javacard.framework.Util;
import javacard.security.ECKey;
import javacard.security.CryptoException;
import javacard.security.ECPrivateKey;
import javacard.security.KeyBuilder;
import javacard.security.Signature;
import javacard.security.AESKey;
import javacard.security.RandomData;
import javacard.security.KeyAgreement;
import javacard.security.KeyPair;
import javacard.security.ECPublicKey;
import javacard.security.MessageDigest;
import javacardx.apdu.ExtendedLength;
import javacardx.crypto.Cipher;

/** JeDI - open source Slovenian eOI javacard implementation.
 * Implements the QES and pinless PKCS#15 application profiles. */
public class JeDIApplet extends Applet implements ExtendedLength, PinSharing {
    /* AID30 */
    private static final byte[] AID_PodpisInPrijava = {
        (byte)0xE8, (byte)0x28, (byte)0xBD, (byte)0x08, (byte)0x0F, (byte)0x01, (byte)0x4E, (byte)0x58, (byte)0x50, (byte)0x30
    };
    /* AID31 */
    private static final byte[] AID_PrijavaBrezPINa = {
        (byte)0xE8, (byte)0x28, (byte)0xBD, (byte)0x08, (byte)0x0F, (byte)0x01, (byte)0x4E, (byte)0x58, (byte)0x50, (byte)0x31
    };
    private static final byte[] AID_eMRTD = {
        (byte)0xA0, (byte)0x00, (byte)0x00, (byte)0x02, (byte)0x47, (byte)0x10, (byte)0x01
    };
    private static final short FID_MF = (short)0x3F00;
    private static final short FID_EF_DIR = (short)0x2F00;
    private static final short FID_DF = (short)0x5015;
    private static final short FID_EF_ODF = (short)0x5031;
    private static final short FID_EF_TokenInfo = (short)0x5032;
    private static final short FID_EF_AODF = (short)0x7001;
    private static final short FID_EF_PrKDF = (short)0x7002;
    private static final short FID_EF_CDF = (short)0x7005;
    private static final short FID_EF_TCDF = (short)0x7008;
    private static final short FID_EF_DODF = (short)0x7006;
    private static final short FID_EF_SKDF = (short)0x7003;
    private static final short FID_EF_PuKDF = (short)0x7004;
    private static final short FID_EF_eOI_prijava_privKey = (short)0x0021;
    private static final short FID_EF_eOI_podpis_privKey = (short)0x0022;
    private static final short FID_EF_eOI_prijava = (short)0x001D;
    private static final short FID_EF_eOI_podpis = (short)0x001C;
    private static final short FID_EF_SI_TRUST_eID_Visoka_raven = (short)0x001B;
    private static final short FID_EF_SI_TRUST_eID_Podpis = (short)0x001A;
    private static final short FID_EF_SI_TRUST_eID_Root = (short)0x0019;
    private static final short FID_EF_SI_TRUST_Root = (short)0x0018;
    private static final short FID_EF_PinInfo = (short)0xDC00;
    private static final short FID_EF_cardapps = (short)0xDC02;
    private static final short FID_NormPIN = (short)0x0005;
    private static final short FID_PUK = (short)0x0006;
    private static final short FID_SignPIN = (short)0x0002;
    private static final short FID_SIGNING_KEY = (short)0x0104;
    private static final byte REF_SignPIN = (byte)0x02;
    private static final byte REF_NormPIN = (byte)0x05;
    private static final byte REF_PUK = (byte)0x06;
    private static final byte REF_EF_eOI_prijava_privKey = (byte)0xA1;
    private static final byte REF_EF_eOI_podpis_privKey = (byte)0xA2;
    private static final byte REF_EF_eOI_Prijava_brez_PIN_a_privKey = (byte)0xA1;
    private static final byte ECDSA_SHA1 = (byte)0x11;
    private static final byte ECDSA_SHA256 = (byte)0x21;
    private static final byte ECDSA_RAW = (byte)0x22;
    private static final short FID_EF_CAN = (short)0xE000;
    /* Fixed E000 key-derivation serial; only the CAN is configurable at install. */
    private static final byte[] E000_SEED = {
        (byte)0xEC, (byte)0x1A, (byte)0x4D, (byte)0x6A, (byte)0xA5, (byte)0x08, (byte)0xA1, (byte)0xDF
    };
    private static final short FID_EF_CardAccess = (short)0x011C;
    private static final short FID_EF_C011 = (short)0xC011;
    private static final short FID_EF_CCCC = (short)0xCCCC;
    private static final short FID_EF_eOI_podpis_pubKey = (short)0x00A1;
    private static final short FID_EF_eOI_prijava_pubKey = (short)0x00A2;
    private static final byte[] EF_C011 = {
        (byte)0x00, (byte)0x48, (byte)0x00, (byte)0x00,
        (byte)0x00, (byte)0x60, (byte)0x00, (byte)0x20,
        (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x40,
        (byte)0x00, (byte)0x44, (byte)0x00, (byte)0x04
    };
    private static final byte[] EF_CCCC = {(byte)0x11, (byte)0x22};
    /* P-384 public key coordinates from the certificates in EF 001C and 001D,
     * respectively. The leading 00 60 is the 96-byte coordinate length. */
    private static final byte[] EF_eOI_podpis_pubKey = {
        (byte)0x00, (byte)0x60,
        (byte)0xA0, (byte)0xF4, (byte)0xFE, (byte)0xCE, (byte)0x88, (byte)0x1E,
        (byte)0xCE, (byte)0xC4, (byte)0x72, (byte)0x12, (byte)0x4C, (byte)0x5B,
        (byte)0x81, (byte)0xFE, (byte)0xE9, (byte)0x18, (byte)0xBC, (byte)0xBB,
        (byte)0xC7, (byte)0x41, (byte)0x71, (byte)0x64, (byte)0xB6, (byte)0x02,
        (byte)0x20, (byte)0x47, (byte)0x8B, (byte)0x9D, (byte)0xE3, (byte)0xE0,
        (byte)0xDF, (byte)0x17, (byte)0x78, (byte)0x0A, (byte)0xA3, (byte)0x56,
        (byte)0x56, (byte)0x2E, (byte)0x1D, (byte)0x8C, (byte)0x55, (byte)0x76,
        (byte)0xD9, (byte)0xDD, (byte)0x2B, (byte)0xF4, (byte)0xE2, (byte)0x75,
        (byte)0x5B, (byte)0xD8, (byte)0x79, (byte)0x92, (byte)0x2D, (byte)0x77,
        (byte)0xCA, (byte)0x39, (byte)0x85, (byte)0x3A, (byte)0xA6, (byte)0x3E,
        (byte)0x6F, (byte)0xD6, (byte)0x2D, (byte)0xC4, (byte)0x6C, (byte)0x4B,
        (byte)0xB1, (byte)0xEC, (byte)0x4A, (byte)0x2A, (byte)0x9F, (byte)0xE3,
        (byte)0x24, (byte)0x23, (byte)0x2C, (byte)0xE6, (byte)0x11, (byte)0x30,
        (byte)0x7D, (byte)0x45, (byte)0xB6, (byte)0xA1, (byte)0xA5, (byte)0xA4,
        (byte)0x8B, (byte)0xCC, (byte)0xD0, (byte)0x02, (byte)0x37, (byte)0xA7,
        (byte)0xC6, (byte)0xA5, (byte)0xC8, (byte)0x63, (byte)0xE7, (byte)0x29
    };
    private static final byte[] EF_eOI_prijava_pubKey = {
        (byte)0x00, (byte)0x60,
        (byte)0x9D, (byte)0x58, (byte)0xCD, (byte)0xF5, (byte)0xA8, (byte)0xA3,
        (byte)0x65, (byte)0x5A, (byte)0xB1, (byte)0xE2, (byte)0x48, (byte)0xB4,
        (byte)0x73, (byte)0x25, (byte)0x0A, (byte)0x7B, (byte)0xB2, (byte)0x75,
        (byte)0xBC, (byte)0xCA, (byte)0x08, (byte)0xD8, (byte)0x1C, (byte)0x4F,
        (byte)0x49, (byte)0x88, (byte)0xE7, (byte)0x38, (byte)0x1F, (byte)0x66,
        (byte)0x17, (byte)0xA6, (byte)0xD0, (byte)0x59, (byte)0x9E, (byte)0x2B,
        (byte)0xBE, (byte)0x50, (byte)0xDB, (byte)0xE0, (byte)0x10, (byte)0xB5,
        (byte)0x0E, (byte)0xC0, (byte)0x9E, (byte)0x45, (byte)0xE1, (byte)0xCE,
        (byte)0x7B, (byte)0x98, (byte)0x08, (byte)0x73, (byte)0x19, (byte)0x3B,
        (byte)0x0A, (byte)0x1D, (byte)0x66, (byte)0xEA, (byte)0x3F, (byte)0x55,
        (byte)0xAC, (byte)0x8B, (byte)0xED, (byte)0xAA, (byte)0xB7, (byte)0x2E,
        (byte)0xD1, (byte)0xEA, (byte)0x36, (byte)0xA1, (byte)0x47, (byte)0x9F,
        (byte)0x50, (byte)0x1F, (byte)0xAD, (byte)0x60, (byte)0xD1, (byte)0xFA,
        (byte)0x66, (byte)0x02, (byte)0x59, (byte)0xD4, (byte)0x2E, (byte)0xE5,
        (byte)0xC4, (byte)0x75, (byte)0xA9, (byte)0x9F, (byte)0xCC, (byte)0x63,
        (byte)0x4D, (byte)0x6B, (byte)0x0F, (byte)0x8A, (byte)0x2B, (byte)0x6A
    };
    private static final byte[] EF_eOI_Prijava_brez_PIN_a_pubKey = {
        (byte)0x00, (byte)0x60,
        (byte)0xD3, (byte)0xC0, (byte)0x8F, (byte)0x65, (byte)0xFE, (byte)0x81,
        (byte)0x65, (byte)0x4E, (byte)0x35, (byte)0x64, (byte)0x47, (byte)0xC1,
        (byte)0x8B, (byte)0x63, (byte)0xF2, (byte)0x99, (byte)0xDB, (byte)0xFD,
        (byte)0x38, (byte)0x98, (byte)0x51, (byte)0x61, (byte)0x27, (byte)0x81,
        (byte)0x1F, (byte)0x89, (byte)0x39, (byte)0x9A, (byte)0x9B, (byte)0xC8,
        (byte)0x85, (byte)0xC2, (byte)0x9E, (byte)0xAB, (byte)0x03, (byte)0x26,
        (byte)0x79, (byte)0x0C, (byte)0x0E, (byte)0x29, (byte)0x6A, (byte)0x8F,
        (byte)0x58, (byte)0xC3, (byte)0xA7, (byte)0x59, (byte)0xF6, (byte)0xD0,
        (byte)0x17, (byte)0x5D, (byte)0x7B, (byte)0x78, (byte)0x09, (byte)0x9E,
        (byte)0x64, (byte)0xE9, (byte)0xE5, (byte)0x75, (byte)0x82, (byte)0xA7,
        (byte)0x1D, (byte)0xA4, (byte)0xE5, (byte)0xBA, (byte)0x6B, (byte)0x95,
        (byte)0x63, (byte)0xB8, (byte)0x78, (byte)0xAC, (byte)0xD0, (byte)0xF4,
        (byte)0x59, (byte)0x86, (byte)0xF3, (byte)0x5B, (byte)0xB4, (byte)0x80,
        (byte)0xFC, (byte)0x6C, (byte)0x69, (byte)0xA4, (byte)0x99, (byte)0x80,
        (byte)0x65, (byte)0x7A, (byte)0x11, (byte)0x16, (byte)0xB6, (byte)0xB9,
        (byte)0x29, (byte)0xFC, (byte)0xBD, (byte)0x70, (byte)0x7E, (byte)0x1D
    };
    private static final byte[] EMPTY_FILE = {};
    /* AID30 and AID31 are mutually selected applet instances of this package.
     * Share their CLEAR_ON_DESELECT scratch space so the second instance does
     * not exhaust JCOP transient RAM after the first instance has been used. */
    private static byte[] sharedWork;
    private static byte[] sharedPaceNonce;
    private static byte[] sharedPaceCan;
    private static byte[] sharedMappingPublic;
    private static byte[] sharedTerminalMappingPublic;
    private static byte[] sharedMappedGenerator;
    private static byte[] sharedCardEphemeralPublic;
    private static byte[] sharedTerminalEphemeralPublic;
    private static byte[] sharedSsc;
    private static boolean[] sharedPinAuthentication;
    /* E000 is readable outside secure messaging by default, as on the original
     * contact interface. This package-wide switch applies to both applet AIDs. */
    private static final byte INS_VERIFY_PIN = (byte)0x20;
    private static final byte INS_EXTERNAL_AUTHENTICATE = (byte)0x02;
    private static final byte INS_CHANGE_REFERENCE_DATA = (byte)0x24;
    private static final byte INS_RESET_RETRY_COUNTER = (byte)0x2C;
    private static final byte INS_SIGN = (byte)0x2A;
    private static final byte INS_GET_DATA = (byte)0xCA;
    private static final byte INS_MSE = (byte)0x22;
    private static final byte INS_GENERAL_AUTHENTICATE = (byte)0x86;
    private static final byte PIN_TRIES = (byte)3;
    private static final byte NORMAL_PIN_TRIES = (byte)6;
    private static final byte PUK_TRIES = (byte)10;
    private static final short[] AVAILABLE_MEMORY = new short[2];
    private static final byte PIN_LENGTH = (byte)6;
    private static final byte PUK_LENGTH = (byte)10;
    private static final short PACE_POINT_LENGTH = (short)65;
    private static final short PACE_SECRET_LENGTH = (short)32;
    /* A 256-byte short Le must include DO87, DO99 and DO8E overhead. */
    private static final short SM_MAX_RESPONSE_DATA = (short)223;

    private static final byte[] DEFAULT_PIN = {
        (byte)'1',(byte)'2',(byte)'3',(byte)'4',(byte)'5',(byte)'6'
    };
    private static final byte[] PACE_CAN_MAGIC_KEY = {
        (byte)0xC8, (byte)0x12, (byte)0x0F, (byte)0xD8, (byte)0x21, (byte)0x20, (byte)0x1F, (byte)0x77, (byte)0xF1, (byte)0x83, (byte)0x9D, (byte)0xD8, (byte)0x86, (byte)0xB0, (byte)0x5C, (byte)0xF2,
        (byte)0x4F, (byte)0x7E, (byte)0x52, (byte)0x66, (byte)0xE5, (byte)0x87, (byte)0x89, (byte)0x2B, (byte)0xF4, (byte)0xC5, (byte)0xE5, (byte)0x4C, (byte)0x54, (byte)0xA1, (byte)0x55, (byte)0x30
    };
    private static final byte[] DEFAULT_PUK = {
        (byte)'9',(byte)'8',(byte)'7',(byte)'6',(byte)'5',
        (byte)'4',(byte)'3',(byte)'2',(byte)'1',(byte)'0'
    };
    private static final short PIN_BRIDGE_LENGTH = (short)12;
    private static final byte[] EF_CardAccess = {
        (byte)0x31,(byte)0x14,(byte)0x30,(byte)0x12,
        (byte)0x06,(byte)0x0A,(byte)0x04,(byte)0x00,(byte)0x7F,(byte)0x00,
        (byte)0x07,(byte)0x02,(byte)0x02,(byte)0x04,(byte)0x02,(byte)0x04,
        (byte)0x02,(byte)0x01,(byte)0x02,(byte)0x02,(byte)0x01,(byte)0x0D
    };

    private byte[] selected;
    private short selectedFileSize;
    /* AID30 and AID31 are instances of this same package. Keep the PIN
     * objects package-wide so a direct AID31 selection and an AID31 view
     * served by AID30 both operate on the same retry counters and PIN values.
     * The shareable PIN service remains useful for runtimes that support it,
     * while the local fallback now addresses these same objects. */
    private static OwnerPIN pin;
    private static OwnerPIN signaturePin;
    private static OwnerPIN puk;
    private final boolean pinlessInstance;
    private final boolean mrtdInstance;
    private boolean mrtdView;
    /* Set while this instance presents the other eOI application. A SELECT
     * wrapped in secure messaging is not an applet selection for the JCRE, so
     * the instance that holds the PACE session must serve both AIDs, as the
     * single application on a real eOI card does. */
    private final boolean[] viewSwitched;
    private PinSharing pinService;
    private byte[] pinScratch;
    private byte pinUnblockAuthorized;
    private AESKey smSessionKey;
    private AESKey smMacKey;
    private Cipher aesCbc;
    private Cipher aesEcb;
    private Signature signer;
    private Signature ecdsaSignaturePrecomp;
    private Signature ecdsaSha1Precomp;
    private Signature ecdsaSha256Precomp;
    private ECPrivateKey signingKey;
    private ECPrivateKey signatureKey;
    private KeyAgreement paceMapping;
    private KeyPair mappingPair;
    private KeyPair ephemeralPair;
    private KeyAgreement ecdh;
    private KeyAgreement ecdhXY;
    private MessageDigest sha256;
    private AESKey paceKey;
    private byte[] paceCan;
    private RandomData random;
    private byte[] work;
    private byte[] paceNonce;
    private byte[] mappingPublic;
    private byte[] terminalMappingPublic;
    private byte[] mappedGenerator;
    private byte[] cardEphemeralPublic;
    private byte[] terminalEphemeralPublic;
    private byte[] ssc;
    private ECPrivateKey nonceScalar;
    private ECPrivateKey pinlessKey;
    private byte signAlgorithm;
    private byte signKeyReference;
    private byte paceStage;
    private byte paceSecretRef;
    private boolean secureSession;
    private boolean paceCryptoInitialized;
    private boolean signingCryptoInitialized;
    private boolean runtimeInitialized;

    protected JeDIApplet(byte[] aid, short aidOffset, byte aidLength) {
        mrtdInstance = aidLength == (byte)AID_eMRTD.length && Util.arrayCompare(aid, aidOffset, AID_eMRTD, (short)0, (short)AID_eMRTD.length) == 0;
        pinlessInstance = aidLength == AID_PrijavaBrezPINa.length && aid[(short)(aidOffset + aidLength - 1)] == (byte)0x31;
        viewSwitched = JCSystem.makeTransientBooleanArray((short)1, JCSystem.CLEAR_ON_DESELECT);
        register(aid, aidOffset, aidLength);
    }

    /** True while the pinless application (AID31) is presented. */
    private boolean pinlessView() {
        return pinlessInstance != viewSwitched[0];
    }

    /* Match a SELECT by DF name against both application AIDs, optionally
     * followed by a 2-byte EF identifier, and present the selected
     * application. Returns the AID length, or 0 if neither AID matches. */
    private short selectApplicationAid(byte[] data, short offset, short length) {
        if (length != (short)AID_PodpisInPrijava.length
                && length != (short)(AID_PodpisInPrijava.length + 2)
                && length != (short)AID_eMRTD.length
                && length != (short)(AID_eMRTD.length + 2))
            return 0;
        if (Util.arrayCompare(data, offset, AID_eMRTD, (short)0, (short)AID_eMRTD.length) == 0) {
            mrtdView = true;
            return (short)AID_eMRTD.length;
        }
        mrtdView = false;
        boolean pinless;
        if (Util.arrayCompare(data, offset, AID_PrijavaBrezPINa, (short)0, (short)AID_PrijavaBrezPINa.length) == 0)
            pinless = true;
        else if (Util.arrayCompare(data, offset, AID_PodpisInPrijava, (short)0, (short)AID_PodpisInPrijava.length) == 0)
            pinless = false;
        else
            return 0;
        boolean switched = pinless != pinlessInstance;
        if (viewSwitched[0] != switched) {
            /* PIN authentication is card-wide and survives AID view changes. */
            viewSwitched[0] = switched;
            if (pinlessInstance)
                clearSharedClientSession();
        }
        return (short)AID_PodpisInPrijava.length;
    }

    private void initRuntimeState() {
        if (runtimeInitialized)
            return;
        initPinObjects();
        if (sharedWork == null) {
            /* 1900 bytes covers the 636-byte leaf plus padding and the SM
             * staging buffers (largest high-water mark: 1200 + 640). */
            sharedWork = JCSystem.makeTransientByteArray((short)1900, JCSystem.CLEAR_ON_DESELECT);
            sharedPaceNonce = JCSystem.makeTransientByteArray((short)16, JCSystem.CLEAR_ON_DESELECT);
            sharedPaceCan = JCSystem.makeTransientByteArray((short)16, JCSystem.CLEAR_ON_DESELECT);
            sharedMappingPublic = JCSystem.makeTransientByteArray(PACE_POINT_LENGTH, JCSystem.CLEAR_ON_DESELECT);
            sharedTerminalMappingPublic = JCSystem.makeTransientByteArray(PACE_POINT_LENGTH, JCSystem.CLEAR_ON_DESELECT);
            sharedMappedGenerator = JCSystem.makeTransientByteArray(PACE_POINT_LENGTH, JCSystem.CLEAR_ON_DESELECT);
            sharedCardEphemeralPublic = JCSystem.makeTransientByteArray(PACE_POINT_LENGTH, JCSystem.CLEAR_ON_DESELECT);
            sharedTerminalEphemeralPublic = JCSystem.makeTransientByteArray(PACE_POINT_LENGTH, JCSystem.CLEAR_ON_DESELECT);
            sharedSsc = JCSystem.makeTransientByteArray((short)16, JCSystem.CLEAR_ON_DESELECT);
        }
        work = sharedWork;
        paceNonce = sharedPaceNonce;
        paceCan = sharedPaceCan;
        mappingPublic = sharedMappingPublic;
        terminalMappingPublic = sharedTerminalMappingPublic;
        mappedGenerator = sharedMappedGenerator;
        cardEphemeralPublic = sharedCardEphemeralPublic;
        terminalEphemeralPublic = sharedTerminalEphemeralPublic;
        ssc = sharedSsc;
        runtimeInitialized = true;
    }

    private void initPinObjects() {
        if (sharedPinAuthentication == null)
            sharedPinAuthentication = JCSystem.makeTransientBooleanArray((short)3, JCSystem.CLEAR_ON_RESET);
        if (pin == null) {
            pin = new OwnerPIN(NORMAL_PIN_TRIES, PIN_LENGTH);
            pin.update(DEFAULT_PIN, (short)0, PIN_LENGTH);
            signaturePin = new OwnerPIN(PIN_TRIES, PIN_LENGTH);
            signaturePin.update(DEFAULT_PIN, (short)0, PIN_LENGTH);
            puk = new OwnerPIN(PUK_TRIES, PUK_LENGTH);
            puk.update(DEFAULT_PUK, (short)0, PUK_LENGTH);
        }
        /* AID31 resolves the shared PIN applet lazily in ensurePinService().
         * File selection and PKCS#15 discovery must work before PIN bridging. */
    }

    private void initPaceCrypto() {
        if (paceCryptoInitialized)
            return;
        smSessionKey = (AESKey)KeyBuilder.buildKey(KeyBuilder.TYPE_AES, KeyBuilder.LENGTH_AES_256, false);
        smMacKey = (AESKey)KeyBuilder.buildKey(KeyBuilder.TYPE_AES, KeyBuilder.LENGTH_AES_256, false);
        aesCbc = Cipher.getInstance(Cipher.ALG_AES_BLOCK_128_CBC_NOPAD, false);
        aesEcb = Cipher.getInstance(Cipher.ALG_AES_BLOCK_128_ECB_NOPAD, false);
        paceMapping = KeyAgreement.getInstance(KeyAgreement.ALG_EC_PACE_GM, false);
        ecdh = KeyAgreement.getInstance(KeyAgreement.ALG_EC_SVDP_DH_PLAIN, false);
        ecdhXY = KeyAgreement.getInstance(KeyAgreement.ALG_EC_SVDP_DH_PLAIN_XY, false);
        sha256 = MessageDigest.getInstance(MessageDigest.ALG_SHA_256, false);
        paceKey = (AESKey)KeyBuilder.buildKey(KeyBuilder.TYPE_AES, KeyBuilder.LENGTH_AES_256, false);
        random = RandomData.getInstance(RandomData.ALG_SECURE_RANDOM);
        nonceScalar = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PRIVATE, KeyBuilder.LENGTH_EC_FP_256, false);
        setPaceCurve((ECKey)nonceScalar);
        mappingPair = new KeyPair(KeyPair.ALG_EC_FP, KeyBuilder.LENGTH_EC_FP_256);
        ephemeralPair = new KeyPair(KeyPair.ALG_EC_FP, KeyBuilder.LENGTH_EC_FP_256);
        paceCryptoInitialized = true;
    }

    private void initSigningCrypto() {
        if (signingCryptoInitialized)
            return;
        if (pinlessInstance) {
            pinlessKey = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PRIVATE, KeyBuilder.LENGTH_EC_FP_384, false);
            setCurve((ECKey)pinlessKey, CurveData.G);
            pinlessKey.setS(PinlessKeyData.SCALAR, (short)0, (short)PinlessKeyData.SCALAR.length);
        } else {
            signingKey = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PRIVATE, KeyBuilder.LENGTH_EC_FP_384, false);
            setCurve((ECKey)signingKey, CurveData.G);
            signingKey.setS(SigningKeyData.SCALAR, (short)0, (short)SigningKeyData.SCALAR.length);
            signatureKey = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PRIVATE, KeyBuilder.LENGTH_EC_FP_384, false);
            setCurve((ECKey)signatureKey, CurveData.G);
            signatureKey.setS(SigningKey2Data.SCALAR, (short)0, (short)SigningKey2Data.SCALAR.length);
        }
        /* OpenSC sends precomputed SHA-1/SHA-256 digests and raw ECDSA data
         * through the same PSO command. JxRyyy exposes the precomputed-hash
         * entry point on the matching digest/ECDSA engines. Instantiate each
         * engine lazily so an unsupported, unused digest does not block the
         * other signing profiles. */
        signingCryptoInitialized = true;
    }

    private Signature precomputedSigner() {
        if (signAlgorithm == ECDSA_SHA1) {
            if (ecdsaSha1Precomp == null)
                ecdsaSha1Precomp = Signature.getInstance(MessageDigest.ALG_SHA, Signature.SIG_CIPHER_ECDSA, Cipher.PAD_NULL, false);
            return ecdsaSha1Precomp;
        }
        if (signAlgorithm == ECDSA_SHA256) {
            if (ecdsaSha256Precomp == null)
                ecdsaSha256Precomp = Signature.getInstance(MessageDigest.ALG_SHA_256, Signature.SIG_CIPHER_ECDSA, Cipher.PAD_NULL, false);
            return ecdsaSha256Precomp;
        }
        if (ecdsaSignaturePrecomp == null)
            ecdsaSignaturePrecomp = findSha384Signer();
        return ecdsaSignaturePrecomp;
    }

    /* Cards differ in which ECDSA engine accepts a precomputed 48-byte digest.
     * Probe the candidates at runtime and use the first one the card offers.
     * The caller caches the result, so this runs once per applet instance. */
    private static Signature findSha384Signer() {
        try {
            return Signature.getInstance(MessageDigest.ALG_SHA_384, Signature.SIG_CIPHER_ECDSA, Cipher.PAD_NULL, false);
        } catch (CryptoException e) {
            if (e.getReason() != CryptoException.NO_SUCH_ALGORITHM)
                throw e;
        }
        try {
            return Signature.getInstance(Signature.ALG_ECDSA_SHA_384, false);
        } catch (CryptoException e) {
            if (e.getReason() != CryptoException.NO_SUCH_ALGORITHM)
                throw e;
        }
        return Signature.getInstance(MessageDigest.ALG_NULL,
            Signature.SIG_CIPHER_ECDSA, Cipher.PAD_NULL, false);
    }

    /* eOI's raw ECDSA profile uses a P-384-sized precomputed digest. */
    private short copyRawEcdsaDigest(byte[] source, short sourceOffset, short sourceLength) {
        Util.arrayCopyNonAtomic(source, sourceOffset, work, (short)1600, (short)48);
        return (short)48;
    }

    private static void setCurve(ECKey key, byte[] generator) {
        key.setFieldFP(CurveData.P, (short)0, (short)CurveData.P.length);
        key.setA(CurveData.A, (short)0, (short)CurveData.A.length);
        key.setB(CurveData.B, (short)0, (short)CurveData.B.length);
        key.setG(generator, (short)0, (short)generator.length);
        key.setR(CurveData.N, (short)0, (short)CurveData.N.length);
        key.setK((short)1);
    }

    private static void setPaceCurve(ECKey key) {
        key.setFieldFP(PaceCurveData.P, (short)0, (short)PaceCurveData.P.length);
        key.setA(PaceCurveData.A, (short)0, (short)PaceCurveData.A.length);
        key.setB(PaceCurveData.B, (short)0, (short)PaceCurveData.B.length);
        key.setG(PaceCurveData.G, (short)0, (short)PaceCurveData.G.length);
        key.setR(PaceCurveData.N, (short)0, (short)PaceCurveData.N.length);
        key.setK((short)1);
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        installInstance(bArray, bOffset, bLength);
    }

    private static void installInstance(byte[] bArray, short bOffset, byte bLength) {
        if (bArray == null || bOffset >= bArray.length)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        short installEnd = (short)(bOffset + bLength);
        if (CardData.DIR == null) {
            CardData.initialize();
            P15Data.initialize();
            P15DataPinless.initialize();
            P15DataFiles.initialize();
            P15DataPinlessFiles.initialize();
        }
        byte aidLength = bArray[bOffset];
        short aidOffset = (short)(bOffset + 1);
        if ((short)(aidOffset + aidLength) > installEnd || !isSupportedInstanceAid(bArray, aidOffset, aidLength))
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        short instanceAIDOffset = aidOffset;
        byte instanceAIDLength = aidLength;
        short parameterOffset = (short)(aidOffset + aidLength);
        if (parameterOffset < installEnd) {
            short controlLength = (short)(bArray[parameterOffset++] & 0xFF);
            parameterOffset += controlLength;
            if (parameterOffset < installEnd) {
                short appDataLength = (short)(bArray[parameterOffset++] & 0xFF);
                if ((short)(parameterOffset + appDataLength) > installEnd)
                    ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                if (appDataLength >= (short)2 && bArray[parameterOffset] == (byte)0xC9 && (short)(bArray[(short)(parameterOffset + 1)] & 0xFF) == (short)(appDataLength - 2)) {
                    parameterOffset += (short)2;
                    appDataLength -= (short)2;
                }
                if (appDataLength >= (short)3 && bArray[parameterOffset] == (byte)0xE1 && (short)(bArray[(short)(parameterOffset + 1)] & 0xFF) <= (short)(appDataLength - 2)) {
                    byte profileAidLength = bArray[(short)(parameterOffset + 1)];
                    instanceAIDOffset = (short)(parameterOffset + 2);
                    instanceAIDLength = profileAidLength;
                    parameterOffset += (short)(2 + profileAidLength);
                    appDataLength -= (short)(2 + profileAidLength);
                    if (!isSupportedInstanceAid(bArray, instanceAIDOffset, instanceAIDLength))
                        ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                }
                configureEncryptedCan(bArray, parameterOffset, appDataLength);
            }
        }
        new JeDIApplet(bArray, instanceAIDOffset, instanceAIDLength);
    }

    private static boolean isSupportedInstanceAid(byte[] aid, short offset, byte length) {
        return (length == (byte)AID_PodpisInPrijava.length
                    && (Util.arrayCompare(aid, offset, AID_PodpisInPrijava, (short)0, (short)AID_PodpisInPrijava.length) == 0
                        || Util.arrayCompare(aid, offset, AID_PrijavaBrezPINa, (short)0, (short)AID_PrijavaBrezPINa.length) == 0))
                || (length == (byte)AID_eMRTD.length && Util.arrayCompare(aid, offset, AID_eMRTD, (short)0, (short)AID_eMRTD.length) == 0);
    }

    /* App-specific install parameters are E0 01 || CAN || PIN || PUK,
     * with each credential encoded as fixed-length ASCII digits.
     * GPJ's default C9 00 data leaves the embedded E000 fixture unchanged. */
    private static void configureEncryptedCan(byte[] params, short offset, short length) {
        /* Some installers pass the C9 application-parameter TLV intact;
         * others pass only its value to Applet.install(). */
        if (length >= (short)2 && params[offset] == (byte)0xC9 && (short)(params[(short)(offset + 1)] & 0xFF) == (short)(length - 2)) {
            offset += (short)2;
            length -= (short)2;
        }
        if (length == (short)0)
            return;
        if (length == (short)2 && params[offset] == (byte)0xC9 && params[(short)(offset + 1)] == (byte)0x00)
            return;
        if (length != (short)24 || params[offset] != (byte)0xE0 || params[(short)(offset + 1)] != (byte)0x01)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        for (short i = 0; i < (short)6; i++) {
            byte digit = params[(short)(offset + 2 + i)];
            if (digit < (byte)'0' || digit > (byte)'9')
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        }
        for (short i = 0; i < PIN_LENGTH; i++) {
            byte digit = params[(short)(offset + 8 + i)];
            if (digit < (byte)'0' || digit > (byte)'9')
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        }
        for (short i = 0; i < PUK_LENGTH; i++) {
            byte digit = params[(short)(offset + 14 + i)];
            if (digit < (byte)'0' || digit > (byte)'9')
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        }
        Util.arrayCopyNonAtomic(params, (short)(offset + 8), DEFAULT_PIN, (short)0, PIN_LENGTH);
        Util.arrayCopyNonAtomic(params, (short)(offset + 14), DEFAULT_PUK, (short)0, PUK_LENGTH);
        try {
            createEncryptedCan(params, (short)(offset + 2));
        } catch (CryptoException e) {
            ISOException.throwIt(ISO7816.SW_FUNC_NOT_SUPPORTED);
        }
    }

    private static void createEncryptedCan(byte[] params, short canOffset) {
        final short base = (short)0;
        final short doubled = (short)16;
        final short roundInput = (short)32;
        final short roundValue = (short)48;
        final short serialBlock = (short)64;
        final short key1 = (short)80;
        final short key2 = (short)96;
        final short plaintext = (short)128;
        final short zero = (short)144;
        byte[] scratch = new byte[160];
        AESKey key = (AESKey)KeyBuilder.buildKey(KeyBuilder.TYPE_AES, KeyBuilder.LENGTH_AES_256, false);
        Cipher aes = Cipher.getInstance(Cipher.ALG_AES_BLOCK_128_ECB_NOPAD, false);
        key.setKey(PACE_CAN_MAGIC_KEY, (short)0);
        deriveCanKeyHalf(E000_SEED, (byte)1, key, aes, scratch, base, doubled, roundInput, roundValue, serialBlock, zero, key1);
        deriveCanKeyHalf(E000_SEED, (byte)2, key, aes, scratch, base, doubled, roundInput, roundValue, serialBlock, zero, key2);

        Util.arrayCopyNonAtomic(params, canOffset, scratch, plaintext, (short)6);
        key.setKey(scratch, key1);
        aes.init(key, Cipher.MODE_ENCRYPT);
        aes.doFinal(scratch, plaintext, (short)16, CardData.ENCRYPTED_CAN, (short)0);
        Util.arrayCopyNonAtomic(E000_SEED, (short)0, CardData.ENCRYPTED_CAN, (short)16, (short)8);
        key.clearKey();
        Util.arrayFillNonAtomic(scratch, (short)0, (short)scratch.length, (byte)0);
    }

    private static void deriveCanKeyHalf(byte[] serial, byte round,
            AESKey key, Cipher aes, byte[] scratch, short base, short doubled,
            short roundInput, short roundValue, short serialBlock, short zero,
            short keyOffset) {
        /* Preserve already-derived round key at offsets 80/96 while reusing
         * the first 80 bytes as scratch for the other half. */
        Util.arrayFillNonAtomic(scratch, (short)0, (short)80, (byte)0);
        aes.init(key, Cipher.MODE_ENCRYPT);
        aes.doFinal(scratch, zero, (short)16, scratch, base);
        rotateCanBlock(scratch, base, doubled);
        rotateCanBlock(scratch, doubled, base);

        scratch[(short)(roundInput + 11)] = (byte)4;
        scratch[(short)(roundInput + 13)] = (byte)1;
        scratch[(short)(roundInput + 15)] = round;
        aes.init(key, Cipher.MODE_ENCRYPT);
        aes.doFinal(scratch, roundInput, (short)16, scratch, roundValue);
        Util.arrayCopyNonAtomic(serial, (short)0, scratch, serialBlock, (short)8);
        scratch[(short)(serialBlock + 8)] = (byte)0x80;
        for (short i = 0; i < (short)16; i++)
            scratch[(short)(base + i)] ^= (byte)(scratch[(short)(serialBlock + i)] ^ scratch[(short)(roundValue + i)]);
        aes.init(key, Cipher.MODE_ENCRYPT);
        aes.doFinal(scratch, base, (short)16, scratch, keyOffset);
    }

    public boolean select() {
        /* Keep AID31 selection lightweight. Its runtime buffers are allocated
         * on the first non-SELECT APDU, after the JCRE has accepted the AID. */
        if (!pinlessInstance)
            initRuntimeState();
        mrtdView = false;
        viewSwitched[0] = false;
        selected = null;
        resetSecureState();
        paceStage = (byte)0;
        return true;
    }

    public void deselect() {
        mrtdView = false;
        selected = null;
        if (pinlessInstance)
            clearSharedClientSession();
        resetSecureState();
        paceStage = (byte)0;
    }

    private void resetSecureState() {
        if (pinlessInstance)
            clearSharedClientSession();
        pinUnblockAuthorized = (byte)0;
        secureSession = false;
        if (smSessionKey != null)
            smSessionKey.clearKey();
        if (smMacKey != null)
            smMacKey.clearKey();
        if (paceKey != null)
            paceKey.clearKey();
        if (nonceScalar != null)
            nonceScalar.clearKey();
        if (pinlessKey != null)
            pinlessKey.clearKey();
        if (mappingPair != null) {
            mappingPair.getPrivate().clearKey();
            mappingPair.getPublic().clearKey();
        }
        if (ephemeralPair != null) {
            ephemeralPair.getPrivate().clearKey();
            ephemeralPair.getPublic().clearKey();
        }
        if (ssc != null)
            Util.arrayFillNonAtomic(ssc, (short)0, (short)ssc.length, (byte)0);
        if (paceNonce != null)
            Util.arrayFillNonAtomic(paceNonce, (short)0, (short)paceNonce.length, (byte)0);
        if (work != null)
            Util.arrayFillNonAtomic(work, (short)0, (short)work.length, (byte)0);
    }

    public javacard.framework.Shareable getShareableInterfaceObject(javacard.framework.AID clientAID, byte parameter) {
        if (!pinlessInstance && parameter == (byte)0 && (clientAID.equals(AID_PrijavaBrezPINa, (short)0, (byte)AID_PrijavaBrezPINa.length) || clientAID.equals(AID_eMRTD, (short)0, (byte)AID_eMRTD.length))) {
            initPinObjects();
            return this;
        }
        return null;
    }

    private void clearSharedClientSession() {
        if (pinService != null)
            pinService.clearClientSession();
    }

    private void ensurePinService() {
        if (!pinlessInstance && !mrtdInstance)
            return;
        if (pinService == null) {
            javacard.framework.AID owner = JCSystem.lookupAID(AID_PodpisInPrijava, (short)0, (byte)AID_PodpisInPrijava.length);
            if (owner != null)
                pinService = (PinSharing)JCSystem.getAppletShareableInterfaceObject(owner, (byte)0);
        }
    }

    private short callSharedVerify(byte reference, byte[] data, short offset, short length) {
        short firstThree = 0;
        short middleThree = 0;
        short lastFour = 0;
        if (length != PIN_LENGTH && length != PUK_LENGTH)
            return ISO7816.SW_WRONG_LENGTH;
        for (short i = 0; i < length; i++) {
            byte digit = data[(short)(offset + i)];
            if (digit < (byte)'0' || digit > (byte)'9')
                return ISO7816.SW_WRONG_DATA;
            if (i < (short)3)
                firstThree = (short)(firstThree * 10 + digit - (byte)'0');
            else if (i < (short)6)
                middleThree = (short)(middleThree * 10 + digit - (byte)'0');
            else
                lastFour = (short)(lastFour * 10 + digit - (byte)'0');
        }
        try {
            ensurePinService();
            if (pinService != null) {
                short result = pinService.verify(reference, firstThree, middleThree, lastFour, length);
                return result;
            }
        } catch (RuntimeException e) {
            /* Some Java Card 3.0.5 runtimes reject cross-context PIN checks.
             * Both applets receive the same install PIN; use the local copy if
             * the shared service is unavailable on that platform. */
        }
        return verifyLocalPin(reference, data, offset, length);
    }

    private short verifyLocalPin(byte reference, byte[] data, short offset, short length) {
        if ((reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK) || length != (reference == REF_PUK ? PUK_LENGTH : PIN_LENGTH))
            return ISO7816.SW_WRONG_LENGTH;
        OwnerPIN target = reference == REF_PUK ? puk : (reference == REF_SignPIN ? signaturePin : pin);
        if (target == null)
            return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        if (!target.check(data, offset, (byte)length)) {
            setPinAuthenticated(reference, false);
            return ISO7816ext._SW_VERIFICATION_FAILED(target.getTriesRemaining());
        }
        setPinAuthenticated(reference, true);
        return ISO7816.SW_NO_ERROR;
    }

    private short callSharedChange(byte p1, byte p2, byte[] data, short offset, short length) {
        short firstThree = 0;
        short middleThree = 0;
        short lastFour = 0;
        if (p1 != (byte)0x01 || length != PIN_LENGTH)
            return ISO7816.SW_WRONG_LENGTH;
        for (short i = 0; i < length; i++) {
            byte digit = data[(short)(offset + i)];
            if (digit < (byte)'0' || digit > (byte)'9')
                return ISO7816.SW_WRONG_DATA;
            if (i < (short)3)
                firstThree = (short)(firstThree * 10 + digit - (byte)'0');
            else if (i < (short)6)
                middleThree = (short)(middleThree * 10 + digit - (byte)'0');
            else
                lastFour = (short)(lastFour * 10 + digit - (byte)'0');
        }
        try {
            ensurePinService();
            if (pinService == null)
                return ISO7816.SW_FUNC_NOT_SUPPORTED;
            return pinService.change(p1, p2, firstThree, middleThree, lastFour, length);
        } catch (RuntimeException e) {
            /* Do not claim success when AID30's authoritative PIN could not
             * be updated through the shareable interface. */
        }
        return ISO7816.SW_FUNC_NOT_SUPPORTED;
    }

    private void decodePinDigits(short firstThree, short middleThree, short lastFour, short length) {
        if (pinScratch == null)
            pinScratch = new byte[PIN_BRIDGE_LENGTH];
        short lastCount = length > (short)6 ? (short)(length - 6) : (short)0;
        short middleCount = length > (short)3 ? (length > (short)6 ? (short)3 : (short)(length - 3)) : (short)0;
        short firstCount = length > (short)3 ? (short)3 : length;
        short i = (short)(firstCount + middleCount + lastCount);
        short value = lastFour;
        for (short n = 0; n < lastCount; n++) {
            pinScratch[--i] = (byte)('0' + value % 10);
            value /= 10;
        }
        value = middleThree;
        for (short n = 0; n < middleCount; n++) {
            pinScratch[--i] = (byte)('0' + value % 10);
            value /= 10;
        }
        value = firstThree;
        for (short n = 0; n < firstCount; n++) {
            pinScratch[--i] = (byte)('0' + value % 10);
            value /= 10;
        }
    }

    private short callSharedUnblock(byte p1, byte p2, short length) {
        ensurePinService();
        if (pinService == null)
            return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        return pinService.unblock(p1, p2, length);
    }

    public void process(APDU apdu) {
        if (selectingApplet())
            return;
        byte[] buffer = apdu.getBuffer();
        if (buffer[ISO7816.OFFSET_CLA] == (byte)0xF3 && buffer[ISO7816.OFFSET_INS] == INS_GET_DATA)
            ISOException.throwIt(ISO7816.SW_CLA_NOT_SUPPORTED);
        if (mrtdInstance) {
            processMrtdAid(apdu);
            return;
        }
        initRuntimeState();
        if ((buffer[ISO7816.OFFSET_CLA] & (byte)0x0C) == (byte)0x0C) {
            processSecure(apdu, buffer);
            return;
        }
        byte ins = buffer[ISO7816.OFFSET_INS];

        if (ins == (byte)0xA4)
            selectFile(apdu, buffer);
        else if (ins == (byte)0xB0)
            readBinary(apdu, buffer);
        else if (ins == INS_VERIFY_PIN)
            verifyPin(apdu, buffer);
        else if (ins == INS_EXTERNAL_AUTHENTICATE)
            ISOException.throwIt(externalAuthenticateStatus());
        else if (ins == INS_CHANGE_REFERENCE_DATA || ins == INS_RESET_RETRY_COUNTER)
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        else if (ins == INS_MSE)
            handleMse(apdu, buffer);
        else if (ins == INS_GENERAL_AUTHENTICATE)
            handleGeneralAuthenticate(apdu, buffer);
        else if (ins == INS_SIGN) {
            if (buffer[ISO7816.OFFSET_P1] != (byte)0x9E || buffer[ISO7816.OFFSET_P2] != (byte)0x9A)
                ISOException.throwIt(ISO7816.SW_INCORRECT_P1P2);
            computeDigitalSignature(apdu, buffer);
        } else if (ins == INS_GET_DATA)
            getData(apdu, buffer);
        else if (ins == (byte)0xDA)
            putData(apdu, buffer);
        else if (ins == (byte)0x84)
            getChallenge(apdu, buffer);
        else
            ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
    }

    private void processMrtdAid(APDU apdu) {
        byte[] buffer = apdu.getBuffer();
        byte ins = buffer[ISO7816.OFFSET_INS];

        if ((buffer[ISO7816.OFFSET_CLA] & (byte)0x0C) == (byte)0x0C) {
            processSecure(apdu, buffer);
            return;
        }

        /* The real eOI exposes a small LDS view under the eMRTD AID. OpenSC
         * probes PKCS#15 names first (SELECT P1=09); those are absent, but
         * selecting the MF succeeds and lets it read EF.CardAccess for PACE. */
        if (ins == (byte)0xA4) {
            if (buffer[ISO7816.OFFSET_P1] == (byte)0x09)
                ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
            selectFile(apdu, buffer);
            return;
        }
        if (ins == (byte)0xB0) {
            readBinary(apdu, buffer);
            return;
        }
        if (ins == INS_MSE) {
            handleMse(apdu, buffer);
            return;
        }
        if (ins == INS_GENERAL_AUTHENTICATE) {
            handleGeneralAuthenticate(apdu, buffer);
            return;
        }
        if (ins == INS_VERIFY_PIN) {
            verifyPin(apdu, buffer);
            return;
        }
        if (ins == INS_EXTERNAL_AUTHENTICATE)
            ISOException.throwIt(externalAuthenticateStatus());
        if (ins == INS_GET_DATA) {
            getData(apdu, buffer);
            return;
        }
        if (ins == (byte)0xDA) {
            putData(apdu, buffer);
            return;
        }
        if (ins == (byte)0x84) {
            getChallenge(apdu, buffer);
            return;
        }
        ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
    }

    /* EAC ISO secure messaging: SSC || padded header/data for command MACs;
     * DO87 uses AES-CBC with IV = AES-ECB(Kenc, SSC), and response status is
     * authenticated in DO99. */
    private void processSecure(APDU apdu, byte[] buffer) {
        try {
            processSecureCommand(apdu, buffer);
        } catch (ISOException e) {
            resetSecureState();
            paceStage = (byte)0;
            throw e;
        }
    }

    private void processSecureCommand(APDU apdu, byte[] buffer) {
        short received = apdu.setIncomingAndReceive();
        short cdataOffset = apdu.getOffsetCdata();
        short incomingLength = apdu.getIncomingLength();
        while (received < incomingLength) {
            short n = apdu.receiveBytes(cdataOffset);
            if (n <= 0)
                ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
            received += n;
        }
        if (!secureSession || paceStage != 4)
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        incrementSsc();

        short p = cdataOffset;
        short end = (short)(p + incomingLength);
        short dataTlvEnd = -1;
        short do87 = -1;
        short do87Length = 0;
        short do97 = -1;
        short do97Length = 0;
        short do8e = -1;
        short do8eLength = 0;
        short commandDataLength = 0;
        while (p < end) {
            short tagOffset = p;
            byte tag = buffer[p++];
            short lengthOffset = p;
            short length = readBerLength(buffer, p, end);
            if (length < 0)
                ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
            p = (short)(p + berLengthBytes(buffer[lengthOffset]));
            if ((short)(p + length) > end)
                ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
            if (tag == (byte)0x87) {
                if (do87 >= 0)
                    ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                do87 = p;
                do87Length = length;
            } else if (tag == (byte)0x97) {
                if (do97 >= 0)
                    ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                do97 = p;
                do97Length = length;
            } else if (tag == (byte)0x8E) {
                if (do8e >= 0 || (short)(p + length) != end)
                    ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                do8e = p;
                do8eLength = length;
                dataTlvEnd = tagOffset;
            } else {
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }
            p = (short)(p + length);
        }
        if (do8e < 0 || do8eLength != 8 || dataTlvEnd < cdataOffset)
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);

        short macLength = buildCommandMacInput(buffer, cdataOffset, dataTlvEnd);
        aesCmac256(smMacKey, work, (short)0, macLength, work, (short)1500);
        if (Util.arrayCompare(work, (short)1500, buffer, do8e, (short)8) != 0) {
            resetSecureState();
            paceStage = (byte)0;
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        }

        if (do87 >= 0) {
            if (do87Length < 17 || buffer[do87] != (byte)0x01 || ((do87Length - 1) & 15) != 0)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            makeSmIv(work, (short)900);
            aesCbc.init(smSessionKey, Cipher.MODE_DECRYPT, work, (short)900, (short)16);
            short plainLength = aesCbc.doFinal(buffer, (short)(do87 + 1), (short)(do87Length - 1), work, (short)500);
            short unpadded = removeIsoPadding(work, (short)500, plainLength);
            if (unpadded < 0)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            commandDataLength = unpadded;
            Util.arrayCopyNonAtomic(work, (short)500, work, (short)300, commandDataLength);
        } else if (do97 >= 0 && do97Length != 1 && do97Length != 2)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);

        short responseLength = 0;
        byte ins = buffer[ISO7816.OFFSET_INS];
        byte logicalCla = (byte)(buffer[ISO7816.OFFSET_CLA] & (byte)0xF3);
        short status;
        if (logicalCla == (byte)0xF3 && ins == INS_GET_DATA)
            status = ISO7816.SW_CLA_NOT_SUPPORTED;
        else
            status = secureDispatch(ins, buffer[ISO7816.OFFSET_P1], buffer[ISO7816.OFFSET_P2], work, (short)300, commandDataLength, work, (short)800, SM_MAX_RESPONSE_DATA, do97, do97Length, buffer);
        if (status == ISO7816.SW_NO_ERROR)
            responseLength = lastResponseLength;
        wrapAndSendSecure(apdu, work, (short)800, responseLength, status);
        Util.arrayFillNonAtomic(work, (short)0, (short)work.length, (byte)0);
    }

    private short lastResponseLength;

    /* Convert Java Card's DER signature encoding to the fixed-width P-384
     * r || s encoding returned by the eOI card and expected by OpenSC. */
    private short derEcdsaToRaw(byte[] signature, short offset, short length) {
        short p = offset;
        short end = (short)(offset + length);
        short sequenceLength;
        short sequenceEnd;
        short rLength;
        short rOffset;
        short sLength;
        short sOffset;
        if (length < 8 || signature[p++] != (byte)0x30 || p >= end)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        byte lengthTag = signature[p++];
        if (lengthTag >= 0)
            sequenceLength = (short)(lengthTag & 0x7F);
        else if (lengthTag == (byte)0x81 && p < end)
            sequenceLength = (short)(signature[p++] & 0xFF);
        else {
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            return (short)0;
        }
        sequenceEnd = (short)(p + sequenceLength);
        if (sequenceEnd != end || signature[p++] != (byte)0x02 || p >= sequenceEnd)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        rLength = (short)(signature[p++] & 0xFF);
        rOffset = p;
        p = (short)(p + rLength);
        if (rLength == 49 && signature[rOffset] == 0) {
            rOffset++;
            rLength--;
        }
        if (rLength < 1 || rLength > 48 || (short)(p + 2) > sequenceEnd || signature[p++] != (byte)0x02)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        sLength = (short)(signature[p++] & 0xFF);
        sOffset = p;
        p = (short)(p + sLength);
        if (sLength == 49 && signature[sOffset] == 0) {
            sOffset++;
            sLength--;
        }
        if (p != sequenceEnd || sLength < 1 || sLength > 48)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);

        Util.arrayFillNonAtomic(work, (short)1400, (short)96, (byte)0);
        Util.arrayCopyNonAtomic(signature, rOffset, work, (short)(1448 - rLength), rLength);
        Util.arrayCopyNonAtomic(signature, sOffset, work, (short)(1496 - sLength), sLength);
        Util.arrayCopyNonAtomic(work, (short)1400, signature, offset, (short)96);
        return (short)96;
    }

    private short secureDispatch(byte ins, byte p1, byte p2, byte[] command,
            short commandOffset, short commandLength, byte[] response,
            short responseOffset, short maxResponse, short do97, short do97Length,
            byte[] apduBuffer) {
        lastResponseLength = 0;
        if (ins == (byte)0xA4)
            return secureSelect(p1, p2, command, commandOffset, commandLength, response, responseOffset);
        if (ins == (byte)0xB0) {
            if (selected == EF_CCCC && !isContactInterface())
                return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
            if ((p1 & (byte)0x80) != 0) {
                if ((p1 & (byte)0x1F) != (byte)0x1C)
                    return ISO7816.SW_FILE_NOT_FOUND;
                selected = EF_CardAccess;
                selectedFileSize = (short)EF_CardAccess.length;
            }
            if (selected == null)
                return ISO7816.SW_COMMAND_NOT_ALLOWED;
            short offset = (p1 & (byte)0x80) != 0 ? (short)(p2 & 0xFF) : (short)(((p1 & 0x7F) << 8) | (p2 & 0xFF));
            if (offset >= selectedFileSize)
                return ISO7816.SW_WRONG_P1P2;
            short le = 256;
            if (do97 >= 0) {
                le = (short)(apduBuffer[do97] & 0xFF);
                if (do97Length == 2)
                    le = (short)((le << 8) | (apduBuffer[(short)(do97 + 1)] & 0xFF));
                if (le == 0)
                    le = 256;
            }
            short amount = (short)(selectedFileSize - offset);
            if (amount > le)
                amount = le;
            if (amount > maxResponse)
                amount = maxResponse;
            Util.arrayFillNonAtomic(response, responseOffset, amount, (byte)0);
            if (offset < selected.length) {
                short available = (short)(selected.length - offset);
                short copyLength = available < amount ? available : amount;
                if (copyLength > 0)
                    Util.arrayCopyNonAtomic(selected, offset, response, responseOffset, copyLength);
            }
            lastResponseLength = amount;
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == INS_VERIFY_PIN) {
            if (p1 == (byte)0x00 && commandLength == (short)0)
                return pinRetryStatus(p2);
            return verifyPinValue(p2, command, commandOffset, commandLength);
        }
        if (ins == INS_EXTERNAL_AUTHENTICATE)
            return externalAuthenticateStatus();
        if (ins == INS_EXTERNAL_AUTHENTICATE)
            return ISO7816ext.SW_AUTHENTICATION_METHOD_BLOCKED;
        if (ins == (byte)0x84) {
            if (p1 != 0 || p2 != 0)
                return ISO7816.SW_INCORRECT_P1P2;
            short requested = 0;
            if (do97 >= 0) {
                requested = (short)(apduBuffer[do97] & 0xFF);
                if (do97Length == 2)
                    requested = (short)((requested << 8) | (apduBuffer[(short)(do97 + 1)] & 0xFF));
            }
            /* ISO 7816 encodes Le=00 as 256 bytes. */
            if (requested == 0)
                requested = (short)256;
            if (requested > maxResponse)
                return ISO7816.SW_WRONG_LENGTH;
            if (random == null)
                random = RandomData.getInstance(RandomData.ALG_SECURE_RANDOM);
            random.generateData(response, responseOffset, requested);
            lastResponseLength = requested;
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == INS_CHANGE_REFERENCE_DATA)
            return changePin(p1, p2, command, commandOffset, commandLength);
        if (ins == INS_RESET_RETRY_COUNTER)
            return unblockPin(p1, p2, commandLength);
        if (ins == INS_MSE && p1 == (byte)0x81 && p2 == (byte)0xB6) {
            short alg = findTlv(command, commandOffset, commandLength, (byte)0x91);
            if (alg < 0 || command[(short)(alg + 1)] != (byte)2
                    || (command[(short)(alg + 3)] != REF_EF_eOI_prijava_privKey
                        && command[(short)(alg + 3)] != REF_EF_eOI_podpis_privKey))
                return ISO7816.SW_WRONG_DATA;
            signAlgorithm = command[(short)(alg + 2)];
            signKeyReference = command[(short)(alg + 3)];
            if (pinlessView() && signKeyReference != REF_EF_eOI_Prijava_brez_PIN_a_privKey)
                return ISO7816.SW_WRONG_DATA;
            if (signAlgorithm != ECDSA_SHA1 && signAlgorithm != ECDSA_SHA256 && signAlgorithm != ECDSA_RAW)
                return ISO7816.SW_WRONG_DATA;
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == INS_SIGN && p1 == (byte)0x9E && p2 == (byte)0x9A) {
            if (!signingPinValidated())
                return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
            if (commandLength < 1 || commandLength > 128)
                return ISO7816.SW_WRONG_LENGTH;
            try {
                initSigningCrypto();
            } catch (CryptoException e) {
                return ISO7816.SW_FUNC_NOT_SUPPORTED;
            }
            try {
                if (signAlgorithm == ECDSA_SHA1) {
                    if (commandLength != (short)20)
                        return ISO7816.SW_WRONG_LENGTH;
                    signer = precomputedSigner();
                    signer.init(selectedSigningKey(), Signature.MODE_SIGN);
                    lastResponseLength = signer.signPreComputedHash(command, commandOffset, commandLength, response, responseOffset);
                } else if (signAlgorithm == ECDSA_SHA256) {
                    if (commandLength != (short)32)
                        return ISO7816.SW_WRONG_LENGTH;
                    signer = precomputedSigner();
                    signer.init(selectedSigningKey(), Signature.MODE_SIGN);
                    lastResponseLength = signer.signPreComputedHash(command, commandOffset, commandLength, response, responseOffset);
                } else {
                    if (commandLength != (short)48)
                        return ISO7816ext.SW_REFERENCE_DATA_INVALIDATED;
                    short digestLength = copyRawEcdsaDigest(command, commandOffset, commandLength);
                    signer = precomputedSigner();
                    signer.init(selectedSigningKey(), Signature.MODE_SIGN);
                    lastResponseLength = signer.signPreComputedHash(work, (short)1600, digestLength, response, responseOffset);
                }
            } catch (CryptoException e) {
                return ISO7816.SW_FUNC_NOT_SUPPORTED;
            }
            lastResponseLength = normalizeEcdsaSignature(response, responseOffset, lastResponseLength);
            consumeSignaturePin();
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == INS_GET_DATA && p1 == (byte)0x01 && p2 == (byte)0x14)
            return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        if (ins == INS_GET_DATA && p1 == (byte)0x01 && p2 == (byte)0x18) {
            response[responseOffset] = (byte)0x00;
            response[(short)(responseOffset + 1)] = (byte)0x03;
            response[(short)(responseOffset + 2)] = (byte)0x6F;
            response[(short)(responseOffset + 3)] = (byte)0xEF;
            lastResponseLength = 4;
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == (byte)0xDA && p1 == (byte)0x01 && p2 == (byte)0x19) {
            if (commandLength != (short)2 || command[commandOffset] != (byte)0x00)
                return ISO7816.SW_WRONG_DATA;
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == INS_GET_DATA && p1 == (byte)0x01 && p2 == (byte)0x1C) {
            writeAvailablePersistentMemory(response, responseOffset);
            lastResponseLength = 4;
            return ISO7816.SW_NO_ERROR;
        }
        if (ins == INS_GET_DATA && p1 == (byte)0x01 && p2 == (byte)0x16) {
            response[responseOffset] = (byte)0x03;
            response[(short)(responseOffset + 1)] = (byte)0x02;
            response[(short)(responseOffset + 2)] = (byte)0x00;
            response[(short)(responseOffset + 3)] = (byte)0x52;
            lastResponseLength = 4;
            return ISO7816.SW_NO_ERROR;
        }
        return ISO7816.SW_INS_NOT_SUPPORTED;
    }

    private short secureSelect(byte p1, byte p2, byte[] command, short offset, short length, byte[] response, short responseOffset) {
        if (p1 == (byte)0x0A)
            return checkPinReferenceSelection(p2, command, offset, length, true);
        /* OpenSC carries the application AID in key paths (AID :: 0021/0022).
         * Under secure messaging this arrives as SELECT by DF name with the
         * trailing EF identifier. Validate the AID and select that virtual EF. */
        if (p1 == (byte)0x04) {
            if (p2 != (byte)0x00 && p2 != (byte)0x0C)
                return ISO7816.SW_FILE_NOT_FOUND;
            short aidLength = selectApplicationAid(command, offset, length);
            if (aidLength == (short)0)
                return ISO7816.SW_FILE_NOT_FOUND;
            if (length == aidLength) {
                /* The eOI OpenSC driver reselects the application by name
                 * before using a virtual key reference. */
                selected = null;
                selectedFileSize = 0;
                return ISO7816.SW_NO_ERROR;
            }
            offset += aidLength;
            length = 2;
            p1 = (byte)0x00;
        }
        if (p1 == (byte)0x00) {
            if (length != 2 || (p2 != (byte)0x00 && p2 != (byte)0x0C))
                return ISO7816.SW_WRONG_LENGTH;
        } else if (p1 == (byte)0x02) {
            if (length != 2 || (p2 != (byte)0x00 && p2 != (byte)0x0C))
                return ISO7816.SW_WRONG_LENGTH;
        } else if (p1 == (byte)0x08 || p1 == (byte)0x09) {
            if (length < 2 || (length & 1) != 0 || (p2 != (byte)0x00 && p2 != (byte)0x0C))
                return ISO7816.SW_WRONG_LENGTH;
        } else
            return ISO7816.SW_FILE_NOT_FOUND;
        short fidOffset = (short)(offset + length - 2);
        short fid = (short)(((command[fidOffset] & 0xFF) << 8) | (command[(short)(fidOffset + 1)] & 0xFF));
        if (mrtdView && p1 == (byte)0x09 && p2 == (byte)0x00 && (fid == FID_EF_ODF || fid == FID_EF_TokenInfo))
            return ISO7816.SW_FILE_NOT_FOUND;
        if (fid == FID_MF || fid == FID_DF)
            selected = null;
        else {
            selected = pkcs15File(fid);
            if (selected == null)
                return ISO7816.SW_FILE_NOT_FOUND;
        }
        selectedFileSize = logicalFileSize(fid, selected == null ? (short)0 : (short)selected.length);
        if (p2 == (byte)0x00)
            lastResponseLength = writeFcp(response, responseOffset, fid, selectedFileSize, true, p1);
        return ISO7816.SW_NO_ERROR;
    }

    private short externalAuthenticateStatus() {
        return selected == null ? ISO7816.SW_COMMAND_NOT_ALLOWED : ISO7816ext.SW_AUTHENTICATION_METHOD_BLOCKED;
    }

    private byte[] pkcs15File(short fid) {
        if (fid == FID_EF_ODF)
            return pinlessView() ? P15DataPinless.ODF : P15Data.ODF;
        if (fid == FID_EF_SKDF)
            return pinlessView() ? P15DataPinlessFiles.SECRET_KEYS : P15DataFiles.SECRET_KEYS;
        if (fid == FID_EF_PuKDF)
            return pinlessView() ? P15DataPinlessFiles.PUBLIC_KEYS : P15DataFiles.PUBLIC_KEYS;
        if (fid == FID_EF_TokenInfo)
            return pinlessView() ? P15DataPinless.TOKEN_INFO : P15Data.TOKEN_INFO;
        if (fid == FID_EF_AODF)
            return pinlessView() ? P15DataPinlessFiles.AODF : P15DataFiles.AODF;
        if (fid == FID_EF_PrKDF)
            return pinlessView() ? P15DataPinlessFiles.PRKDF : P15DataFiles.PRKDF;
        if (fid == FID_EF_CDF)
            return pinlessView() ? P15DataPinlessFiles.CDF : P15DataFiles.CDF;
        if (fid == FID_EF_TCDF)
            return pinlessView() ? P15DataPinless.TRUSTED_CDF : P15Data.TRUSTED_CDF;
        if (fid == FID_EF_DODF)
            return pinlessView() ? P15DataPinlessFiles.DODF : P15DataFiles.DODF;
        if (fid == FID_EF_eOI_prijava_privKey || (!pinlessView() && fid == FID_EF_eOI_podpis_privKey) || fid == FID_NormPIN || fid == FID_PUK || (!pinlessView() && fid == FID_SignPIN) || fid == FID_SIGNING_KEY)
            return EMPTY_FILE;
        if (pinlessView()) {
            if (fid == FID_EF_eOI_prijava)
                return P15DataPinless.CERT_SIGN_AUTH;
            if (fid == FID_EF_eOI_podpis)
                return P15DataPinless.CERT_SIGN;
            if (fid == FID_EF_SI_TRUST_eID_Visoka_raven)
                return P15DataPinless.CERT_CA1;
            if (fid == FID_EF_PinInfo)
                return P15DataPinless.DATA_0;
            if (fid == FID_EF_cardapps)
                return P15DataPinless.DATA_1;
        } else {
            if (fid == FID_EF_eOI_prijava)
                return P15Data.CERT_SIGN_AUTH;
            if (fid == FID_EF_eOI_podpis)
                return P15Data.CERT_SIGN;
            if (fid == FID_EF_SI_TRUST_eID_Visoka_raven)
                return P15Data.CERT_CA1;
            if (fid == FID_EF_SI_TRUST_eID_Podpis)
                return P15Data.CERT_CA2;
            if (fid == FID_EF_SI_TRUST_eID_Root)
                return P15Data.CERT_CA3;
            if (fid == FID_EF_SI_TRUST_Root)
                return P15Data.CERT_ROOT;
            if (fid == FID_EF_PinInfo)
                return P15Data.DATA_0;
            if (fid == FID_EF_cardapps)
                return P15Data.DATA_1;
        }
        if (fid == FID_EF_DIR)
            return CardData.DIR;
        if (fid == FID_EF_CAN)
            return CardData.ENCRYPTED_CAN;
        if (fid == FID_EF_CardAccess)
            return EF_CardAccess;
        if (fid == FID_EF_C011)
            return EF_C011;
        if (fid == FID_EF_CCCC)
            return EF_CCCC;
        if (fid == FID_EF_eOI_podpis_pubKey)
            return pinlessView() ? EF_eOI_Prijava_brez_PIN_a_pubKey : EF_eOI_podpis_pubKey;
        if (fid == FID_EF_eOI_prijava_pubKey)
            return EF_eOI_prijava_pubKey;
        return null;
    }

    private boolean isContactInterface() {
        return (APDU.getProtocol() & APDU.PROTOCOL_MEDIA_MASK) == APDU.PROTOCOL_MEDIA_DEFAULT;
    }

    private short writeFcp(byte[] target, short offset, short fid, short fileSize, boolean secureMessaging, byte selectP1) {
        short p = offset;
        short fcpFid = selectP1 == (byte)0x08 ? (short)0x0000 : fid;
        if (fid == FID_MF) {
            target[p++] = (byte)0x6F;
            target[p++] = (byte)0x10;
            target[p++] = (byte)0x81;
            target[p++] = (byte)0x02;
            target[p++] = (byte)0x00;
            target[p++] = (byte)0x28;
            target[p++] = (byte)0x82;
            target[p++] = (byte)0x01;
            target[p++] = (byte)0x38;
            target[p++] = (byte)0x83;
            target[p++] = (byte)0x02;
            target[p++] = (byte)(fcpFid >> 8);
            target[p++] = (byte)fcpFid;
            target[p++] = (byte)0x86;
            target[p++] = (byte)0x03;
            target[p++] = (byte)0xFF;
            target[p++] = (byte)0xFF;
            target[p++] = (byte)0xFF;
            return (short)(p - offset);
        }
        target[p++] = (byte)0x6F;
        target[p++] = (byte)0x12;
        target[p++] = (byte)0x80;
        target[p++] = (byte)0x02;
        target[p++] = (byte)(fileSize >> 8);
        target[p++] = (byte)fileSize;
        target[p++] = (byte)0x82;
        target[p++] = (byte)0x03;
        target[p++] = (byte)0x01;
        target[p++] = (byte)0x00;
        target[p++] = (byte)0x00;
        target[p++] = (byte)0x83;
        target[p++] = (byte)0x02;
        target[p++] = (byte)(fcpFid >> 8);
        target[p++] = (byte)fcpFid;
        target[p++] = (byte)0x86;
        target[p++] = (byte)0x03;
        if (fid == FID_EF_DIR) {
            target[p++] = (byte)0x00;
            target[p++] = (byte)0x30;
            target[p++] = (byte)0xFF;
        } else if (fid == FID_EF_PinInfo) {
            /* The original eOI DC00 FCI advertises 0000FF here, even though
             * its file size in tag 80 is 0150. Preserve that byte-for-byte. */
            target[p++] = (byte)0x00;
            target[p++] = (byte)0x00;
            target[p++] = (byte)0xFF;
        } else {
            boolean hasLifecycleAttribute = secureMessaging && !pinlessView() && (fid == FID_EF_CAN || fid == FID_EF_eOI_podpis || fid == FID_EF_eOI_prijava);
            target[p++] = hasLifecycleAttribute ? (byte)0x10 : (byte)0x00;
            target[p++] = (byte)0xFF;
            target[p++] = (byte)0xFF;
        }
        return (short)(p - offset);
    }

    private void sendFcp(APDU apdu, short fid, short fileSize, byte selectP1) {
        short length = writeFcp(work, (short)0, fid, fileSize, false, selectP1);
        apdu.setOutgoing();
        apdu.setOutgoingLength(length);
        apdu.sendBytesLong(work, (short)0, length);
    }

    private short buildCommandMacInput(byte[] apdu, short cdataOffset, short dataEnd) {
        Util.arrayCopyNonAtomic(ssc, (short)0, work, (short)0, (short)16);
        work[16] = (byte)(apdu[ISO7816.OFFSET_CLA] | (byte)0x0C);
        work[17] = apdu[ISO7816.OFFSET_INS];
        work[18] = apdu[ISO7816.OFFSET_P1];
        work[19] = apdu[ISO7816.OFFSET_P2];
        work[20] = (byte)0x80;
        Util.arrayFillNonAtomic(work, (short)21, (short)11, (byte)0);
        short tlvLength = (short)(dataEnd - cdataOffset);
        if (tlvLength > 0)
            Util.arrayCopyNonAtomic(apdu, cdataOffset, work, (short)32, tlvLength);
        short total = (short)(32 + tlvLength);
        /* With no DO87/DO97, the four-byte command header is already padded
         * to a full block. OpenSC computes CMAC over SSC || padded-header
         * directly; adding another ISO 7816 padding block breaks empty
         * RESET RETRY COUNTER commands. */
        if (tlvLength == 0)
            return total;
        return addIsoPadding(work, (short)0, total);
    }

    private short addIsoPadding(byte[] b, short offset, short length) {
        short padded = (short)(((length / 16) + 1) * 16);
        b[(short)(offset + length)] = (byte)0x80;
        Util.arrayFillNonAtomic(b, (short)(offset + length + 1), (short)(padded - length - 1), (byte)0);
        return padded;
    }

    private short removeIsoPadding(byte[] b, short offset, short length) {
        short p = (short)(offset + length);
        while (p > offset && b[(short)(p - 1)] == 0)
            p--;
        if (p <= offset || b[(short)(p - 1)] != (byte)0x80)
            return (short)-1;
        return (short)(p - offset - 1);
    }

    private void incrementSsc() {
        for (short i = 15; i >= 0; i--) {
            ssc[i]++;
            if (ssc[i] != 0)
                break;
        }
    }

    private void makeSmIv(byte[] target, short targetOffset) {
        aesEcb.init(smSessionKey, Cipher.MODE_ENCRYPT);
        aesEcb.doFinal(ssc, (short)0, (short)16, target, targetOffset);
    }

    private short readBerLength(byte[] b, short offset, short end) {
        if (offset >= end)
            return (short)-1;
        short first = (short)(b[offset] & 0xFF);
        if (first < 0x80)
            return first;
        if (first == 0x81 && (short)(offset + 1) < end)
            return (short)(b[(short)(offset + 1)] & 0xFF);
        if (first == 0x82 && (short)(offset + 2) < end)
            return (short)(((b[(short)(offset + 1)] & 0xFF) << 8) | (b[(short)(offset + 2)] & 0xFF));
        return (short)-1;
    }

    private short berLengthBytes(byte first) {
        short v = (short)(first & 0xFF);
        return v < 0x80 ? (short)1 : (v == 0x81 ? (short)2 : (short)3);
    }

    private void wrapAndSendSecure(APDU apdu, byte[] response, short offset, short length, short status) {
        incrementSsc();
        short p = 0;
        if (length > 0) {
            /* Stage plaintext away from the ciphertext output. Some Java Card
             * providers do not support partially overlapping doFinal buffers;
             * overlap can yield an authenticated but undecryptable response. */
            Util.arrayCopyNonAtomic(response, offset, work, (short)300, length);
            short padded = addIsoPadding(work, (short)300, length);
            makeSmIv(work, (short)1500);
            aesCbc.init(smSessionKey, Cipher.MODE_ENCRYPT, work, (short)1500, (short)16);
            short encryptedLength = aesCbc.doFinal(work, (short)300, padded, work, (short)1200);
            work[p++] = (byte)0x87;
            p = writeBerLength(work, p, (short)(encryptedLength + 1));
            work[p++] = (byte)0x01;
            Util.arrayCopyNonAtomic(work, (short)1200, work, p, encryptedLength);
            p += encryptedLength;
        }
        work[p++] = (byte)0x99;
        work[p++] = (byte)0x02;
        work[p++] = (byte)(status >> 8);
        work[p++] = (byte)status;
        /* MAC staging must not overlap the serialized response at work[0..p).
         * The shared transient buffer is 1900 bytes; this leaves room for the
         * largest short response (SSC + response + padding) through byte 1871. */
        short macInputOffset = (short)1600;
        short macInputLength = (short)(16 + p);
        Util.arrayCopyNonAtomic(ssc, (short)0, work, macInputOffset, (short)16);
        Util.arrayCopyNonAtomic(work, (short)0, work, (short)(macInputOffset + 16), p);
        macInputLength = addIsoPadding(work, macInputOffset, macInputLength);
        aesCmac256(smMacKey, work, macInputOffset, macInputLength, work, (short)1500);
        work[p++] = (byte)0x8E;
        work[p++] = (byte)0x08;
        Util.arrayCopyNonAtomic(work, (short)1500, work, p, (short)8);
        p += 8;
        apdu.setOutgoing();
        apdu.setOutgoingLength(p);
        apdu.sendBytesLong(work, (short)0, p);
    }

    private short writeBerLength(byte[] b, short offset, short length) {
        if (length < 0x80) {
            b[offset] = (byte)length;
            return (short)(offset + 1);
        }
        if (length < 0x100) {
            b[offset] = (byte)0x81;
            b[(short)(offset + 1)] = (byte)length;
            return (short)(offset + 2);
        }
        b[offset] = (byte)0x82;
        b[(short)(offset + 1)] = (byte)(length >> 8);
        b[(short)(offset + 2)] = (byte)length;
        return (short)(offset + 3);
    }

    // GET DATA 01 16 returns the four-byte eOI application version.
    private void getData(APDU apdu, byte[] buffer) {
        if (buffer[ISO7816.OFFSET_P1] == (byte)0x01 && buffer[ISO7816.OFFSET_P2] == (byte)0x18) {
            work[0] = (byte)0x00;
            work[1] = (byte)0x03;
            work[2] = (byte)0x6F;
            work[3] = (byte)0xEF;
            apdu.setOutgoing();
            apdu.setOutgoingLength((short)4);
            apdu.sendBytesLong(work, (short)0, (short)4);
            return;
        }
        if (buffer[ISO7816.OFFSET_P1] == (byte)0x01 && buffer[ISO7816.OFFSET_P2] == (byte)0x14)
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        if (buffer[ISO7816.OFFSET_P1] == (byte)0x01 && buffer[ISO7816.OFFSET_P2] == (byte)0x1C) {
            writeAvailablePersistentMemory(work, (short)0);
            apdu.setOutgoing();
            apdu.setOutgoingLength((short)4);
            apdu.sendBytesLong(work, (short)0, (short)4);
            return;
        }
        // The real card protects this data object. Preserve its status word
        // rather than reporting incorrect P1/P2 for GET DATA DF30.
        if (buffer[ISO7816.OFFSET_P1] == (byte)0xDF && buffer[ISO7816.OFFSET_P2] == (byte)0x30)
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        if (buffer[ISO7816.OFFSET_P1] != (byte)0x01 || buffer[ISO7816.OFFSET_P2] != (byte)0x16)
            ISOException.throwIt(ISO7816.SW_INCORRECT_P1P2);
        work[0] = (byte)0x03;
        work[1] = (byte)0x02;
        work[2] = (byte)0x00;
        work[3] = (byte)0x52;
        apdu.setOutgoing();
        apdu.setOutgoingLength((short)4);
        apdu.sendBytesLong(work, (short)0, (short)4);
    }

    private void writeAvailablePersistentMemory(byte[] target, short offset) {
        JCSystem.getAvailableMemory(AVAILABLE_MEMORY, (short)0, JCSystem.MEMORY_TYPE_PERSISTENT);
        short high = AVAILABLE_MEMORY[0];
        short low = AVAILABLE_MEMORY[1];
        target[offset] = (byte)(high >> 8);
        target[(short)(offset + 1)] = (byte)high;
        target[(short)(offset + 2)] = (byte)(low >> 8);
        target[(short)(offset + 3)] = (byte)low;
    }

    /* Handles supported PUT DATA objects and the legacy E000 read control. */
    private void putData(APDU apdu, byte[] buffer) {
        if (buffer[ISO7816.OFFSET_CLA] == (byte)0x00 && buffer[ISO7816.OFFSET_P1] == (byte)0x01 && buffer[ISO7816.OFFSET_P2] == (byte)0x19) {
            short count = apdu.setIncomingAndReceive();
            short cdataOffset = apdu.getOffsetCdata();
            if (apdu.getIncomingLength() != (short)2 || count != (short)2 || buffer[cdataOffset] != (byte)0x00)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            return;
        }
        if (buffer[ISO7816.OFFSET_CLA] != (byte)0x80)
            ISOException.throwIt(ISO7816.SW_CLA_NOT_SUPPORTED);
        if (buffer[ISO7816.OFFSET_P1] != (byte)0x00 || buffer[ISO7816.OFFSET_P2] != (byte)0x01)
            ISOException.throwIt(ISO7816.SW_INCORRECT_P1P2);
        short count = apdu.setIncomingAndReceive();
        if (apdu.getIncomingLength() != (short)1 || count != (short)1)
            ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
        byte enabled = buffer[apdu.getOffsetCdata()];
        if (enabled != (byte)0x00 && enabled != (byte)0x01)
            ISOException.throwIt(ISO7816.SW_WRONG_DATA);
        /* Accepted for compatibility; E000 reads are no longer gated. */
    }

    private void getChallenge(APDU apdu, byte[] buffer) {
        if (buffer[ISO7816.OFFSET_P1] != 0 || buffer[ISO7816.OFFSET_P2] != 0)
            ISOException.throwIt(ISO7816.SW_INCORRECT_P1P2);
        short requested = apdu.setOutgoing();
        /* In a short Case 2 APDU Le=00 denotes 256 bytes. */
        if (requested == 0)
            requested = (short)256;
        if (random == null)
            random = RandomData.getInstance(RandomData.ALG_SECURE_RANDOM);
        random.generateData(work, (short)0, requested);
        apdu.setOutgoingLength(requested);
        apdu.sendBytesLong(work, (short)0, requested);
    }

    private void verifyPin(APDU apdu, byte[] buffer) {
        byte reference = buffer[ISO7816.OFFSET_P2];
        /* jCardSim requires setIncomingAndReceive() before querying incoming
         * length; its case-1 command returns zero bytes received. */
        short count = apdu.setIncomingAndReceive();
        if (buffer[ISO7816.OFFSET_P1] == (byte)0x00 && count == (short)0)
            ISOException.throwIt(pinRetryStatus(reference));
        ISOException.throwIt(verifyPinValue(reference, buffer, apdu.getOffsetCdata(), count));
    }

    private short pinRetryStatus(byte reference) {
        if (pinlessView() && reference != REF_NormPIN && reference != REF_PUK)
            return ISO7816.SW_INCORRECT_P1P2;
        if (reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK)
            return ISO7816.SW_INCORRECT_P1P2;
        if (pinlessInstance || mrtdInstance) {
            try {
                pinService = null;
                ensurePinService();
                if (pinService != null)
                    return pinService.retryStatus(reference);
            } catch (RuntimeException e) {
                /* Fall back to the local PIN copy on runtimes without sharing. */
            }
            OwnerPIN local = reference == REF_SignPIN ? signaturePin : (reference == REF_PUK ? puk : pin);
            if (local == null)
                return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
            return ISO7816ext._SW_VERIFICATION_FAILED(local.getTriesRemaining());
        }
        OwnerPIN target = reference == REF_SignPIN ? signaturePin : (reference == REF_PUK ? puk : pin);
        if (target == null)
            return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        return ISO7816ext._SW_VERIFICATION_FAILED(target.getTriesRemaining());
    }

    private short verifyPinValue(byte reference, byte[] data, short offset, short length) {
        if (pinlessView() && reference != REF_NormPIN && reference != REF_PUK)
            return ISO7816.SW_INCORRECT_P1P2;
        if (pinlessInstance) {
            /* AID30 owns the PINs; reference 02 arrives only in the AID30 view. */
            if (reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK)
                return ISO7816.SW_INCORRECT_P1P2;
            short result = callSharedVerify(reference, data, offset, length);
            setPinAuthenticated(reference, result == ISO7816.SW_NO_ERROR);
            return result;
        }
        if (mrtdInstance) {
            /* The eMRTD and signing AIDs belong to the same physical eOI PIN
             * service. Verify against the signing instance so changed PINs
             * and retry counters are shared across both applications. */
            /* Refresh the shareable handle for each VERIFY so the owner can
             * recognize this as an MRTD-originated authentication. */
            pinService = null;
            return callSharedVerify(reference, data, offset, length);
        }
        return verifyOwnedPin(reference, data, offset, length);
    }

    private short verifyOwnedPin(byte reference, byte[] data, short offset, short length) {
        if (reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK)
            return ISO7816.SW_INCORRECT_P1P2;
        short expected = reference == REF_PUK ? PUK_LENGTH : PIN_LENGTH;
        if (length != expected)
            return ISO7816.SW_WRONG_LENGTH;
        OwnerPIN target = reference == REF_SignPIN ? signaturePin : (reference == REF_PUK ? puk : pin);
        if (!target.check(data, offset, (byte)expected)) {
            setPinAuthenticated(reference, false);
            return ISO7816ext._SW_VERIFICATION_FAILED(target.getTriesRemaining());
        }
        setPinAuthenticated(reference, true);
        return ISO7816.SW_NO_ERROR;
    }

    private void setPinAuthenticated(byte reference, boolean value) {
        if (sharedPinAuthentication == null)
            initPinObjects();
        if (reference == REF_SignPIN)
            sharedPinAuthentication[0] = value;
        else if (reference == REF_NormPIN)
            sharedPinAuthentication[1] = value;
        else if (reference == REF_PUK)
            sharedPinAuthentication[2] = value;
    }

    private boolean pinAuthenticated(byte reference) {
        if (sharedPinAuthentication == null)
            initPinObjects();
        if (reference == REF_SignPIN)
            return sharedPinAuthentication[0];
        if (reference == REF_NormPIN)
            return sharedPinAuthentication[1];
        if (reference == REF_PUK)
            return sharedPinAuthentication[2];
        return false;
    }

    public short verify(byte reference, short firstThree, short middleThree, short lastFour, short length) {
        if (pinlessInstance || (reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK))
            return ISO7816.SW_INCORRECT_P1P2;
        if (length != (reference == REF_PUK ? PUK_LENGTH : PIN_LENGTH))
            return ISO7816.SW_WRONG_LENGTH;
        decodePinDigits(firstThree, middleThree, lastFour, length);
        return verifyOwnedPin(reference, pinScratch, (short)0, length);
    }

    public short change(byte p1, byte p2, short firstThree, short middleThree, short lastFour, short length) {
        byte reference = (byte)(p2 & 0x7F);
        if (pinlessInstance || (reference != REF_NormPIN && reference != REF_SignPIN))
            return ISO7816.SW_INCORRECT_P1P2;
        /* This shareable entry point is only exposed to AID31, which verifies
         * the old PIN before asking the AID30 instance to store the new one. */
        if (p1 == (byte)0x01 && length == PIN_LENGTH) {
            decodePinDigits(firstThree, middleThree, lastFour, length);
            userPin(reference).update(pinScratch, (short)0, PIN_LENGTH);
            setPinAuthenticated(reference, false);
            return ISO7816.SW_NO_ERROR;
        }
        return ISO7816.SW_INCORRECT_P1P2;
    }

    public short unblock(byte p1, byte p2, short length) {
        if (pinlessInstance || ((p2 & 0x7F) != REF_NormPIN && (p2 & 0x7F) != REF_SignPIN))
            return ISO7816.SW_INCORRECT_P1P2;
        return unblockOwnedPin(p1, p2, length);
    }

    public short retryStatus(byte reference) {
        if (pinlessInstance || (reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK))
            return ISO7816.SW_INCORRECT_P1P2;
        OwnerPIN target = reference == REF_SignPIN ? signaturePin : (reference == REF_PUK ? puk : pin);
        if (target == null)
            return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        return ISO7816ext._SW_VERIFICATION_FAILED(target.getTriesRemaining());
    }

    public void clearClientSession() {
        /* PIN validation is card-wide and survives AID changes. */
    }

    private OwnerPIN userPin(byte reference) {
        if (reference == REF_SignPIN)
            return signaturePin;
        if (reference == REF_NormPIN)
            return pin;
        return null;
    }

    private short changePin(byte p1, byte p2, byte[] data, short offset, short length) {
        byte reference = (byte)(p2 & 0x7F);
        if (pinlessView() && reference != REF_NormPIN)
            return ISO7816.SW_INCORRECT_P1P2;
        if (pinlessInstance) {
            if (reference != REF_NormPIN && reference != REF_SignPIN)
                return ISO7816.SW_INCORRECT_P1P2;
            if (p1 == (byte)0x01 && !(reference == REF_SignPIN ? pinAuthenticated(REF_SignPIN) : pinAuthenticated(REF_NormPIN)))
                return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
            return callSharedChange(p1, p2, data, offset, length);
        }
        OwnerPIN target = userPin(reference);
        if (target == null || (p2 != reference && p2 != (byte)(reference | 0x80)))
            return ISO7816.SW_INCORRECT_P1P2;

        if (p1 == (byte)0x01) {
            if (length != PIN_LENGTH)
                return ISO7816.SW_WRONG_LENGTH;
            boolean authenticated = pinAuthenticated(reference);
            if (!authenticated && pinUnblockAuthorized != reference)
                return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
            target.update(data, offset, PIN_LENGTH);
            setPinAuthenticated(reference, false);
            pinUnblockAuthorized = (byte)0;
            return ISO7816.SW_NO_ERROR;
        }

        if (p1 == (byte)0x00) {
            if (length != (short)(PIN_LENGTH * 2))
                return ISO7816.SW_WRONG_LENGTH;
            if (!target.check(data, offset, PIN_LENGTH))
                return ISO7816ext._SW_VERIFICATION_FAILED(target.getTriesRemaining());
            target.update(data, (short)(offset + PIN_LENGTH), PIN_LENGTH);
            setPinAuthenticated(reference, false);
            pinUnblockAuthorized = (byte)0;
            return ISO7816.SW_NO_ERROR;
        }
        return ISO7816.SW_INCORRECT_P1P2;
    }

    private short unblockPin(byte p1, byte p2, short length) {
        byte reference = (byte)(p2 & 0x7F);
        if (pinlessView() && reference != REF_NormPIN)
            return ISO7816.SW_INCORRECT_P1P2;
        if (pinlessInstance) {
            if (reference != REF_NormPIN && reference != REF_SignPIN)
                return ISO7816.SW_INCORRECT_P1P2;
            return callSharedUnblock(p1, p2, length);
        }
        return unblockOwnedPin(p1, p2, length);
    }

    private short unblockOwnedPin(byte p1, byte p2, short length) {
        byte reference = (byte)(p2 & 0x7F);
        OwnerPIN target = userPin(reference);
        if (target == null || p1 != (byte)0x03 || p2 != (byte)(reference | 0x80))
            return ISO7816.SW_INCORRECT_P1P2;
        if (length != 0)
            return ISO7816.SW_WRONG_LENGTH;
        if (!pinAuthenticated(REF_PUK))
            return ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        target.resetAndUnblock();
        setPinAuthenticated(REF_PUK, false);
        setPinAuthenticated(REF_NormPIN, false);
        pinUnblockAuthorized = reference;
        return ISO7816.SW_NO_ERROR;
    }

    private void handleMse(APDU apdu, byte[] buffer) {
        short count = apdu.setIncomingAndReceive();
        short cdataOffset = apdu.getOffsetCdata();
        byte p1 = buffer[ISO7816.OFFSET_P1];
        byte p2 = buffer[ISO7816.OFFSET_P2];
        if (p1 == (byte)0xC1 && p2 == (byte)0xA4) {
            short oid = findTlv(buffer, cdataOffset, count, (byte)0x80);
            short ref = findTlv(buffer, cdataOffset, count, (byte)0x83);
            if (oid < 0 || ref < 0 || buffer[(short)(oid + 1)] != (byte)10
                    || Util.arrayCompare(buffer, (short)(oid + 2), EF_CardAccess, (short)6, (short)10) != 0
                    || buffer[(short)(ref + 1)] != (byte)1) {
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }
            paceSecretRef = buffer[(short)(ref + 2)];
            if (paceSecretRef < (byte)0x02 || paceSecretRef > (byte)0x04)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            try {
                initPaceCrypto();
            } catch (CryptoException e) {
                ISOException.throwIt(ISO7816.SW_FUNC_NOT_SUPPORTED);
            }
            resetSecureState();
            paceStage = (byte)0;
            ISOException.throwIt(ISO7816.SW_NO_ERROR);
        }
        if (p1 == (byte)0x81 && p2 == (byte)0xB6) {
            short alg = findTlv(buffer, cdataOffset, count, (byte)0x91);
            if (alg < 0 || buffer[(short)(alg + 1)] != (byte)2
                    || (buffer[(short)(alg + 3)] != REF_EF_eOI_prijava_privKey
                        && buffer[(short)(alg + 3)] != REF_EF_eOI_podpis_privKey)) {
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }
            signAlgorithm = buffer[(short)(alg + 2)];
            signKeyReference = buffer[(short)(alg + 3)];
            if (pinlessView() && signKeyReference != REF_EF_eOI_Prijava_brez_PIN_a_privKey)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            if (signAlgorithm != ECDSA_SHA1 && signAlgorithm != ECDSA_SHA256 && signAlgorithm != ECDSA_RAW)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            ISOException.throwIt(ISO7816.SW_NO_ERROR);
        }
        ISOException.throwIt(ISO7816.SW_INCORRECT_P1P2);
    }

    private static short findTlv(byte[] b, short offset, short length, byte wanted) {
        short end = (short)(offset + length);
        short p = offset;
        while (p < end) {
            short tagOffset = p;
            byte tag = b[p++];
            if (p >= end)
                return (short)-1;
            short n = (short)(b[p++] & 0xFF);
            if (n > 127 || (short)(p + n) > end)
                return (short)-1;
            if (tag == wanted)
                return tagOffset;
            p += n;
        }
        return (short)-1;
    }

    private void handleGeneralAuthenticate(APDU apdu, byte[] buffer) {
        short count = apdu.setIncomingAndReceive();
        if (buffer[ISO7816.OFFSET_P1] != 0 || buffer[ISO7816.OFFSET_P2] != 0)
            ISOException.throwIt(ISO7816.SW_INCORRECT_P1P2);
        if (paceSecretRef < 2 || paceSecretRef > 4)
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        paceGeneralAuthenticate(apdu, buffer, count);
    }

    private void paceGeneralAuthenticate(APDU apdu, byte[] buffer, short count) {
        short outer = apdu.getOffsetCdata();
        if (count < 2 || buffer[outer] != (byte)0x7C || (short)(buffer[(short)(outer + 1)] & 0xFF) != (short)(count - 2))
            ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
        short inner = (short)(outer + 2);
        short innerLength = (short)(count - 2);
        if (paceStage == 0) {
            if (innerLength != 0)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            generateEncryptedNonce();
            paceStage = 1;
            sendGaResponse(apdu, (byte)0x80, work, (short)800, (short)16);
            return;
        }
        if (paceStage == 1) {
            short field = findTlv(buffer, inner, innerLength, (byte)0x81);
            if (field < 0 || buffer[(short)(field + 1)] != (byte)PACE_POINT_LENGTH)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            Util.arrayCopyNonAtomic(buffer, (short)(field + 2), terminalMappingPublic, (short)0, PACE_POINT_LENGTH);
            performMapping();
            paceStage = 2;
            sendGaResponse(apdu, (byte)0x82, mappingPublic, (short)0, PACE_POINT_LENGTH);
            return;
        }
        if (paceStage == 2) {
            short field = findTlv(buffer, inner, innerLength, (byte)0x83);
            if (field < 0 || buffer[(short)(field + 1)] != (byte)PACE_POINT_LENGTH)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            Util.arrayCopyNonAtomic(buffer, (short)(field + 2), terminalEphemeralPublic, (short)0, PACE_POINT_LENGTH);
            performEphemeralAgreement();
            calculatePaceKeys();
            paceStage = 3;
            sendGaResponse(apdu, (byte)0x84, cardEphemeralPublic, (short)0, PACE_POINT_LENGTH);
            return;
        }
        if (paceStage == 3) {
            short field = findTlv(buffer, inner, innerLength, (byte)0x85);
            if (field < 0 || buffer[(short)(field + 1)] != (byte)8)
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            /* The terminal authenticates the card's ephemeral public key. */
            makePaceToken(cardEphemeralPublic, (short)0, work);
            if (Util.arrayCompare(work, (short)0, buffer, (short)(field + 2), (short)8) != 0) {
                resetSecureState();
                paceStage = 0;
                ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
            }
            /* The card's response token covers the terminal's public key. */
            makePaceToken(terminalEphemeralPublic, (short)0, work);
            secureSession = true;
            paceStage = 4;
            Util.arrayFillNonAtomic(ssc, (short)0, (short)ssc.length, (byte)0);
            sendGaResponse(apdu, (byte)0x86, work, (short)0, (short)8);
            return;
        }
        ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
    }

    private void generateEncryptedNonce() {
        derivePaceCan();
        short secretLength = (short)6;
        Util.arrayCopyNonAtomic(paceCan, (short)0, work, (short)0, secretLength);
        work[secretLength] = (byte)0;
        work[(short)(secretLength + 1)] = (byte)0;
        work[(short)(secretLength + 2)] = (byte)0;
        work[(short)(secretLength + 3)] = (byte)3;
        sha256.doFinal(work, (short)0, (short)(secretLength + 4), work, (short)800);
        paceKey.setKey(work, (short)800);
        random.generateData(paceNonce, (short)0, (short)paceNonce.length);
        Util.arrayFillNonAtomic(work, (short)900, (short)16, (byte)0);
        aesCbc.init(paceKey, Cipher.MODE_ENCRYPT, work, (short)900, (short)16);
        aesCbc.doFinal(paceNonce, (short)0, (short)16, work, (short)800);
    }

    /* OpenSC obtains the contact-interface CAN by decrypting EF.E000. Keep
     * that path consistent: PACE must use the same CAN represented by the
     * file, while the Norm PIN remains an independent synthetic PIN. */
    private void derivePaceCan() {
        short t0 = (short)1200;
        short t1 = (short)1216;
        short t2 = (short)1232;
        short key1 = (short)1248;
        short key2 = (short)1264;
        short input = (short)1280;
        short result = (short)1296;
        short zero = (short)1312;
        Util.arrayFillNonAtomic(work, zero, (short)16, (byte)0);
        paceKey.setKey(PACE_CAN_MAGIC_KEY, (short)0);
        aesEcb.init(paceKey, Cipher.MODE_ENCRYPT);
        aesEcb.doFinal(work, zero, (short)16, work, t0);
        rotateCanBlock(work, t0, t1);
        rotateCanBlock(work, t1, t0);

        for (byte round = 1; round <= 2; round++) {
            Util.arrayFillNonAtomic(work, input, (short)16, (byte)0);
            work[(short)(input + 11)] = (byte)4;
            work[(short)(input + 13)] = (byte)1;
            work[(short)(input + 15)] = round;
            aesEcb.init(paceKey, Cipher.MODE_ENCRYPT);
            aesEcb.doFinal(work, input, (short)16, work, t2);

            Util.arrayFillNonAtomic(work, t1, (short)16, (byte)0);
            Util.arrayCopyNonAtomic(CardData.ENCRYPTED_CAN, (short)16, work, t1, (short)8);
            work[(short)(t1 + 8)] = (byte)0x80;
            for (short i = 0; i < 16; i++) {
                work[(short)(t0 + i)] ^= (byte)(work[(short)(t1 + i)] ^ work[(short)(t2 + i)]);
            }
            aesEcb.init(paceKey, Cipher.MODE_ENCRYPT);
            aesEcb.doFinal(work, t0, (short)16, work, round == (byte)1 ? key1 : key2);
            /* The second derivation uses the same fixed input construction. */
            Util.arrayFillNonAtomic(work, t0, (short)16, (byte)0);
            aesEcb.init(paceKey, Cipher.MODE_ENCRYPT);
            aesEcb.doFinal(work, zero, (short)16, work, t0);
            rotateCanBlock(work, t0, t1);
            rotateCanBlock(work, t1, t0);
        }

        Util.arrayCopyNonAtomic(work, key1, work, input, (short)16);
        Util.arrayCopyNonAtomic(work, key2, work, (short)(input + 16), (short)16);
        paceKey.setKey(work, input);
        aesEcb.init(paceKey, Cipher.MODE_DECRYPT);
        aesEcb.doFinal(CardData.ENCRYPTED_CAN, (short)0, (short)16, work, result);
        Util.arrayCopyNonAtomic(work, result, paceCan, (short)0, (short)16);
    }

    private static void rotateCanBlock(byte[] data, short from, short to) {
        byte carry = (byte)(data[from] & (byte)0x80);
        for (short i = 15; i >= 0; i--) {
            byte oldCarry = carry;
            carry = (byte)(data[(short)(from + i)] & (byte)0x80);
            byte value = (byte)((data[(short)(from + i)] << 1) | (oldCarry != 0 ? 1 : 0));
            if (i == 15 && oldCarry != 0)
                value = (byte)((value ^ (byte)0x87) | 1);
            data[(short)(to + i)] = value;
        }
    }

    private void generatePair(KeyPair pair, byte[] generator) {
        setCurve((ECKey)pair.getPrivate(), generator);
        setCurve((ECKey)pair.getPublic(), generator);
        pair.genKeyPair();
    }

    private void performMapping() {
        short n = (short)0;
        try {
            setPaceCurve((ECKey)mappingPair.getPrivate());
            setPaceCurve((ECKey)mappingPair.getPublic());
            mappingPair.genKeyPair();
        } catch (CryptoException e) {
            ISOException.throwIt(ISO7816ext._SW_UNKNOWN((byte)0x10));
        }
        n = ((ECPublicKey)mappingPair.getPublic()).getW(mappingPublic, (short)0);
        if (n != PACE_POINT_LENGTH)
            ISOException.throwIt(ISO7816ext._SW_UNKNOWN((byte)0x11));
        try {
            ecdhXY.init((ECPrivateKey)mappingPair.getPrivate());
            n = ecdhXY.generateSecret(terminalMappingPublic, (short)0, PACE_POINT_LENGTH, work, (short)0);
        } catch (CryptoException e) {
            ISOException.throwIt(ISO7816ext._SW_UNKNOWN((byte)0x12));
        }
        if (n != PACE_POINT_LENGTH)
            ISOException.throwIt(ISO7816ext._SW_UNKNOWN((byte)0x13));

        try {
            setPaceCurve((ECKey)nonceScalar);
            nonceScalar.setS(paceNonce, (short)0, (short)paceNonce.length);
            paceMapping.init(nonceScalar);
            n = paceMapping.generateSecret(work, (short)0, PACE_POINT_LENGTH, mappedGenerator, (short)0);
        } catch (CryptoException e) {
            ISOException.throwIt(ISO7816ext._SW_UNKNOWN((byte)0x14));
        }
        if (n != PACE_POINT_LENGTH)
            ISOException.throwIt(ISO7816ext._SW_UNKNOWN((byte)0x15));
    }

    private void performEphemeralAgreement() {
        setPaceCurve((ECKey)ephemeralPair.getPrivate());
        setPaceCurve((ECKey)ephemeralPair.getPublic());
        ((ECKey)ephemeralPair.getPrivate()).setG(mappedGenerator, (short)0, PACE_POINT_LENGTH);
        ((ECKey)ephemeralPair.getPublic()).setG(mappedGenerator, (short)0, PACE_POINT_LENGTH);
        ephemeralPair.genKeyPair();
        short n = ((ECPublicKey)ephemeralPair.getPublic()).getW(cardEphemeralPublic, (short)0);
        if (n != PACE_POINT_LENGTH)
            ISOException.throwIt(ISO7816.SW_UNKNOWN);
        ecdh.init((ECPrivateKey)ephemeralPair.getPrivate());
        n = ecdh.generateSecret(terminalEphemeralPublic, (short)0, PACE_POINT_LENGTH, work, (short)700);
        if (n != PACE_SECRET_LENGTH)
            ISOException.throwIt(ISO7816.SW_UNKNOWN);
    }

    private void calculatePaceKeys() {
        for (short i = 0; i < 2; i++) {
            Util.arrayCopyNonAtomic(work, (short)700, work, (short)0, PACE_SECRET_LENGTH);
            work[PACE_SECRET_LENGTH] = (byte)0;
            work[(short)(PACE_SECRET_LENGTH + 1)] = (byte)0;
            work[(short)(PACE_SECRET_LENGTH + 2)] = (byte)0;
            work[(short)(PACE_SECRET_LENGTH + 3)] = (byte)(i + 1);
            sha256.doFinal(work, (short)0, (short)(PACE_SECRET_LENGTH + 4), work, (short)800);
            if (i == 0)
                smSessionKey.setKey(work, (short)800);
            else
                smMacKey.setKey(work, (short)800);
        }
    }

    private void makePaceToken(byte[] publicKey, short offset, byte[] output) {
        short p = 0;
        work[p++] = (byte)0x7F;
        work[p++] = (byte)0x49;
        work[p++] = (byte)0x00; /* filled with the encoded content length below */
        /* OpenPACE's CVC_PUBKEY encoding carries the selected PACE protocol OID. */
        work[p++] = (byte)0x06;
        work[p++] = (byte)0x0A;
        Util.arrayCopyNonAtomic(EF_CardAccess, (short)6, work, p, (short)10);
        p += 10;
        work[p++] = (byte)0x86;
        work[p++] = (byte)PACE_POINT_LENGTH;
        Util.arrayCopyNonAtomic(publicKey, offset, work, p, PACE_POINT_LENGTH);
        p += PACE_POINT_LENGTH;
        work[2] = (byte)(p - 3); /* 06/OID + 86/public point */
        aesCmac256(smMacKey, work, (short)0, p, output, (short)0);
    }

    private void aesCmac256(AESKey key, byte[] data, short offset, short length, byte[] output, short outputOffset) {
        short state = (short)1000;
        short l = (short)1016;
        short k1 = (short)1032;
        short k2 = (short)1048;
        short block = (short)1064;
        short zero = (short)1080;
        Util.arrayFillNonAtomic(work, state, (short)16, (byte)0);
        Util.arrayFillNonAtomic(work, zero, (short)16, (byte)0);
        aesEcb.init(key, Cipher.MODE_ENCRYPT);
        aesEcb.doFinal(work, zero, (short)16, work, l);
        shiftSubkey(work, l, k1);
        shiftSubkey(work, k1, k2);
        short roundedLength = (short)(length + 15);
        short blocks = (short)(roundedLength / 16);
        if (blocks == 0)
            blocks = 1;
        boolean complete = length > 0 && (length & 15) == 0;
        for (short i = 0; i < (short)(blocks - 1); i++) {
            for (short j = 0; j < 16; j++)
                work[(short)(block + j)] = (byte)(work[(short)(state + j)] ^ data[(short)(offset + i * 16 + j)]);
            aesEcb.init(key, Cipher.MODE_ENCRYPT);
            aesEcb.doFinal(work, block, (short)16, work, state);
        }
        short lastLength = (short)(length - (blocks - 1) * 16);
        Util.arrayFillNonAtomic(work, block, (short)16, (byte)0);
        if (lastLength > 0)
            Util.arrayCopyNonAtomic(data, (short)(offset + (blocks - 1) * 16), work, block, lastLength);
        if (complete) {
            for (short j = 0; j < 16; j++)
                work[(short)(block + j)] ^= work[(short)(k1 + j)];
        } else {
            work[(short)(block + lastLength)] = (byte)0x80;
            for (short j = 0; j < 16; j++)
                work[(short)(block + j)] ^= work[(short)(k2 + j)];
        }
        for (short j = 0; j < 16; j++)
            work[(short)(block + j)] ^= work[(short)(state + j)];
        aesEcb.init(key, Cipher.MODE_ENCRYPT);
        aesEcb.doFinal(work, block, (short)16, output, outputOffset);
    }

    private void shiftSubkey(byte[] b, short source, short target) {
        byte carry = 0;
        for (short i = 15; i >= 0; i--) {
            byte value = b[(short)(source + i)];
            b[(short)(target + i)] = (byte)((value << 1) | carry);
            carry = (byte)((value >>> 7) & 1);
        }
        if (carry != 0)
            b[(short)(target + 15)] ^= (byte)0x87;
    }

    private void sendGaResponse(APDU apdu, byte tag, byte[] value, short offset, short length) {
        work[700] = (byte)0x7C;
        work[701] = (byte)(length + 2);
        work[702] = tag;
        work[703] = (byte)length;
        Util.arrayCopyNonAtomic(value, offset, work, (short)704, length);
        short total = (short)(length + 4);
        apdu.setOutgoing();
        apdu.setOutgoingLength(total);
        apdu.sendBytesLong(work, (short)700, total);
    }

    private void computeDigitalSignature(APDU apdu, byte[] buffer) {
        short count = apdu.setIncomingAndReceive();
        short cdataOffset = apdu.getOffsetCdata();
        if (!signingPinValidated())
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        if (count < 1 || count > 128)
            ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
        try {
            initSigningCrypto();
        } catch (CryptoException e) {
            ISOException.throwIt(ISO7816.SW_FUNC_NOT_SUPPORTED);
        }
        short sigLength;
        try {
            if (signAlgorithm == ECDSA_SHA1) {
                if (count != (short)20)
                    ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
                signer = precomputedSigner();
                signer.init(selectedSigningKey(), Signature.MODE_SIGN);
                sigLength = signer.signPreComputedHash(buffer, cdataOffset, count, work, (short)0);
            } else if (signAlgorithm == ECDSA_SHA256) {
                if (count != (short)32)
                    ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
                signer = precomputedSigner();
                signer.init(selectedSigningKey(), Signature.MODE_SIGN);
                sigLength = signer.signPreComputedHash(buffer, cdataOffset, count, work, (short)0);
            } else {
                if (count != (short)48)
                    ISOException.throwIt(ISO7816ext.SW_REFERENCE_DATA_INVALIDATED);
                short digestLength = copyRawEcdsaDigest(buffer, cdataOffset, count);
                signer = precomputedSigner();
                signer.init(selectedSigningKey(), Signature.MODE_SIGN);
                sigLength = signer.signPreComputedHash(work, (short)1600, digestLength, work, (short)0);
            }
        } catch (CryptoException e) {
            ISOException.throwIt(ISO7816.SW_FUNC_NOT_SUPPORTED);
            return;
        }
        sigLength = normalizeEcdsaSignature(work, (short)0, sigLength);
        apdu.setOutgoing();
        apdu.setOutgoingLength(sigLength);
        apdu.sendBytesLong(work, (short)0, sigLength);
        consumeSignaturePin();
    }

    private boolean signingPinValidated() {
        if (pinlessView())
            return signKeyReference == REF_EF_eOI_Prijava_brez_PIN_a_privKey;
        if (signKeyReference == REF_EF_eOI_prijava_privKey)
            return pinAuthenticated(REF_NormPIN);
        if (signKeyReference == REF_EF_eOI_podpis_privKey)
            return pinAuthenticated(REF_SignPIN);
        return false;
    }

    private void consumeSignaturePin() {
        if (!pinlessView() && signKeyReference == REF_EF_eOI_podpis_privKey)
            setPinAuthenticated(REF_SignPIN, false);
    }

    private ECPrivateKey selectedSigningKey() {
        ECPrivateKey key;
        byte[] scalar;
        if (pinlessView()) {
            key = pinlessKey;
            scalar = PinlessKeyData.SCALAR;
        } else if (signKeyReference == REF_EF_eOI_podpis_privKey) {
            key = signatureKey;
            scalar = SigningKey2Data.SCALAR;
        } else {
            key = signingKey;
            scalar = SigningKeyData.SCALAR;
        }
        /* J2R may invalidate the EC private-key object after a precomputed
         * ECDSA operation. Recreate it before the next operation if needed. */
        if (key == null || !key.isInitialized()) {
            key = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PRIVATE, KeyBuilder.LENGTH_EC_FP_384, false);
            setCurve((ECKey)key, CurveData.G);
            key.setS(scalar, (short)0, (short)scalar.length);
            if (pinlessView())
                pinlessKey = key;
            else if (signKeyReference == REF_EF_eOI_podpis_privKey)
                signatureKey = key;
            else
                signingKey = key;
        }
        return key;
    }

    private short normalizeEcdsaSignature(byte[] signature, short offset, short length) {
        if (length == (short)96)
            return length;
        return derEcdsaToRaw(signature, offset, length);
    }

    private short logicalFileSize(short fid, short storedLength) {
        if (fid == FID_EF_DIR)
            return (short)0x0200;
        if (fid == FID_EF_CAN)
            return (short)0x0018;
        // The files/new arrays are full binary images, including their original
        // allocation size and padding, for both application instances.
        return storedLength;
    }

    private void selectFile(APDU apdu, byte[] buffer) {
        byte p1 = buffer[ISO7816.OFFSET_P1];
        byte p2 = buffer[ISO7816.OFFSET_P2];
        short count = apdu.setIncomingAndReceive();
        short fidOffset = apdu.getOffsetCdata();
        if (p1 == (byte)0x0A)
            ISOException.throwIt(checkPinReferenceSelection(p2, buffer, fidOffset, count, false));
        if (p1 == (byte)0x04) {
            if (p2 != (byte)0x00 && p2 != (byte)0x0C)
                ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
            short aidLength = selectApplicationAid(buffer, fidOffset, count);
            if (aidLength == (short)0)
                ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
            if (count == aidLength) {
                selected = null;
                selectedFileSize = 0;
                ISOException.throwIt(ISO7816.SW_NO_ERROR);
            }
            fidOffset += aidLength;
            count = 2;
            p1 = (byte)0x00;
        }
        if (p1 == (byte)0x00) {
            if (count != 2 || (p2 != (byte)0x00 && p2 != (byte)0x0C))
                ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
        } else if (p1 == (byte)0x02) {
            if (count != 2 || (p2 != (byte)0x00 && p2 != (byte)0x0C))
                ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
        } else if (p1 == (byte)0x08 || p1 == (byte)0x09) {
            if (count < 2 || (count & 1) != 0 || (p2 != (byte)0x00 && p2 != (byte)0x0C))
                ISOException.throwIt(ISO7816.SW_WRONG_LENGTH);
        } else
            ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
        fidOffset = (short)(fidOffset + count - 2);
        short fid = (short)(((buffer[fidOffset] & 0xFF) << 8) | (buffer[(short)(fidOffset + 1)] & 0xFF));
        if (mrtdView && p1 == (byte)0x09 && p2 == (byte)0x00 && (fid == FID_EF_ODF || fid == FID_EF_TokenInfo))
            ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
        if (fid == FID_MF || fid == FID_DF)
            selected = null;
        else {
            selected = pkcs15File(fid);
            if (selected == null)
                ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
        }
        selectedFileSize = logicalFileSize(fid, selected == null ? (short)0 : (short)selected.length);
        if (p2 == (byte)0x00) {
            sendFcp(apdu, fid, selectedFileSize, p1);
            return;
        }
        ISOException.throwIt(ISO7816.SW_NO_ERROR);
    }

    private short checkPinReferenceSelection(byte p2, byte[] data, short offset, short length, boolean secureMessaging) {
        if (p2 != (byte)0x00 || length != (short)2 || data[offset] != (byte)0x00)
            return ISO7816.SW_WRONG_LENGTH;
        byte reference = data[(short)(offset + 1)];
        if (reference != REF_SignPIN && reference != REF_NormPIN && reference != REF_PUK)
            return ISO7816.SW_INCORRECT_P1P2;
        if (reference == REF_NormPIN)
            return secureMessaging ? ISO7816ext.SW_INCOMPATIBLE_FILE_STRUCTURE : ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
        return pinAuthenticated(reference) ? ISO7816.SW_NO_ERROR : ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED;
    }

    private void readBinary(APDU apdu, byte[] buffer) {
        if ((selected == CardData.ENCRYPTED_CAN || selected == EF_CCCC) && !isContactInterface())
            ISOException.throwIt(ISO7816.SW_SECURITY_STATUS_NOT_SATISFIED);
        if ((buffer[ISO7816.OFFSET_P1] & (byte)0x80) != 0) {
            if ((buffer[ISO7816.OFFSET_P1] & (byte)0x1F) != (byte)0x1C)
                ISOException.throwIt(ISO7816.SW_FILE_NOT_FOUND);
            selected = EF_CardAccess;
            selectedFileSize = (short)EF_CardAccess.length;
        }
        if (selected == null)
            ISOException.throwIt(ISO7816.SW_COMMAND_NOT_ALLOWED);
        short offset = (buffer[ISO7816.OFFSET_P1] & (byte)0x80) != 0
                ? (short)(buffer[ISO7816.OFFSET_P2] & 0xFF)
                : (short)(((buffer[ISO7816.OFFSET_P1] & 0x7F) << 8) | (buffer[ISO7816.OFFSET_P2] & 0xFF));
        if (offset >= selectedFileSize)
            ISOException.throwIt(ISO7816.SW_WRONG_P1P2);
        short remaining = (short)(selectedFileSize - offset);
        short le = apdu.setOutgoing();
        short amount = remaining < le ? remaining : le;
        Util.arrayFillNonAtomic(work, (short)0, amount, (byte)0);
        if (offset < selected.length) {
            short available = (short)(selected.length - offset);
            short copyLength = available < amount ? available : amount;
            if (copyLength > 0)
                Util.arrayCopyNonAtomic(selected, offset, work, (short)0, copyLength);
        }
        apdu.setOutgoingLength(amount);
        apdu.sendBytesLong(work, (short)0, amount);
    }
}
