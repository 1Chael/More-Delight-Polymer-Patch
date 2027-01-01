# More Delight Polymer Patch

This server-side add-on overlays More Delight's 33 registered items and maps its creative tab through Polymer, so vanilla clients can connect to a server running the content mod.

## Install

Install Fabric Loader 0.19.5 or newer, Java 25 or newer, Fabric API, Polymer 0.17.5 for Minecraft 26.2, Farmer's Delight Refabricated, Delight Lib, More Delight, and this patch on the server. Enable Polymer resource-pack hosting and have clients accept the generated pack. Clients do not need the patch or content mods.

Clean build, combined server startup, overlay registration, and resource-pack generation have passed. A real vanilla-client join and visual/gameplay checks have not been completed; treat item appearance and parity as unverified.

More Delight's original project: https://www.curseforge.com/minecraft/mc-mods/more-delight-fabric . This independent patch is not affiliated with its authors.

## Data and license

The patch registers overlays at startup and asks Polymer to include assets from the installed More Delight mod. It has no telemetry or custom network protocol. Patch source is MIT. Dependency jars are separate except FactoryTools, whose MIT license is retained inside the nested jar as `META-INF/jars/factorytools-0.11.2+26.2.jar!/LICENSE_factorytools`.
