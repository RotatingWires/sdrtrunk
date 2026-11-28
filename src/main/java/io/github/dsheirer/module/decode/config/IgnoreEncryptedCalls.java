/*
 * *****************************************************************************
 * Copyright (C) 2014-2026 Dennis Sheirer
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
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 * ****************************************************************************
 */
package io.github.dsheirer.module.decode.config;

import io.github.dsheirer.module.decode.dmr.DecodeConfigDMR;
import io.github.dsheirer.module.decode.nxdn.DecodeConfigNXDN;
import io.github.dsheirer.module.decode.p25.phase1.DecodeConfigP25;

/**
 * Reads the Ignore Encrypted Calls option from the trunked decoder configurations that support it.  When enabled, the
 * traffic channel manager doesn't allocate (ie tune) a traffic channel for a channel grant that identifies the call as
 * encrypted, and a traffic channel that detects an encrypted call after it is tuned is released so that its tuner
 * channel is available for other calls.
 */
public final class IgnoreEncryptedCalls
{
    private IgnoreEncryptedCalls()
    {
    }

    /**
     * Indicates if the decoder configuration supports, and enables, ignoring encrypted calls.
     * @param config to inspect, optional null
     * @return true to ignore encrypted calls
     */
    public static boolean isEnabled(DecodeConfiguration config)
    {
        if(config instanceof DecodeConfigP25 p25)
        {
            return p25.getIgnoreEncryptedCalls();
        }
        else if(config instanceof DecodeConfigDMR dmr)
        {
            return dmr.getIgnoreEncryptedCalls();
        }
        else if(config instanceof DecodeConfigNXDN nxdn)
        {
            return nxdn.isIgnoreEncryptedCalls();
        }

        return false;
    }
}
