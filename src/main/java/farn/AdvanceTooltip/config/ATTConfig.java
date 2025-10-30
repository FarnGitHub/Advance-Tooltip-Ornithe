package farn.AdvanceTooltip.config;

import farn.AdvanceTooltip.AdvanceToolTipPlus;

import java.io.*;
import java.text.DecimalFormat;
import java.util.Properties;

public class ATTConfig {

	public static boolean durabilityAsPercentage = false;
	public static boolean modernStyle = true;
	public static boolean giveDebugItem = false;

	private static final File configFile;
	private static final Properties prop;

	public static DecimalFormat decimalFormat = new DecimalFormat("0.##");

	private ATTConfig(){}

	public static void readConfig() {
		if (configFile.exists()) {
			try (FileInputStream in = new FileInputStream(configFile)) {
				prop.load(in);
				for(ATTLangOption langEnum : ATTLangOption.values()) {
					langEnum.setLang(prop.getProperty("lang_" + langEnum.name(), langEnum.getLang()));
				}
				durabilityAsPercentage = Boolean.parseBoolean(prop.getProperty("boolean_enabledDurabilityAsPercentage", String.valueOf(durabilityAsPercentage)));
				modernStyle = Boolean.parseBoolean(prop.getProperty("boolean_modernStyle", String.valueOf(modernStyle)));
				giveDebugItem = Boolean.parseBoolean(prop.getProperty("boolean_giveDebugItem", String.valueOf(giveDebugItem)));
			} catch (IOException e) {
				System.out.println("Failed to load AdvanceTooltipConfig.prop");
				e.printStackTrace();
			}
		} else {
			saveOrCreateOptionFile(); // Create file with defaults
		}
	}

	public static void saveOrCreateOptionFile() {
		try (FileOutputStream out = new FileOutputStream(configFile)) {
			for(ATTLangOption langEnum : ATTLangOption.values()) {
				prop.setProperty("lang_" + langEnum.name(), langEnum.getLang());
				if(langEnum.equals(ATTLangOption.DURABILITY_AS_PERCENTAGE)) {
					decimalFormat = new DecimalFormat(langEnum.getLang());
				}
			}
			prop.setProperty("boolean_modernStyle", String.valueOf(modernStyle));
			prop.setProperty("boolean_giveDebugItem", String.valueOf(giveDebugItem));
			prop.setProperty("boolean_enabledDurabilityAsPercentage", String.valueOf(durabilityAsPercentage));
			prop.store(out, "Advance Tooltip Plus Config");
		} catch (IOException e) {
			System.out.println("Failed to save AdvanceTooltipConfig.prop");
			e.printStackTrace();
		}
	}

	public static String formatDurability(int currentDurability, int maxDurability) {
		if (durabilityAsPercentage) {
			double percentage = ((double) currentDurability / maxDurability) * 100;
			return decimalFormat.format(percentage) + "%";
		} else {
			return String.format(ATTLangOption.DURABILITY_AS_FRACTION.getLang(), currentDurability, maxDurability);
		}
	}

	static {
		configFile = new File(AdvanceToolTipPlus.mc.getRunDirectory(), "config/AdvanceTooltipConfig.cfg");
		prop = new Properties();
	}
}
