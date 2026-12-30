# Compatible Crosshair Centering [CCC]

Minecraft mod to center the crosshair whilst maintaining compatibility with other mods that alter the crosshair or HUD

For compatibility info, see [Compat.md](https://github.com/AeshKit/CompatibleCrosshairCentering/blob/main/CompatIndex/Compat_CURRENT_RELEASE.md)

<table>
    <tr>
        <th>Vanilla</th>
        <th>With CCC</th>
    </tr>
    <tr>
        <td>
            <img
                src="https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/media/vanilla.png"
                style="pixelated"
                width="186"
                alt="Vanilla crosshair, shifted up and to the left"
            />
        </td>
        <td>
            <img
                src="https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/media/ccc.png"
                style="pixelated"
                width="186"
                alt="Vanilla crosshair centered with CCC"
            />
        </td>
    </tr>
</table>

Or, with [Dynamic Crosshair](https://modrinth.com/mod/dynamiccrosshair), for instance:

<table>
    <tr>
        <th>Without CCC</th>
        <th>With CCC</th>
    </tr>
    <tr>
        <td>
            <img
                src="https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/media/dc-vanilla.png"
                style="pixelated"
                width="186"
                alt="Dynamic Crosshair shifted up and to the left from center"
            />
        </td>
        <td>
            <img
                src="https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/media/dc-ccc.png"
                style="pixelated"
                width="186"
                alt="Dynamic Crosshair with CCC, centered"
            />
        </td>
    </tr>
</table>

## Limitations

Due to limitations in the GUI Pipeline, the crosshair will always be less than a pixel off on GUI scales 1 or 3 [ or otherwise odd GUI scales ] since the crosshair has an odd thickness on a screen of even resolution. [Centered Crosshair](https://modrinth.com/mod/centered-crosshair) has this same limitation. The photos for the above demonstration were taken with a GUI scale of 4. Here's what a GUI scale of 3 looks like:

<img src="https://raw.githubusercontent.com/AeshKit/CompatibleCrosshairCentering/main/media/ccc-scale-3.png" style="pixelated" width="186" alt="Slightly off-center crosshair with CCC on GUI Scale 3" class="center">

So it's just *more* centered than vanilla. For this reason, it is recommended to use a GUI scale of **2 or 4** while using the mod. If you are using an odd screen-resolution however, then use an odd GUI scale

## Installation

For now, just grab the jars from [releases](https://github.com/AeshKit/CompatibleCrosshairCentering/releases)

The Modrinth page will be linked once Modrinth accepts this mod.

## License

```
Compatible Crosshair Centering: Center the crosshair compatibly
Copyright (C) 2026  AeshKai

This program is free software; you can redistribute it and/or
modify it under the terms of the GNU General Public License
as published by the Free Software Foundation; version 2 of the
License.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with this program; if not, see
<https://www.gnu.org/licenses/>.
```
