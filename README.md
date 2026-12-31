# BlackMC Harvester 1.2.0

Client-side Fabric mod for Minecraft 1.21.11.

## Controls
- Press **H** to enable or disable automatic harvesting.
- When enabled, the mod searches a small area around the player for mature Nether Wart and starts normal client block-breaking on the nearest plant within reach.

## Current limitations
- It does not walk around the farm.
- It does not replant Nether Wart.
- It only targets mature Nether Wart within normal reach of the player.
- It does not bypass server protections or anti-cheat. The server must allow this interaction; stop using it if the server disallows automation.

## Build
GitHub Actions builds the JAR on every push. Download the `blackmc-harvester` artifact from the successful workflow run.
