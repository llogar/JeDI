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

/* Some user dependant data, so the main file stays unchanged */

final class UserData {
    static final byte[] DEFAULT_PIN = {
        (byte)'1',(byte)'2',(byte)'3',(byte)'4',(byte)'5',(byte)'6'
    };
    static final byte[] DEFAULT_PUK = {
        (byte)'9', (byte)'8', (byte)'7', (byte)'6', (byte)'5', (byte)'4', (byte)'3', (byte)'2', (byte)'1', (byte)'0'
    };
    static final byte[] DEFAULT_CAN = {
        (byte)'1', (byte)'1', (byte)'2', (byte)'2', (byte)'3', (byte)'3'
    };
}
