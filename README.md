<div align="center">

<img width="96" src="icon.svg" alt="Logo" />

# ShimeLinux

A port of Shimeji-ee desktop pet for Linux and BSD. It is compatible with any Shimeji image set made for the latest version of Shimeji-ee. See the supported operating systems, desktop environments, and tiling window managers [here](https://github.com/BujjuIsABee/shimelinux#compatibility).

[![Release](https://img.shields.io/github/v/release/BujjuIsABee/shimelinux?logo=github)](https://github.com/BujjuIsABee/shimelinux/releases)
[![Issues](https://img.shields.io/github/issues/BujjuIsABee/shimelinux?logo=github)](https://github.com/BujjuIsABee/shimelinux/issues)
[![License](https://img.shields.io/github/license/BujjuIsABee/shimelinux?color=orange)](https://github.com/BujjuIsABee/shimelinux/blob/master/LICENSE)

![Screenshot](img/screenshot.png)

</div>

## Installation

### Debian-based distributions

If you are using **Debian**, or a distribution based on Debian or **Ubuntu**, you can download the `.deb` file [here](https://github.com/BujjuIsABee/shimelinux/releases).

### RPM-based distributions

If you are using an RPM-based distribution, such as **Fedora**, you can download the `.rpm` file [here](https://github.com/BujjuIsABee/shimelinux/releases). This will not work on distributions that use rpm-ostree, such as **Bazzite**; see other installation options [here](https://github.com/BujjuIsABee/shimelinux#other).

### Arch-based distributions

If you are using **Arch** or an Arch-based distribution, you can install ShimeLinux from the Arch User Repository.

```
git clone https://aur.archlinux.org/shimelinux.git
cd shimelinux
makepkg -si
```

With an AUR helper:

```
paru -S shimelinux
```

### Nix and NixOS

If you are using **NixOS** or the Nix package manager, you can install ShimeLinux from the Nix User Repository.

First, set up the NUR by following its [documentation](https://nur.nix-community.org/documentation/).

Then, you can install it with the Home Manager module:

```nix
{
  imports = [
    inputs.nur.repos.claymorwan.homeModules.shimelinux
  ];

  shimelinux = {
    enable = true;
    # If you want ShimeLinux to launch on boot (off by default)
    autostart = true;
  };
}
```

Alternatively, you can add ShimeLinux to your packages:

```nix
{
  # System-wide install
  environment.systemPackages = with pkgs; [
    nur.repos.claymorwan.shimelinux
  ];

  # User-side / Home Manager install
  home.packages = with pkgs; [
    nur.repos.claymorwan.shimelinux
  ];
}
```

### Other

If none of these options work for you, you can install ShimeLinux from Flathub:

[<img width=150 src="https://flathub.org/api/badge" />](https://flathub.org/en/apps/io.github.bujjuisabee.shimelinux)

> [!IMPORTANT]
> The Flatpak version of ShimeLinux may not work properly on some tiling Wayland compositors. If you notice any issues, try another installation method.

You can also download the `.jar` file [here](https://github.com/BujjuIsABee/shimelinux/releases) and run it with Java. You may need to install libappindicator or libayatana-appindicator for the system tray icon to work.

## Building

First, install the following build dependencies:

- Java Development Kit (version 21 or later)
- Cargo
- libxkbcommon
- pkg-config

**Debian/Ubuntu:**

```
sudo apt install openjdk-21-jdk cargo libxkbcommon-dev pkg-config
```

**Fedora:**

```
sudo dnf install java-25-openjdk rust cargo libxkbcommon-devel pkgconf-pkg-config
```

**Arch:**

```
sudo pacman -S jdk21-openjdk cargo libxkbcommon pkgconf
```

Then, clone the repository with Git:

```
git clone https://github.com/BujjuIsABee/shimelinux
cd shimelinux
```

Use Gradle to build:

```
./gradlew build
```

The `.jar` file will be in `build/libs`.

## Compatibility

ShimeLinux has been tested on the following operating systems and desktop environments:

| Operating system | Desktop environment(s)                                                                                                                              | Install                                                                         |
|------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|
| Arch Linux       | • Cinnamon <br/> • GNOME <br/> • Hyprland <br/> • i3 <br/> • KDE Plasma <br/> • Mango <br/> • niri <br/> • River <br/> • sway <br/> • Umbriel <br/> | [![AUR]](https://github.com/BujjuIsABee/shimelinux#arch-based-distributions)    |
| Bazzite          | • KDE Plasma                                                                                                                                        | [![Flatpak]](https://github.com/BujjuIsABee/shimelinux#other)                   |
| Debian           | • Budgie <br/> • KDE Plasma <br/> • LXQt <br/> • MATE                                                                                               | [![.deb]](https://github.com/BujjuIsABee/shimelinux#debian-based-distributions) |
| Fedora Linux     | • GNOME <br/> • KDE Plasma                                                                                                                          | [![.rpm]](https://github.com/BujjuIsABee/shimelinux#rpm-based-distributions)    |
| FreeBSD          | • KDE Plasma <br/> • Xfce                                                                                                                           | [![.jar]](https://github.com/BujjuIsABee/shimelinux#other)                      |
| Gentoo Linux     | • KDE Plasma                                                                                                                                        | [![Flatpak]](https://github.com/BujjuIsABee/shimelinux#other)                   |
| Linux Mint       | • Cinnamon                                                                                                                                          | [![.deb]](https://github.com/BujjuIsABee/shimelinux#debian-based-distributions) |
| NixOS            | • KDE Plasma <br/> • niri                                                                                                                           | [![NUR]](https://github.com/BujjuIsABee/shimelinux#nix-and-nixos)               |
| Pop!_OS          | • COSMIC                                                                                                                                            | [![.deb]](https://github.com/BujjuIsABee/shimelinux#debian-based-distributions) |
| Ubuntu           | • GNOME                                                                                                                                             | [![.deb]](https://github.com/BujjuIsABee/shimelinux#debian-based-distributions) |
| Void Linux       | • Xfce                                                                                                                                              | [![Flatpak]](https://github.com/BujjuIsABee/shimelinux#other)                   |

[AUR]: https://img.shields.io/badge/AUR-rgba(0,0,0,0)?style=flat-square&logo=archlinux
[.deb]: https://img.shields.io/badge/.deb-rgba(0,0,0,0)?style=flat-square&logo=debian&logoColor=red
[.rpm]: https://img.shields.io/badge/.rpm-rgba(0,0,0,0)?style=flat-square&logo=redhat&logoColor=red
[.jar]: https://custom-icon-badges.demolab.com/badge/.jar-rgba(0,0,0,0)?style=flat-square&logo=java&logoColor=orange
[NUR]: https://img.shields.io/badge/NUR-rgba(0,0,0,0)?style=flat-square&logo=nixos
[Flatpak]: https://img.shields.io/badge/Flatpak-rgba(0,0,0,0)?style=flat-square&logo=flatpak

> [!NOTE]
> If an operating system or desktop environment is not listed above, it may still work. If you encounter any issues, please report them [here](https://github.com/BujjuIsABee/shimelinux/issues).

## Licenses

This project incorporates work from [Shimeji-ee by Kilkakon](https://kilkakon.com/shimeji), [SystemTray by dorkbox](https://github.com/dorkbox/SystemTray), [FlatLaf by FormDev](https://github.com/JFormDesigner/FlatLaf), [hqx-java by Arcnor](https://github.com/Arcnor/hqx-java), [dbus-java by hypfvieh](https://github.com/hypfvieh/dbus-java), and [Smithay's Client Toolkit](https://github.com/smithay/client-toolkit). You can view the licenses for these projects [here](https://github.com/BujjuIsABee/shimelinux/blob/master/LICENSE-ORIGINAL).
