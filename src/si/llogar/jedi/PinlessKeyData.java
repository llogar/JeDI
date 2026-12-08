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

final class PinlessKeyData {
    private PinlessKeyData() {}
    static final byte[] SCALAR = {
        (byte)0xCD, (byte)0x76, (byte)0xC6, (byte)0xCE, (byte)0xAC, (byte)0x42, (byte)0x04, (byte)0xAE, (byte)0x67, (byte)0x06, (byte)0x32, (byte)0x86,
        (byte)0x96, (byte)0x42, (byte)0xA8, (byte)0x6E, (byte)0x2A, (byte)0xEB, (byte)0x79, (byte)0x30, (byte)0x5A, (byte)0x12, (byte)0xC8, (byte)0x78,
        (byte)0x0C, (byte)0xF1, (byte)0x5B, (byte)0xE6, (byte)0xB6, (byte)0xFC, (byte)0x60, (byte)0x66, (byte)0x9A, (byte)0x27, (byte)0xEE, (byte)0x15,
        (byte)0x5E, (byte)0x35, (byte)0x6E, (byte)0xB5, (byte)0x87, (byte)0x87, (byte)0xBE, (byte)0xB7, (byte)0xBE, (byte)0x1F, (byte)0xA3, (byte)0x7F
    };
}

