const { getDefaultConfig, mergeConfig } = require("@react-native/metro-config");
const { getDefaultConfig: getDefaultExpoConfig } = require("expo/metro-config");

const path = require("path");
const defaultConfig = getDefaultConfig(__dirname);
const expoConfig = getDefaultExpoConfig(__dirname);

const config = {
	resolver: {
		// Merge extraNodeModules, prioritizing defaultConfig's if conflict
		extraNodeModules: {
			...defaultConfig.resolver.extraNodeModules,
			...(expoConfig.resolver?.extraNodeModules || {}),
			"expo-updates": path.resolve(__dirname, "node_modules/expo-updates"),
		},
		assetExts: [
			// Merge assetExts - important for asset handling
			...defaultConfig.resolver.assetExts,
			...(expoConfig.resolver?.assetExts || []),
		],
	},
	transformer: {
		babelTransformerPath: expoConfig.transformer?.babelTransformerPath, // Crucial for Expo's Babel transforms
		assetPlugins: expoConfig.transformer?.assetPlugins, // Include asset plugins from Expo
	},
	serializer: {
		// Include serializer from Expo - might be needed for asset URLs in updates
		...expoConfig.serializer,
	},
}

const minimalExpoMergedConfig = mergeConfig(defaultConfig, config);



module.exports = minimalExpoMergedConfig;