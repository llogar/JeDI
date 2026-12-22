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

final class ISO7816ext {
    static final short SW_VERIFICATION_FAILED = (short)0x63C0;
    static final short SW_INCOMPATIBLE_FILE_STRUCTURE = 0x6981;
    static final short SW_AUTHENTICATION_METHOD_BLOCKED = 0x6983;
    static final short SW_REFERENCE_DATA_INVALIDATED = 0x6984;
    static final short SW_INCORRECT_SM_DATA_OBJECTS = (short)0x6988;

    static short _SW_VERIFICATION_FAILED(byte tries) {
        return (short)(SW_VERIFICATION_FAILED + tries);
    }
    static short _SW_UNKNOWN(byte code) {
        return (short)(ISO7816.SW_UNKNOWN | (code & 0xFF));
    }
}
