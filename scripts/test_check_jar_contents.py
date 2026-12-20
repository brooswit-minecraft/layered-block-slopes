import unittest

from check_jar_contents import JarContentsError, check_names

MOD_CLASS = "io/github/brooswitminecraft/layeredblockslopes/LayeredBlockSlopesMod.class"
BASE = ["META-INF/", "META-INF/MANIFEST.MF", "META-INF/neoforge.mods.toml", MOD_CLASS]


class CheckJarContentsTest(unittest.TestCase):
    def test_activation_class_and_metadata_pass(self):
        self.assertEqual(len(check_names(BASE)), 3)

    def test_copied_slope_code_fails(self):
        with self.assertRaises(JarContentsError):
            check_names(BASE + ["io/github/brooswitminecraft/layeredblockslopes/SlantedRampShapes.class"])

    def test_block_assets_or_data_fail(self):
        with self.assertRaises(JarContentsError):
            check_names(BASE + ["assets/layeredblockslopes/blockstates/slanted_dirt.json"])
        with self.assertRaises(JarContentsError):
            check_names(BASE + ["data/layeredblockslopes/structure/flat_platform.nbt"])

    def test_gametests_must_not_ship(self):
        with self.assertRaises(JarContentsError):
            check_names(BASE + ["io/github/brooswitminecraft/layeredblockslopes/LayeredBlockSlopesAddonGameTests.class"])

    def test_missing_mod_class_or_metadata_fails(self):
        with self.assertRaises(JarContentsError):
            check_names(["META-INF/neoforge.mods.toml"])
        with self.assertRaises(JarContentsError):
            check_names([MOD_CLASS])


if __name__ == "__main__":
    unittest.main()
