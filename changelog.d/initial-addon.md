bump: minor

### Added
- First release of Layered Block Slopes: while it is installed on the server, Layered Blocks'
  slopes are on, in new and existing worlds, with no setup step. It does not change the
  `enableSlantedSlopes` setting; removing the add-on leaves that setting in charge again.
  Players on an older Layered Blocks are asked to update, unless that setting is `true`.
  Adds no blocks, config or world data. Requires the Layered Blocks release that adds
  `LayeredBlockSlopes.registerActivation`.
