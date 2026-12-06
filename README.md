# FastCharge for Xiaomi REDMI 15 5G (Spring)

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)
[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com)

A modern Android system app for controlling charging speeds for Xiaomi Redmi 15 5G (SPRING) with Material Expressive design.

## Overview

Choose a charging mode from Battery settings or switch modes from Quick Settings. FastCharge uses the Qualcomm battery controls exposed by Spring's prebuilt kernel and restores your saved mode after reboot.

## Features

- 🎨 **Material Expressive design** with a charging illustration and live battery status
- ⚡ **Three charging modes** with 1 A, 2.5 A, or no app-imposed current cap
- 🎯 **Quick Settings tile** for switching modes

## Integration

### 1. Clone the Repository

From the Infinity-X source root, clone the Spring branch once it is published.

```bash
git clone -b 17 https://github.com/atom7890/packages_apps_FastCharge packages/apps/FastCharge
```

### 2. Add to Device Makefile

Add the following line to your device's `device.mk`:

```makefile
# FastCharge
$(call inherit-product, packages/apps/FastCharge/fastcharge.mk)
```

This includes the system app, init configuration, and SELinux policy.

### 3. Build ROM

With the Spring build target selected, run the Infinity-X ROM build.

```bash
# Build the entire ROM
m bacon
```

## Screenshots

These screenshots show Liekoo’s upstream interface.

<p align="center">
  <img src="readme_resources/screenshot_1.png" width="250" alt="Upstream FastCharge screenshot 1" />
  <img src="readme_resources/screenshot_2.png" width="250" alt="Upstream FastCharge screenshot 2" />
  <img src="readme_resources/screenshot_3.png" width="250" alt="Upstream FastCharge screenshot 3" />
  <img src="readme_resources/screenshot_4.png" width="250" alt="Upstream FastCharge screenshot 4" />
</p>

## Charging Modes

| Mode | Battery current cap | `restrict_chg` | `restrict_cur` |
| --- | --- | --- | --- |
| **Slow** | 1 A | `1` | `1000000` |
| **Fast** | 2.5 A | `1` | `2500000` |
| **Super Fast** | No app-imposed cap | `0` | Last value, inactive |

Both controls are under `/sys/class/qcom-battery/`. The `restrict_cur` value is in microamps and applies when `restrict_chg` is `1`. **Super Fast** is the default until you save a mode. It releases the app’s cap, and the charger, cable, and device limits determine the actual charging speed.

## Usage

### Settings App

1. Open **Settings → Battery → Wired charging mode**.
2. Select **Slow**, **Fast**, or **Super Fast**.

### Quick Settings Tile

1. Edit your Quick Settings tiles and add **Wired charging**.
2. Tap the tile to cycle through **Slow → Fast → Super Fast → Slow**.
3. Touch and hold the tile to open the charging settings.

## Credits

- **Liekoo** for the [Sapphire and Sapphiren implementation](https://github.com/Liekoo/packages_apps_FastCharge/tree/17).
- **kenway214** for the [original Peridot FastCharge project](https://github.com/peridot-hyperos-2/packages_apps_FastCharge).

## Contributing

Bug reports and pull requests for the Spring port are welcome.

---

**Adapted for Xiaomi REDMI 15 5G (Spring)**
