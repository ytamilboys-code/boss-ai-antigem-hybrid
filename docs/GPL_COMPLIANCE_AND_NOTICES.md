# GPL compliance and third-party notices

BOSS AI Hybrid is a fork of AntiGem, based on upstream `antigem/antigem` commit `a9d872a99695c7b31d36f436f9eb2d9ce8bd45eb`. Credit belongs to the AntiGem authors and contributors for their original work. The fork retains the repository's GNU General Public License version 3 and upstream notices. [AntiGem upstream revision](https://github.com/antigem/antigem/commit/a9d872a99695c7b31d36f436f9eb2d9ce8bd45eb) · [Repository license](../LICENSE)

## Distributing APKs and bundles

- Preserve copyright and license notices and identify fork modifications and their dates.
- Publish the complete machine-readable Corresponding Source for the exact binary release, including modifications, build and installation scripts, configuration and sources for covered bundled components. Put durable source instructions with the download or store listing and use an applicable GPLv3 section 6 conveyance method.
- Review GPLv3 installation-information requirements for distribution with a User Product and any distribution terms that could restrict recipients' GPL rights. Keep signing secrets private while meeting any applicable installation requirements. See [GPLv3, sections 4–6 and 10](../LICENSE).

## Components distributed with BOSS AI

| Component | Notice and source handling |
| --- | --- |
| TermuxAm | Apache License 2.0. Retain its license, applicable notices, and source headers with the copies incorporated into the build. [Vendored license](../termux-am/LICENSE) |
| Eruda | MIT. Retain the copyright and permission notice with the bundled browser script. [Bundled license](../app/src/main/assets/eruda/LICENSE) |
| AOSP-derived code | Retain original file headers and audit the license of each imported component. Apache-2.0 applies to many AOSP files. Preserve applicable notices and record the source revision for each incorporated component. |
| Go modules | Inventory the resolved module versions from the bridge and netcap `go.mod` and `go.sum` files. Collect their individual licenses and notices for each release, including transitive dependencies compiled into the binaries. [Bridge module](../agy_ide_bridge/go.mod) · [Netcap module](../netcap/go.mod) |
| Bundled glibc runtimes | The ARM64 and x86_64 archives are inherited from AntiGem's ABI assets. This tree includes an x86_64 script for the `libantigem_sigsys.so` shim, which patches the archive. Before distributing, record each archive's checksum, actual glibc version, source and package provenance, patches and build inputs. Supply the notices, matching source and any relinking materials required under the applicable per-file licenses, including LGPL terms where applicable. [ABI assets](../app/src/abi/) · [Shim build script](../scripts/x86_64-glibc/build.sh) |

Inventory the exact shipped APK or app bundle, including assets, Android dependencies, native libraries and bootstraps. Use this document alongside the license files and release-specific notices collected for that artifact.
