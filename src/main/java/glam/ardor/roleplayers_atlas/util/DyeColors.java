package glam.ardor.roleplayers_atlas.util;

import net.minecraft.world.item.DyeColor;

/**
 * The colours DyeColor carried up to 26.3. 26.4 made dyes data and took them off the enum, but the
 * atlas stores these exact numbers in markers, layers and territories and matches them back to a
 * dye, so they have to stay what they were.
 */
public final class DyeColors {
	private DyeColors() {
	}

	private static final int[] TEXTURE_DIFFUSE = {
		0xFFF9FFFE, 0xFFF9801D, 0xFFC74EBD, 0xFF3AB3DA, 0xFFFED83D, 0xFF80C71F, 0xFFF38BAA, 0xFF474F52,
		0xFF9D9D97, 0xFF169C9C, 0xFF8932B8, 0xFF3C44AA, 0xFF835432, 0xFF5E7C16, 0xFFB02E26, 0xFF1D1D21
	};

	private static final int[] FIREWORK = {
		15790320, 15435844, 12801229, 6719955, 14602026, 4312372, 14188952, 4408131,
		11250603, 2651799, 8073150, 2437522, 5320730, 3887386, 11743532, 1973019
	};

	/** What {@code DyeColor.getTextureDiffuseColor()} returned: opaque ARGB. */
	public static int diffuse(DyeColor dye) {
		return TEXTURE_DIFFUSE[dye.getId()];
	}

	/** What {@code DyeColor.getFireworkColor()} returned: RGB without alpha. */
	public static int firework(DyeColor dye) {
		return FIREWORK[dye.getId()];
	}
}
